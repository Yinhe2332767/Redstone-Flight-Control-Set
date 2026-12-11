package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;
// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SinerOutBlockEntity extends SignalFullBlockEntity{
    public SinerOutBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public SinerOutBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.SINER_OUT_BE.get(), pos, state);
    }

    @Override
    public boolean hasSigChanged(int[] newSigs){
        if(
            newSigs[0] != this.outputSignals[0] ||
            newSigs[1] != this.outputSignals[1] ||
            newSigs[2] != this.outputSignals[2] ||
            newSigs[4] != this.outputSignals[4] ||
            newSigs[5] != this.outputSignals[5]
        ){return true;}
        
        return false; 
    }

    // protected int processHelper(int a, int b, boolean posA, boolean posB){
    //     int sum = 0; 
    //     if(posA){sum += a;}else{sum -= a;}
    //     if(posB){sum += b;}else{sum -= b;}
    //     return sum;
    // }

    // @Override
    // public BlockPos[] getOutputPoses(){
    //     return new BlockPos[] {this.neighbors[0],this.neighbors[1],this.neighbors[2],this.neighbors[4],this.neighbors[5]}; 
    // }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) { //up<->w_blade, left<->d_blade
        int[] bb = new int[4]; 
        if(back != 0){ //wasd_blade
            bb = MathHelper.uncompressInt(back, RedstoneFlightControlSet.S_DIGITS, 4);
        }
        return new int[] {MathHelper.compressInt(new int[] {-bb[0], -bb[1], -bb[2], -bb[3]}, RedstoneFlightControlSet.S_DIGITS), 
            Math.max(0,bb[3]), 
            Math.max(0,bb[1]), 
            0, 
            Math.max(0,bb[0]), 
            Math.max(0,bb[2])
        };
    }
}
