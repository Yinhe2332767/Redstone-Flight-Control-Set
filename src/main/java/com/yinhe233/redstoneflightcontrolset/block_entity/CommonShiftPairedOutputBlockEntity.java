package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CommonShiftPairedOutputBlockEntity extends PairedOutputBlockEntity{
    public CommonShiftPairedOutputBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public CommonShiftPairedOutputBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.COMM_SHIFT_PAIRED_OUTPUT_BE.get(), pos, state);
    }

    @Override
    public boolean hasSigChanged(int[] newSigs){
        if(
            newSigs[1] != this.outputSignals[1] 
            || newSigs[2] != this.outputSignals[2] 
        ){return true;}
        return false; 
    }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        int shift = up-down-front;
        return new int[] {
            0, 
            this.processHelper(back, this.postives[0]) +shift, 
            this.processHelper(back, this.postives[1]) +shift, 
            0, 
            0, 
            0
        };
    }

    // @Override
    // public BlockPos[] getOutputPoses() {
    //     return new BlockPos[] {this.neighbors[1],this.neighbors[2]};
    // }
}
