package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class PairedOutputBlockEntity extends PairedIOBlockEntity{

    public PairedOutputBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public PairedOutputBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.PAIRED_OUTPUT_BE.get(), pos, state);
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

    // @Override
    // public BlockPos[] getOutputPoses(){
    //     return new BlockPos[] {this.neighbors[1],this.neighbors[2],this.neighbors[4],this.neighbors[5]}; 
    // }

    protected int processHelper(int a, boolean pos){
        if(pos && a>0)return a;
        if(!pos && a<0)return -a;
        return 0;
    }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        return new int[] {
            0, 
            this.processHelper(front, this.postives[0]), 
            this.processHelper(front, this.postives[1]), 
            0, 
            this.processHelper(back, this.postives[2]), 
            this.processHelper(back, this.postives[3])
        };
    }
}