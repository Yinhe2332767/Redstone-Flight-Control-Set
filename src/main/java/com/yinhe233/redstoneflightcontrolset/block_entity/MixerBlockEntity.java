package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;
// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class MixerBlockEntity extends PWMerBlockEntity implements MenuedBlockEntity{
    protected double[] weights = new double[] {0.5, 0.5, 0.5}; //w_l, w_r, w_b
    protected int rs_max = 19; 
    protected final double W_PACKAGE_SCALER = 100; 

    public MixerBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.MIXER_BE.get(), pos, state);
    }

    public MixerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
    }

    @Override
    public int processSignal(int back, int left, int right){
        return Math.clamp(this.output.setAndGetOut(back*weights[2]+left*weights[0]+right*weights[1]), -rs_max, rs_max);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putIntArray("mix_weights", MathHelper.packgeIntoInts(weights, W_PACKAGE_SCALER));
        tag.putShort("mix_maxo", (short)this.rs_max); 
    }

    @Override
    protected void loadAdditional(CompoundTag tag, Provider registries) {
        super.loadAdditional(tag, registries);
        this.weights = MathHelper.unpackFromInts(tag.getIntArray("mix_weights"), W_PACKAGE_SCALER);
        this.rs_max = tag.getShort("mix_maxo");
        if(this.rs_max == 0) this.rs_max=19;
    }

    /** {wi, wp, wd, vi, ni, nd, di, dd, dclim, maxo, lm, rm, lt, rt}
     * -> 
     * {wi, di, wp, wd, dd}, vi, set(ni,nd), set(clim), maxo, lm, rm, lt, rt
     * */ 
    @Override
    public void setAll(short[] data) {
        this.weights[0] = MathHelper.unpackFromShort(data[0], W_PACKAGE_SCALER);
        this.weights[1] = MathHelper.unpackFromShort(data[1], W_PACKAGE_SCALER);
        this.weights[2] = MathHelper.unpackFromShort(data[2], W_PACKAGE_SCALER); 
        this.rs_max = data[3];
        sendBlockUpdated();
    }

    @Override
    public short[] getAll() {
        return new short[] {
            MathHelper.packageIntoShort(this.weights[0], W_PACKAGE_SCALER), 
            MathHelper.packageIntoShort(this.weights[1], W_PACKAGE_SCALER), 
            MathHelper.packageIntoShort(this.weights[2], W_PACKAGE_SCALER),
            (short)this.rs_max
        };
    }
}
