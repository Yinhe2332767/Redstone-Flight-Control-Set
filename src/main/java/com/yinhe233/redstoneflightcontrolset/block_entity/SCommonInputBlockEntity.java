package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SCommonInputBlockEntity extends SPairedInputBlockEntity{

    public SCommonInputBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public SCommonInputBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.SCOMMON_INPUT_BE.get(), pos, state);
    }

    @Override
    public int[] processSignal(int front, int left, int right, int back, int up, int down) {
        int[] bb = new int[3]; 
        if(back != 0){
            bb = MathHelper.uncompressInt(back, RedstoneFlightControlSet.S_DIGITS, 3);
        }
        return new int[] {MathHelper.compressInt(new int[] {
            bb[0], 
            bb[1],
            bb[2] + left + up - right - down 
        }, RedstoneFlightControlSet.S_DIGITS), 0, 0, 0, 0, 0};
    }
}