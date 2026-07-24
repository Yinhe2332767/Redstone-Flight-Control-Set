package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class FourAdderBlockEntity extends AddMinuserBlockEntity{

    public FourAdderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state); 
    }

    public FourAdderBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.FOUR_ADDER_BE.get(), pos, state); 
    }

    @Override
    protected void initPositives(){
        this.postives = new boolean[] {true, true, true, true};
    }
}
