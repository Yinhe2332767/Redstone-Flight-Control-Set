package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class MOSFETBlockEntity extends SignalFullBlockEntity{

    public MOSFETBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public MOSFETBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.MOSFET_BE.get(), pos, state);
    }

    @Override
    public boolean hasSigChanged(int[] newSigs){
        if(
            newSigs[0] != this.outputSignals[0] 
        ){return true;}
        return false; 
    }

    @Override //always back to front
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        return up > 0 ? new int[] {back,0,0,0,0,0} : new int[] {0,0,0,0,0,0};
    }

    // @Override
    // public BlockPos[] getOutputPoses() {
    //     return new BlockPos[] {this.neighbors[0]};
    // }

}
