package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class QuadDecoderBlockEntity extends SignalFullBlockEntity{
    public QuadDecoderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public QuadDecoderBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.QUAD_DECODER_BE.get(), pos, state);
    }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        // uldr = WASD, f = L, b = R
        // L = W+D, R = W+A
        // Reverse track: W = L+R, A = R-L
        return new int[] {up+right-down-left, back-front, front-back, up+left-down-right, front+back, -front-back};
    }

    // @Override
    // public BlockPos[] getOutputPoses() {
    //     return this.neighbors;
    // }
}
