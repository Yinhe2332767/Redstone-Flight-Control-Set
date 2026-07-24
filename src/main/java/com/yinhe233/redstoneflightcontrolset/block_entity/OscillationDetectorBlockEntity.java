package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class OscillationDetectorBlockEntity extends SignalProcessorBlockEntity implements MenuedBlockEntity{

    enum Sign{P,Z,N}; 
    Sign currentSign = Sign.Z; 
    boolean zeroCrossed = false; 
    short deadZone = 0; 
    short outSig = 15; 

    public OscillationDetectorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state); 
    }

    public OscillationDetectorBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.OSCI_DETECTOR_BE.get(), pos, state); 
    }

    @Override
    public int processSignal(int back, int left, int right) {
        if(currentSign == Sign.Z){
            if(back > deadZone){
                currentSign = Sign.P; 
            }else if(back < -deadZone){
                currentSign = Sign.N; 
            }
            return 0;
        }
        int rtn = 0; 
        if(back > deadZone && currentSign == Sign.N){
            currentSign = Sign.P; 
            if(zeroCrossed) rtn = outSig; 
            zeroCrossed = !zeroCrossed; 
        }else if(back < -deadZone && currentSign == Sign.P){
            currentSign = Sign.N; 
            if(zeroCrossed) rtn = outSig; 
            zeroCrossed = !zeroCrossed; 
        }
        return rtn; 
    }

    @Override
    public void setAll(short[] data) {
        this.deadZone = data[0]; 
        this.outSig = data[1]; 
    }

    @Override
    public short[] getAll() {
        return new short[] {this.deadZone, this.outSig};
    }

    @Override
    protected void saveAdditional(CompoundTag tag, Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putShort("osci_ddz", this.deadZone);
        tag.putShort("osci_sgl", this.outSig);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, Provider registries) {
        super.loadAdditional(tag, registries);
        this.deadZone = tag.getShort("osci_ddz");
        this.outSig = tag.getShort("osci_sgl");
    }


}
