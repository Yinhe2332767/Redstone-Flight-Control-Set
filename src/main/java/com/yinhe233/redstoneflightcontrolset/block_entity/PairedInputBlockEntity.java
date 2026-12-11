package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class PairedInputBlockEntity extends PairedIOBlockEntity{

    public PairedInputBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public PairedInputBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.PAIRED_INPUT_BE.get(), pos, state);
    }

    @Override
    public boolean hasSigChanged(int[] newSigs){
        if(
            newSigs[0] != this.outputSignals[0] 
            || newSigs[3] != this.outputSignals[3]
        ){return true;}
        
        return false; 
    }

    protected int processHelper(int a, int b, boolean posA, boolean posB){
        int sum = 0; 
        if(posA){sum += a;}else{sum -= a;}
        if(posB){sum += b;}else{sum -= b;}
        return sum;
    }

    // @Override
    // public BlockPos[] getOutputPoses(){
    //     return new BlockPos[] {this.neighbors[0], this.neighbors[3]}; 
    // }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        int sumA = this.processHelper(left, right, this.postives[0], this.postives[1]);
        int sumB = this.processHelper(up, down, this.postives[2], this.postives[3]);
        return new int[] {sumA, 0, 0, sumB, 0, 0};
    }
}