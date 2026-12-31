package net.redchujelly.cluttered.entity;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.redchujelly.cluttered.block.custom.furniture.ChairBlock;
import net.redchujelly.cluttered.block.multiblock.ArmchairBlock;
import net.redchujelly.cluttered.block.multiblock.MultiblockChair;

public class ChairEntity extends Entity {

    private static final String TAG_CHAIR_X = "chair_x";
    private static final String TAG_CHAIR_Y = "chair_y";
    private static final String TAG_CHAIR_Z = "chair_z";
    private static final double MAX_CHAIR_DIST_SQR = 16.0;

    private BlockPos CHAIR_POS;
    private final Level CHAIR_LEVEL;

    public ChairEntity(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        CHAIR_POS = null;
        CHAIR_LEVEL = pLevel;
    }
    public ChairEntity(EntityType<?> pEntityType, Level pLevel, BlockPos pos) {
        super(pEntityType, pLevel);
        CHAIR_POS = pos;
        CHAIR_LEVEL = pLevel;
    }

    public ChairEntity(EntityType<?> pEntityType, Level pLevel, BlockPos pos, Direction sittingDirection) {
        this(pEntityType, pLevel, pos);
        setSittingDirection(sittingDirection);
    }

    public BlockPos getChairPos() {
        return CHAIR_POS;
    }

    public static boolean isChairState(BlockState state) {
        Block block = state.getBlock();
        return (block instanceof ChairBlock || block instanceof MultiblockChair)
                && state.hasProperty(BlockStateProperties.OCCUPIED);
    }

    private void setSittingDirection(Direction sittingDirection) {
        absSnapRotationTo(sittingDirection.toYRot(), 0.0F);
    }

    public void mountPlayer(Player player) {
        if (player.startRiding(this)) {
            snapPassengerRotation(player, getYRot());
        }
    }

    public static void snapPassengerRotation(Entity passenger, Direction sittingDirection) {
        snapPassengerRotation(passenger, sittingDirection.toYRot());
    }

    private static void snapPassengerRotation(Entity passenger, float yRot) {
        passenger.absSnapRotationTo(yRot, 0.0F);
        passenger.setYHeadRot(yRot);
        passenger.setYBodyRot(yRot);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        Optional<Integer> x = input.getInt(TAG_CHAIR_X);
        Optional<Integer> y = input.getInt(TAG_CHAIR_Y);
        Optional<Integer> z = input.getInt(TAG_CHAIR_Z);
        if (x.isPresent() && y.isPresent() && z.isPresent()) {
            CHAIR_POS = new BlockPos(x.get(), y.get(), z.get());
            return;
        }
        if (!isPlausibleChairPos(CHAIR_POS)) {
            BlockPos inferred = inferNearbyChairPos();
            if (inferred != null) {
                CHAIR_POS = inferred;
            }
        }
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        if (isPlausibleChairPos(CHAIR_POS)) {
            output.putInt(TAG_CHAIR_X, CHAIR_POS.getX());
            output.putInt(TAG_CHAIR_Y, CHAIR_POS.getY());
            output.putInt(TAG_CHAIR_Z, CHAIR_POS.getZ());
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) {
            return;
        }
        BlockState chairState = isPlausibleChairPos(CHAIR_POS) ? CHAIR_LEVEL.getBlockState(CHAIR_POS) : null;
        boolean chairPresent = chairState != null && isChairState(chairState);
        if (isVehicle() && chairPresent) {
            if (hasHigherPrioritySeatedChair(CHAIR_POS, chairState)) {
                ejectPassengers();
                if (!isRemoved()) {
                    discard();
                }
                return;
            }
            ensureChairOccupied(CHAIR_POS, chairState);
            return;
        }
        if (tickCount < 2) {
            return;
        }
        if (isVehicle()) {
            ejectPassengers();
        }
        if (!isRemoved()) {
            clearChair();
            discard();
        }
    }

    @Override
    protected void removePassenger(Entity pPassenger) {
        this.teleportTo(this.getX(), this.getY() + 0.5f, this.getZ());
        super.removePassenger(pPassenger);
        clearChair();
        discard();
    }

    @Override
    public void kill(ServerLevel level) {
        clearChair();
        super.kill(level);
    }

    private void clearChair() {
        if (CHAIR_LEVEL.isClientSide() || !isPlausibleChairPos(CHAIR_POS)) {
            return;
        }
        BlockState chair = CHAIR_LEVEL.getBlockState(CHAIR_POS);
        if (isChairState(chair) && !hasOtherSeatedChair(CHAIR_POS, chair)) {
            CHAIR_LEVEL.setBlock(CHAIR_POS, chair.setValue(BlockStateProperties.OCCUPIED, false), 2);
        }
    }

    private void ensureChairOccupied(BlockPos pos, BlockState state) {
        if (!state.getValue(BlockStateProperties.OCCUPIED)) {
            CHAIR_LEVEL.setBlock(pos, state.setValue(BlockStateProperties.OCCUPIED, true), 2);
        }
        BlockPos otherHalf = getOtherArmchairHalf(pos, state);
        if (otherHalf != null) {
            BlockState otherState = CHAIR_LEVEL.getBlockState(otherHalf);
            if (otherState.is(state.getBlock())
                    && otherState.hasProperty(BlockStateProperties.OCCUPIED)
                    && !otherState.getValue(BlockStateProperties.OCCUPIED)) {
                CHAIR_LEVEL.setBlock(otherHalf, otherState.setValue(BlockStateProperties.OCCUPIED, true), 2);
            }
        }
    }

    private boolean hasHigherPrioritySeatedChair(BlockPos pos, BlockState state) {
        return hasMatchingSeatedChair(pos, state, true);
    }

    private boolean hasOtherSeatedChair(BlockPos pos, BlockState state) {
        return hasMatchingSeatedChair(pos, state, false);
    }

    private boolean hasMatchingSeatedChair(BlockPos pos, BlockState state, boolean requireHigherPriority) {
        BlockPos otherHalf = getOtherArmchairHalf(pos, state);
        AABB searchBox = otherHalf != null
                ? new AABB(pos).minmax(new AABB(otherHalf)).inflate(0.0, 1.5, 0.0)
                : new AABB(pos).inflate(0.0, 1.5, 0.0);
        return !CHAIR_LEVEL.getEntitiesOfClass(
                ChairEntity.class,
                searchBox,
                other -> other != this
                        && !other.isRemoved()
                        && other.isVehicle()
                        && (pos.equals(other.getChairPos()) || (otherHalf != null && otherHalf.equals(other.getChairPos())))
                        && (!requireHigherPriority
                                || other.tickCount > this.tickCount
                                || (other.tickCount == this.tickCount && other.getId() < this.getId()))
        ).isEmpty();
    }

    private BlockPos getOtherArmchairHalf(BlockPos pos, BlockState state) {
        if (state.getBlock() instanceof ArmchairBlock armchair) {
            BlockPos otherHalf = armchair.getOtherHalfPos(state, pos);
            if (CHAIR_LEVEL.getBlockState(otherHalf).is(state.getBlock())) {
                return otherHalf;
            }
        }
        return null;
    }

    private boolean isPlausibleChairPos(BlockPos pos) {
        return pos != null && pos.distSqr(blockPosition()) <= MAX_CHAIR_DIST_SQR;
    }

    private BlockPos inferNearbyChairPos() {
        BlockPos expected = BlockPos.containing(getX(), Math.floor(getY() + 0.625), getZ());
        if (isChairState(CHAIR_LEVEL.getBlockState(expected))) {
            return expected;
        }
        BlockPos above = expected.above();
        if (isChairState(CHAIR_LEVEL.getBlockState(above))) {
            return above;
        }
        return null;
    }

    @Override
    public void dismountTo(double pX, double pY, double pZ) {
        super.dismountTo(pX, pY, pZ);
    }

    @Override
    public boolean canBeCollidedWith(Entity other) {
        return false;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
        return false;
    }

    @Override
    public boolean isInvisible() {
        return true;
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }
}
