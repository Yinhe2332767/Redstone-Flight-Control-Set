package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SPairedInputBlockEntity extends PairedIOBlockEntity{

    public SPairedInputBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public SPairedInputBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.SPAIRED_INPUT_BE.get(), pos, state);
    }

    @Override
    protected int[] getInputs(){
        int[] signals = new int[6]; 
        for(int i=0; i<signals.length; i++){
            if(i == 3) signals[i] = getSNeighborOutput(this.neighbors[i], this.dirs[0], 
                this.dirs[3], this.dirs[0], 
                this.dirs[2], this.dirs[1]);
            else signals[i] = getNeighborOutput(this.neighbors[i], this.dirs[i].getOpposite()); 
        }
        return signals;
    }

    @Override
    public boolean hasSigChanged(int[] newSigs){
        if(
            newSigs[0] != this.outputSignals[0] 
        ){return true;}
        
        return false; 
    }

    @Override
    public BlockPos[] getOutputPoses(){
        return new BlockPos[] {this.neighbors[0]}; 
    }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        int[] bb = new int[3]; 
        if(back != 0){
            bb = MathHelper.uncompressInt(back, RedstoneFlightControlSet.S_DIGITS, 3);
        }
        int sumA = left - up; 
        int sumB = right - down;
        return new int[] {MathHelper.compressInt(new int[] {
            Math.clamp(sumA + bb[0], -15, 15), 
            Math.clamp(sumB + bb[1], -15, 15),
            bb[2]
        }, RedstoneFlightControlSet.S_DIGITS), 0, 0, 0, 0, 0};
    }
}