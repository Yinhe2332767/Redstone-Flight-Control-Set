package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SignalDiffuserBlockEntity extends SignalFullBlockEntity{

    public SignalDiffuserBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state); 
    }

    public SignalDiffuserBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.SIGNAL_DIFFUSER_BE.get(), pos, state); 
    }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        return new int[] {back, back, back, 0, back, back};
    }

    // @Override
    // public BlockPos[] getOutputPoses() {
    //     return new BlockPos[] {this.neighbors[0], this.neighbors[1], this.neighbors[2], this.neighbors[4], this.neighbors[5]};
    // }

}
