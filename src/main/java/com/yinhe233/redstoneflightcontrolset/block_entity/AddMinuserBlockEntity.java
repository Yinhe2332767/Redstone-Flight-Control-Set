package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class AddMinuserBlockEntity extends PairedInputBlockEntity{

    public AddMinuserBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state); 
    }

    public AddMinuserBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.ADD_MINUSER_BE.get(), pos, state); 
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
        int sum = back; 
        sum += this.processHelper(left, right, this.postives[0], this.postives[1]);
        sum += this.processHelper(up, down, this.postives[2], this.postives[3]);
        return new int[] {sum, 0, 0, 0, 0, 0};
    }

    // @Override
    // public BlockPos[] getOutputPoses() {
    //     return new BlockPos[] {this.neighbors[0]};
    // }

}
