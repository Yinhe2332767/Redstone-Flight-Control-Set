package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SBirderBlockEntity extends SPIDerBlockEntity{ 

    public SBirderBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.SBIRDER_BE.get(), pos, state);
    }

    public SBirderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
    }

}
