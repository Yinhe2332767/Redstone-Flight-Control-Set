package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SignalPasserBlockEntity extends SignalFullBlockEntity{

    public SignalPasserBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.SIGNAL_PASSER_BE.get(), pos, state);
    }

    public SignalPasserBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
    }

    @Override // front, left, right, back, up, down
    public Direction[] getDirs(Direction facing, Direction horirot) {
        return new Direction[] {Direction.NORTH, Direction.WEST, Direction.EAST, Direction.SOUTH, Direction.UP, Direction.DOWN};
    }

    // @Override
    // public BlockPos[] getOutputPoses() {
    //     return this.neighbors;
    // }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        return new int[] {back, right, left, front, down, up};
    }

}