package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class AnalogMetBlockEntity extends SignalProcessorBlockEntity implements MenuedBlockEntity{

    public AnalogMetBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state); 
    }

    public AnalogMetBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.ANALOG_MET_BE.get(), pos, state); 
    }

    @Override
    public boolean updateOutput(long tickTime){ //dummy return to fit in the structure. 
        return updateOutputRaw(tickTime); 
    }

    @Override //Bridge older versions
    protected void wrongRotation(){
        correctRotation();
    }

    @Override
    public void setAll(short[] data) {
        if(data == null || data.length < 1) return; 
        if (this.outputSignal == data[0]) return;
        this.outputSignal = data[0]; 
        sendBlockUpdated();
    }

    @Override
    public short[] getAll() {
        return new short[] {(short)outputSignal};
    }

    @Override
    public int processSignal(int back, int left, int right) {
        return this.outputSignal;
    }
    
    @Override
    protected void saveAdditional(CompoundTag tag, Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("met_output", this.outputSignal);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, Provider registries) {
        super.loadAdditional(tag, registries);
        this.outputSignal = tag.getInt("met_output");
    }

    @Override
    public int getOutputByDir(Direction dir){
        return this.outputSignal;
    }
}
