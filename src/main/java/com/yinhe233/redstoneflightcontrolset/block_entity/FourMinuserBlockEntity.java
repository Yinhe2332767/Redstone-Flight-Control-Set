package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class FourMinuserBlockEntity extends AddMinuserBlockEntity{

    public FourMinuserBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state); 
    }

    public FourMinuserBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.FOUR_MINUSER_BE.get(), pos, state); 
    }

    @Override
    protected void initPositives(){
        this.postives = new boolean[] {false, false, false, false};
    }
}
