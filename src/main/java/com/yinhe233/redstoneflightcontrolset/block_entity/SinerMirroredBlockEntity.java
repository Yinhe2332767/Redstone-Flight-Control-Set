package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SinerMirroredBlockEntity extends SinerBlockEntity{

    public SinerMirroredBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.SINER_MIRRORED_BE.get(), pos, state);
    }

    public SinerMirroredBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
    }

    @Override
    public Direction[] getDirs(Direction facing, Direction norm) {
        return (Direction[]) MathHelper.swap(super.getDirs(facing, norm), 1, 2);
    }

    @Override
    public int processSignal(int back, int left, int right){
        return super.processSignal(back, right, left);
    }
}
