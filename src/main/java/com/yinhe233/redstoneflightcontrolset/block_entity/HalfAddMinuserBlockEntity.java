package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class HalfAddMinuserBlockEntity extends AddMinuserBlockEntity{

    public HalfAddMinuserBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }
    
    public HalfAddMinuserBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.HALF_ADD_MINUSER_BE.get(), pos, state);
    }

    @Override //always back to front. Process only up and down signals to avoid crossing lines
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        int sum = back; 
        sum += this.processHelper(up, down, this.postives[2], this.postives[3]);
        return new int[] {sum, 0, 0, 0, 0, 0};
    }
    
}
