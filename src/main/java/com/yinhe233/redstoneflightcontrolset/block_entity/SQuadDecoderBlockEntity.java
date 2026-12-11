package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SQuadDecoderBlockEntity extends SOutputBlockEntity{
    public SQuadDecoderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public SQuadDecoderBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.SQUAD_DECODER_BE.get(), pos, state);
    }

    @Override //{front, left, right, back, up, down} {\, WD, SA, \, WA, SD}
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        // u = WA, d = SD, l = WD, r = SA
        int[] sigs = MathHelper.uncompressInt(back, RedstoneFlightControlSet.S_DIGITS, 3);
        int sigWS = sigs[0]; 
        int sigAD = sigs[1]; 
        int sigCm = sigs[2];
        return new int[] {
            0, 
            Math.clamp(sigWS-sigAD + sigCm, -15, 15), 
            Math.clamp(sigAD-sigWS + sigCm, -15, 15), 
            0, 
            Math.clamp(sigWS+sigAD + sigCm, -15, 15), 
            Math.clamp(-sigWS-sigAD + sigCm, -15, 15)};
    }

    // @Override
    // public BlockPos[] getOutputPoses() {
    //     return this.neighbors;
    // }
}
