package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SOutputBlockEntity extends SignalFullBlockEntity{
    public SOutputBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public SOutputBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.SOUTPUT_BE.get(), pos, state);
    }

    @Override
    public int[] getInputs(){
        int[] rst = super.getInputs(); 
        rst[3] = getSNeighborOutput(neighbors[3], dirs[0]);
        return rst;
    }

    @Override
    public boolean hasSigChanged(int[] newSigs){
        if(
            newSigs[1] != this.outputSignals[1] 
            || newSigs[2] != this.outputSignals[2]
            || newSigs[4] != this.outputSignals[4]
            || newSigs[5] != this.outputSignals[5]
        ){return true;}
        return false; 
    }

    @Override //up-w, left-d, right-a, down-s
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        int[] sigs = MathHelper.uncompressInt(back, RedstoneFlightControlSet.S_DIGITS, 3);
        int sigWS = sigs[0]; 
        int sigAD = sigs[1]; 
        int sigCm = sigs[2];
        return new int[] { //Being java, rewriting instead of adding arraies is slightly more efficient
            0, 
            Math.clamp(-sigAD + sigCm, -15, 15), 
            Math.clamp(sigAD + sigCm, -15, 15), 
            0, 
            Math.clamp(sigWS + sigCm, -15, 15), 
            Math.clamp(-sigWS + sigCm, -15, 15)
        };
    }

    // @Override
    // public BlockPos[] getOutputPoses() {
    //     return new BlockPos[] {neighbors[1],neighbors[2],neighbors[4],neighbors[5]};
    // }
}
