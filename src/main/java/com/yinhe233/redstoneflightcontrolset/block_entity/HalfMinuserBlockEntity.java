package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class HalfMinuserBlockEntity extends HalfAddMinuserBlockEntity{

    public HalfMinuserBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }
    
    public HalfMinuserBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.HALF_MINUSER_BE.get(), pos, state);
    }

    @Override
    protected void initPositives(){
        this.postives = new boolean[] {false, false, false, false};
    }
}
