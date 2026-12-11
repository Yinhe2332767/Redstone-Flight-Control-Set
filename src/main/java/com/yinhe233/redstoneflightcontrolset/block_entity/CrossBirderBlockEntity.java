package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CrossBirderBlockEntity extends CrossPIDerBlockEntity{ 

    public CrossBirderBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.CROSS_BIRDER_BE.get(), pos, state);
    }

    public CrossBirderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
        // this.input = new SelfCorrectData(0,1,0.3,true); 
        // this.input.setCyclingRange(-19,19);
    }

    /** Secret constructor for declaring nested BirderBEs */
    public CrossBirderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, boolean ghost){
        this(type, pos, state);
        ghostBE = ghost; 
    }

}
