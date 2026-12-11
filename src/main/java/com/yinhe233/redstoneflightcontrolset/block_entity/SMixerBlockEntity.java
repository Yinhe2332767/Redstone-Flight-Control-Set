package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;
import com.yinhe233.redstoneflightcontrolset.utils.PWMOut;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SMixerBlockEntity extends MixerBlockEntity{
    protected PWMOut[] outs = new PWMOut[3];

    public SMixerBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.SMIXER_BE.get(), pos, state);
    }

    public SMixerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
        for(int i=0; i<outs.length; i++){
            outs[i] = new PWMOut(); 
        }
    }

    @Override
    public int[] getInputs(){
        int[] rst = super.getInputs(); 
        rst[3] = getSNeighborOutput(neighbors[3], dirs[0]);
        rst[1] = getSNeighborOutput(neighbors[1], dirs[2]);
        rst[2] = getSNeighborOutput(neighbors[2], dirs[1]);
        return rst;
    }

    @Override
    public int processSignal(int back, int left, int right){ 
        int[] b = MathHelper.uncompressInt(back, RedstoneFlightControlSet.S_DIGITS,3);
        int[] l = MathHelper.uncompressInt(left, RedstoneFlightControlSet.S_DIGITS,3);
        int[] r = MathHelper.uncompressInt(right, RedstoneFlightControlSet.S_DIGITS,3);
        double ws = weights[2]*b[0] + weights[0]*l[0] + weights[1]*r[0]; 
        double ad = weights[2]*b[1] + weights[0]*l[1] + weights[1]*r[1]; 
        double cm = weights[2]*b[2] + weights[0]*l[2] + weights[1]*r[2]; 
        ws = Math.clamp(ws, -rs_max, rs_max); 
        ad = Math.clamp(ad, -rs_max, rs_max); 
        cm = Math.clamp(cm, -rs_max, rs_max); 
        return MathHelper.compressInt(new int[] {
            this.outs[0].setAndGetOut(ws), 
            this.outs[1].setAndGetOut(ad), 
            this.outs[2].setAndGetOut(cm)
        }, RedstoneFlightControlSet.S_DIGITS);
    }
}
