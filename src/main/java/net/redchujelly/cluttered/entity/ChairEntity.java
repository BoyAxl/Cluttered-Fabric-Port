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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class ChairEntity extends Entity {

    private static final String TAG_CHAIR_X = "chair_x";
    private static final String TAG_CHAIR_Y = "chair_y";
    private static final String TAG_CHAIR_Z = "chair_z";
    private static final double MAX_CHAIR_DIST_SQR = 16.0;

    private BlockPos CHAIR_POS;
    private final Level CHAIR_LEVEL;

    public ChairEntity(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        CHAIR_POS = new BlockPos(0, 0, 0);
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
        if (level().isClientSide() || tickCount < 2) {
            return;
        }
        boolean chairPresent = isPlausibleChairPos(CHAIR_POS)
                && CHAIR_LEVEL.getBlockState(CHAIR_POS).hasProperty(BlockStateProperties.OCCUPIED);
        if (!isVehicle() || !chairPresent) {
            if (isVehicle()) {
                ejectPassengers();
            }
            if (!isRemoved()) {
                clearChair();
                discard();
            }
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
        if (chair.hasProperty(BlockStateProperties.OCCUPIED)) {
            CHAIR_LEVEL.setBlock(CHAIR_POS, chair.setValue(BlockStateProperties.OCCUPIED, false), 2);
        }
    }

    private boolean isPlausibleChairPos(BlockPos pos) {
        return pos != null && pos.distSqr(blockPosition()) <= MAX_CHAIR_DIST_SQR;
    }

    private BlockPos inferNearbyChairPos() {
        BlockPos base = BlockPos.containing(getX(), Math.floor(getY() + 0.5), getZ());
        if (CHAIR_LEVEL.getBlockState(base).hasProperty(BlockStateProperties.OCCUPIED)) {
            return base;
        }
        BlockPos above = base.above();
        if (CHAIR_LEVEL.getBlockState(above).hasProperty(BlockStateProperties.OCCUPIED)) {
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
