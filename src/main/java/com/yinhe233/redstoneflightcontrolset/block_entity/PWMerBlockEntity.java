package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.block.PWMerBlock;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.PWMOut;
// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Logic: back as HIGH, back-1 as LOW, back-1 as LOW, highest of left and right (/15*100%) as DUTY CYCLE
 */
public class PWMerBlockEntity extends SignalProcessorBlockEntity{
    protected PWMOut output;

    public PWMerBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.PWMER_BE.get(), pos, state);
    }

    public PWMerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
        this.output = new PWMOut();
    }

    private void stateToggler(int max){
        BlockState bs = level.getBlockState(worldPosition);
        boolean lit = bs.getValue(PWMerBlock.ACTIVATED);
        if(max > 0 && !lit){
            level.setBlock(worldPosition, bs.setValue(PWMerBlock.ACTIVATED, true), 3);
        }else if(max <= 0 && lit){
            level.setBlock(worldPosition, bs.setValue(PWMerBlock.ACTIVATED, false), 3);
        }
    }

    @Override
    public int processSignal(int back, int left, int right){
        if(back<=0){return 0;}
        double db = (double)back;
        int max = Math.max(left, right); 
        stateToggler(max);
        double tar = db-1 + Math.min((double)max,15.0)/15.0;
        int out = this.output.setAndGetOut(tar);
        return out;
    }
}
