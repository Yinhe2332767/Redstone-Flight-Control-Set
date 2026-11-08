package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.block.HOLCBlock;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class HOLCBlockEntity extends SignalProcessorBlockEntity implements MenuedBlockEntity{
    protected int high = 15; 
    protected int low = 14; 
    protected int onLvl = 15; 
    protected boolean inverted = false; 

    public HOLCBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.HOLC_BE.get(), pos, state);
    }

    public HOLCBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
    }

    private void turnOff(){
        BlockState bs = level.getBlockState(worldPosition);
        boolean lit = bs.getValue(HOLCBlock.ACTIVATED);
        if(lit){
            level.setBlock(worldPosition, bs.setValue(HOLCBlock.ACTIVATED, false), 3);
        }
    }

    private void turnOn(){
        BlockState bs = level.getBlockState(worldPosition);
        boolean lit = bs.getValue(HOLCBlock.ACTIVATED);
        if(!lit){
            level.setBlock(worldPosition, bs.setValue(HOLCBlock.ACTIVATED, true), 3);
        }
    }

    @Override
    public int processSignal(int back, int left, int right) {
        if(inverted){
            if(back >= high){
                turnOn(); 
                return onLvl; 
            }else if(back < low){
                turnOff(); 
                return 0; 
            }
        }else{
            if(back >= high){
                turnOff(); 
                return 0; 
            }else if(back < low){
                turnOn(); 
                return onLvl; 
            }
        }
        return outputSignal; 
    }

    @Override
    public void setAll(short[] data) {
        this.onLvl = data[0]; 
        this.inverted = data[1] > 0; 
        this.low = data[2]; 
        this.high = data[3]; 
        crackUpdateProtection();
        updateOutput(1);
    }

    @Override
    public short[] getAll() {
        return new short[] {
            (short)this.onLvl, 
            MathHelper.packageIntoShort(inverted),
            (short)this.low,
            (short)this.high,
        };
    }
    
    @Override
    protected void saveAdditional(CompoundTag tag, Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putShort("holc_high", (short)this.high);
        tag.putShort("holc_low", (short)this.low);
        tag.putShort("holc_onlvl", (short)this.onLvl);
        tag.putBoolean("holc_inv", inverted);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, Provider registries) {
        super.loadAdditional(tag, registries);
        this.high = tag.getShort("holc_high"); 
        this.low = tag.getShort("holc_low"); 
        this.onLvl = tag.getShort("holc_onlvl");
        this.inverted = tag.getBoolean("holc_inv");
    }
}
