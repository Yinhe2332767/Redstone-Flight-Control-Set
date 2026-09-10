package com.yinhe233.redstoneflightcontrolset.block;

import com.yinhe233.redstoneflightcontrolset.block_entity.SignalProcessorBlockEntity;
import com.yinhe233.redstoneflightcontrolset.utils.DirectionHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class SignalProcessorBlock extends SimpleRSInOutBlock {
    // 水平朝向
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final BooleanProperty ACTIVATED = BooleanProperty.create("activated");
    public static final BlockBehaviour.Properties BLOCK_PROPERTIES = BlockBehaviour.Properties.of()
            .strength(0.05F)
            .noOcclusion()
            .noCollission()
            .isRedstoneConductor((s,l,p) -> false);

    public SignalProcessorBlock(Properties props) {
        super(props);
        this.registerDefaultState(this.defaultBlockState()
            .setValue(FACING, Direction.NORTH)
            .setValue(ACTIVATED, false)
        );
    }

    @Override
    public boolean canConnectRedstone(BlockState state, BlockGetter level, BlockPos pos, Direction direction){
        return DirectionHelper.onXZ(direction);
    }

    // @Override //Life is hard no need to make it harder
    // public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
    //     BlockPos below = pos.below();
    //     return level.getBlockState(below).isFaceSturdy(level, pos, Direction.UP);
    // }

    // 放置时根据玩家朝向设置方向
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection()).setValue(ACTIVATED, false);
    }
    
    // 红石输出：仅向前方输出信号
    @Override
    public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction dir) {
        if(!DirectionHelper.in6Dirs(dir)) return 0;
        Direction front = state.getValue(FACING).getOpposite();
        if (dir == front) {
            if (level.getBlockEntity(pos) instanceof SignalProcessorBlockEntity be) {
                return Math.clamp(be.getOutput(), 0, 15);
            }
        }
        return 0;
    }

    @Override
    public int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction dir){
        return getSignal(state, level, pos, dir); 
    }

    // 碰撞形状：只保留底部薄片（和比较器一致）
    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        // 从 Y=0 到 Y=4 的薄片碰撞箱
        return Shapes.box(0.0D, 0.0D, 0.0D, 1.0D, 0.125D, 1.0D);
    }

    @Override
    protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
        builder.add(FACING);
        builder.add(ACTIVATED);
    }

    @Override
    protected BlockState realRotate(BlockState state, Direction axis){
        return rotate(state, Rotation.CLOCKWISE_90);
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rot) { 
        if (state == null || rot == null) return state; 
        Direction rd = rot.rotate(state.getValue(FACING));
        if (rd == null) return state; 
        return state.setValue(FACING, rd);
    }

    // 支持方块被镜像
    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        Rotation rot = mirror.getRotation(state.getValue(FACING));
        return rotate(state, rot);
    }

    @Override
    public boolean isPossibleToRespawnInThis(BlockState state) {
        return true;
    }
}