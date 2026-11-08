package com.yinhe233.redstoneflightcontrolset.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class SignalProcessorBlock extends SimpleRSInOutBlock {

    public static final BooleanProperty ACTIVATED = BooleanProperty.create("activated");

    public SignalProcessorBlock(Properties props) {
        super(props);
        this.registerDefaultState(this.defaultBlockState()
            .setValue(ACTIVATED, false)
        );
    }

    // 碰撞形状：只保留底部薄片（和比较器一致）
    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        // 从 Y=0 到 Y=4 的薄片碰撞箱
        return switch (state.getValue(NORM)) {
            case DOWN -> Shapes.box(0.0D, 0.875D, 0.0D, 1.0D, 1.0D, 1.0D);
            case SOUTH -> Shapes.box(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 0.125D);
            case NORTH -> Shapes.box(0.0D, 0.0D, 0.875D, 1.0D, 1.0D, 1.0D);
            case EAST -> Shapes.box(0.0D, 0.0D, 0.0D, 0.125D, 1.0D, 1.0D);
            case WEST -> Shapes.box(0.875D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
            default -> Shapes.box(0.0D, 0.0D, 0.0D, 1.0D, 0.125D, 1.0D);
        };
    }

    @Override
    protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ACTIVATED);
    }

    @Override
    public boolean isPossibleToRespawnInThis(BlockState state) {
        return true;
    }

    @Override
    protected boolean directCharge(){return true;}
}