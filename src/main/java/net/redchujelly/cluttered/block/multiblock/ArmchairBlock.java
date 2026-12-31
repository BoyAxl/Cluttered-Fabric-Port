package net.redchujelly.cluttered.block.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.redchujelly.cluttered.entity.ChairEntity;
import net.redchujelly.cluttered.setup.EntityTypeRegistration;

public class ArmchairBlock extends MultiblockChair{

    private static final float SEAT_Y_OFFSET = 0.675f;

    private static final VoxelShape SHAPE_NORTH_2 = Shapes.join(Shapes.join(Block.box(0,0,0,12,10,16), Block.box(8,10,0,14,17,16), BooleanOp.OR), Block.box(0,10,0,13,17,4), BooleanOp.OR);
    private static final VoxelShape SHAPE_NORTH_1 = Shapes.join(Shapes.join(Block.box(4,0,0,16,10,16), Block.box(2,10,0,8,17,16), BooleanOp.OR), Block.box(3,10,0,16,17,4), BooleanOp.OR);
    private static final VoxelShape SHAPE_EAST_1 = Shapes.join(Shapes.join(Block.box(0,0,4,16,10,16), Block.box(0,10,2,16,17,8), BooleanOp.OR), Block.box(12,10,3,16,17,16), BooleanOp.OR);
    private static final VoxelShape SHAPE_EAST_2 = Shapes.join(Shapes.join(Block.box(0,0,0,16,10,12), Block.box(0,10,8,16,17,14), BooleanOp.OR), Block.box(12,10,0,16,17,13), BooleanOp.OR);
    private static final VoxelShape SHAPE_SOUTH_1 = Shapes.join(Shapes.join(Block.box(0,0,0,12,10,16), Block.box(8,10,0,14,17,16), BooleanOp.OR), Block.box(0,10,12,13,17,16), BooleanOp.OR);
    private static final VoxelShape SHAPE_SOUTH_2 = Shapes.join(Shapes.join(Block.box(4,0,0,16,10,16), Block.box(2,10,0,8,17,16), BooleanOp.OR), Block.box(3,10,12,16,17,16), BooleanOp.OR);
    private static final VoxelShape SHAPE_WEST_1 = Shapes.join(Shapes.join(Block.box(0,0,0,16,10,12), Block.box(0,10,8,16,17,14), BooleanOp.OR), Block.box(0,10,0,4,17,13), BooleanOp.OR);
    private static final VoxelShape SHAPE_WEST_2 = Shapes.join(Shapes.join(Block.box(0,0,4,16,10,16), Block.box(0,10,2,16,17,8), BooleanOp.OR), Block.box(0,10,3,4,17,16), BooleanOp.OR);


    public ArmchairBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    protected InteractionResult useItemOn(net.minecraft.world.item.ItemStack pUsedStack, BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        BlockPos otherHalf = getOtherHalfPos(pState, pPos);
        BlockState otherHalfState = pLevel.getBlockState(otherHalf);
        boolean otherHalfReal = otherHalfState.is(this.asBlock());
        boolean otherHalfOccupied = otherHalfReal && otherHalfState.hasProperty(OCCUPIED) && otherHalfState.getValue(OCCUPIED);
        boolean occupied = pState.getValue(OCCUPIED) || otherHalfOccupied;

        if (!pLevel.isClientSide() && occupied && !pPlayer.isShiftKeyDown()) {
            AABB searchBox = otherHalfReal
                    ? new AABB(pPos).minmax(new AABB(otherHalf)).inflate(0.0, 1.5, 0.0)
                    : new AABB(pPos).inflate(0.0, 1.5, 0.0);
            boolean hasSeatedChair = !pLevel.getEntitiesOfClass(
                    ChairEntity.class,
                    searchBox,
                    chair -> chair.isVehicle()
                            && (pPos.equals(chair.getChairPos()) || (otherHalfReal && otherHalf.equals(chair.getChairPos())))
            ).isEmpty();
            if (!hasSeatedChair) {
                pState = pState.setValue(OCCUPIED, false);
                pLevel.setBlock(pPos, pState, 2);
                if (otherHalfOccupied) {
                    otherHalfState = otherHalfState.setValue(OCCUPIED, false);
                    pLevel.setBlock(otherHalf, otherHalfState, 2);
                }
                occupied = false;
            }
        }
        if (!occupied && !pPlayer.isShiftKeyDown()){
            Direction sittingDirection = pState.getValue(FACING).getOpposite();
            if (pLevel.isClientSide()) {
                ChairEntity.snapPassengerRotation(pPlayer, sittingDirection);
            } else {
                float[] seatOffset = getSeatXZOffset(pState, pPos);

                pLevel.setBlock(pPos, pState.setValue(OCCUPIED, true), 2);
                if (otherHalfReal){
                    pLevel.setBlock(otherHalf, otherHalfState.setValue(OCCUPIED, true), 2);
                }
                ChairEntity seat = new ChairEntity(EntityTypeRegistration.CHAIR_ENTITY.get(), pLevel, pPos, sittingDirection);
                seat.setPos(pPos.getX() + .5f + seatOffset[0], pPos.getY() - 1 + getSeatOffset(), pPos.getZ() +.5f + seatOffset[1]);
                pLevel.addFreshEntity(seat);
                seat.mountPlayer(pPlayer);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected void affectNeighborsAfterRemoval(BlockState pState, net.minecraft.server.level.ServerLevel pLevel, BlockPos pPos, boolean pMovedByPiston) {
        BlockPos otherHalf = getOtherHalfPos(pState, pPos);
        AABB searchBox = new AABB(pPos).minmax(new AABB(otherHalf)).inflate(0.0, 1.5, 0.0);
        for (ChairEntity chair : pLevel.getEntitiesOfClass(
                ChairEntity.class,
                searchBox,
                chair -> pPos.equals(chair.getChairPos()) || otherHalf.equals(chair.getChairPos())
        )) {
            chair.kill(pLevel);
        }
    }

    @Override
    protected BlockState updateShape(BlockState pState, net.minecraft.world.level.LevelReader pLevel, net.minecraft.world.level.ScheduledTickAccess pTicks, BlockPos pCurrentPos, Direction pDirection, BlockPos pNeighborPos, BlockState pNeighborState, net.minecraft.util.RandomSource pRandom) {
        if (!hasMultiblockProperties(pState)) {
            return super.updateShape(pState, pLevel, pTicks, pCurrentPos, pDirection, pNeighborPos, pNeighborState, pRandom);
        }
        BlockPos otherHalfPos = getOtherHalfPos(pState, pCurrentPos);
        BlockState updatedState = pState;
        if (pNeighborState.getBlock().equals(this.asBlock()) && pNeighborState.hasProperty(OCCUPIED)){
            if (!pNeighborState.getValue(OCCUPIED) && pNeighborPos.equals(otherHalfPos)){
                updatedState = pState.setValue(OCCUPIED, false);
            }
        }

        return super.updateShape(updatedState, pLevel, pTicks, pCurrentPos, pDirection, pNeighborPos, pNeighborState, pRandom);
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        int part = getMultiblockPartValue(pState);
        Direction facing = pState.getValue(FACING);
        return switch (facing) {
            case SOUTH -> part == 1 ? SHAPE_SOUTH_1 : SHAPE_SOUTH_2;
            case EAST -> part == 1 ? SHAPE_EAST_1 : SHAPE_EAST_2;
            case WEST -> part == 1 ? SHAPE_WEST_1 : SHAPE_WEST_2;
            default -> part == 1 ? SHAPE_NORTH_1 : SHAPE_NORTH_2;
        };
    }

    public BlockPos getOtherHalfPos(BlockState state1, BlockPos pos1){
        int part = getMultiblockPartValue(state1);
        Direction facing = state1.getValue(FACING);

        if (facing.equals(Direction.NORTH)){return part == 1 ? pos1.east() : pos1.west();}
        if (facing.equals(Direction.EAST)){return part == 1 ? pos1.south() : pos1.north();}
        if (facing.equals(Direction.SOUTH)){return part == 1 ? pos1.west() : pos1.east();}
        else {return part == 1 ? pos1.north() : pos1.south();}
    }

    @Override
    public float getSeatOffset() {
        return SEAT_Y_OFFSET;
    }

    private float[] getSeatXZOffset(BlockState state1, BlockPos pos1){
        int part = getMultiblockPartValue(state1);
        Direction facing = state1.getValue(FACING);

        if (facing.equals(Direction.NORTH)){return part == 1 ? new float[]{0.5f, 0f} : new float[]{-0.5f, 0f};}
        if (facing.equals(Direction.EAST)){return part == 1 ? new float[]{0f, 0.5f} : new float[]{0f, -0.5f};}
        if (facing.equals(Direction.SOUTH)){return part == 1 ? new float[]{-0.5f, 0f} : new float[]{0.5f, 0f};}
        else {return part == 1 ? new float[]{0f, -0.5f} : new float[]{0f, 0.5f};}
    }

    protected int getMultiblockPartValue(BlockState state) {
        return state.hasProperty(getMultiblockPart()) ? state.getValue(getMultiblockPart()) : 1;
    }
}
