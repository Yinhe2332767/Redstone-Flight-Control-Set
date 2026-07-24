package com.yinhe233.redstoneflightcontrolset.block;

import com.yinhe233.redstoneflightcontrolset.block_entity.SignalFullBlockEntity;
import com.yinhe233.redstoneflightcontrolset.utils.DirectionHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class SignalFullBlock extends SimpleRSInOutBlock{
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final DirectionProperty NORM = DirectionProperty.create(
        "norm",
        Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST, Direction.UP, Direction.DOWN
    );
    public static BlockBehaviour.Properties BLOCK_PROPERTIES = BlockBehaviour.Properties.of()
            .strength(0.5F)
            .noOcclusion()
            .isRedstoneConductor((s,l,p) -> false);

    public SignalFullBlock(Properties props) {
        super(props);
        this.registerDefaultState(this.defaultBlockState()
            .setValue(FACING, Direction.NORTH)
            .setValue(NORM, Direction.UP)
        );
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection()).setValue(NORM, Direction.UP); //Figured this is usually more practical
    }

    @Override
    public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction dir) {
        if(!DirectionHelper.in6Dirs(dir)) return 0;
        BlockEntity ent = level.getBlockEntity(pos);
        if (ent instanceof SignalFullBlockEntity be) {
            return Math.clamp(be.getOutputByDir(dir.getOpposite()),0,15);
        }
        return 0;
    }

    @Override
    public int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction dir) {return 0;}

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, NORM);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.box(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
    }

    @Override
    protected BlockState realRotate(BlockState state, Direction axis){
        BlockState s = rotFacing(state, axis);
        s = rotNorm(s, axis);
        return s;
    }

    private BlockState rotFacing(BlockState state, Direction axis){
        return state.setValue(FACING, DirectionHelper.rotate(state.getValue(FACING), axis));
    }

    private BlockState rotNorm(BlockState state, Direction axis){
        return state.setValue(NORM, DirectionHelper.rotate(state.getValue(NORM), axis));
    }

    private BlockState doubleRotNorm(BlockState state){
        Direction axis = state.getValue(FACING);
        return rotNorm(rotNorm(state, axis),axis);
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rot) {
        return switch(rot){
            case Rotation.CLOCKWISE_90 -> rotNorm(state, state.getValue(FACING)); 
            case Rotation.CLOCKWISE_180 -> doubleRotNorm(state); 
            default -> rotNorm(state, state.getValue(FACING).getOpposite());
        };
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        Rotation rot = mirror.getRotation(state.getValue(FACING));
        return rotate(state, rot);
    }

}
