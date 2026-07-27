package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SOutputVBlockEntity extends SOutputBlockEntity{
    public SOutputVBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public SOutputVBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.SOUTPUTV_BE.get(), pos, state);
    }

    @Override
    public boolean hasSigChanged(int[] newSigs){
        if(
            newSigs[1] != this.outputSignals[1] 
            || newSigs[2] != this.outputSignals[2]
            || newSigs[4] != this.outputSignals[4]
            || newSigs[0] != this.outputSignals[0]
        ){return true;}
        return false; 
    }

    @Override
    public BlockPos[] getOutputPoses(){
        return new BlockPos[] {this.neighbors[1],this.neighbors[2],this.neighbors[4],this.neighbors[0]}; 
    }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        int[] sigs = MathHelper.uncompressInt(back, 4);
        int sigWS = sigs[0]; 
        int sigAD = sigs[1]; 
        return new int[] {
            -sigWS, 
            -sigAD, 
            sigAD, 
            0,
            sigWS, 
            0
        };
    }
}
