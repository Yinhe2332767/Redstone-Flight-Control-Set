package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class MOSFETLBlockEntity extends MOSFETBlockEntity{

    public MOSFETLBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public MOSFETLBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.MOSFETL_BE.get(), pos, state);
    }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        return super.processSignal(front, back, right, left, up, down);
    }

}
