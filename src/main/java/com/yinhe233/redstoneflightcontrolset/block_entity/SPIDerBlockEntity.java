package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;
// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.HolderLookup.Provider;

public class SPIDerBlockEntity extends CrossPIDerBlockEntity{
    private CrossPIDerBlockEntity cpid2;

    public SPIDerBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.SPIDER_BE.get(), pos, state);
    }

    public SPIDerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
        cpid2 = new CrossPIDerBlockEntity(type, pos, state, true);
    }

    @Override //{front, left, right, back, up, down} -> neighbor's, to dir of this {front, back, left, right}
    protected int[] getInputs(){
        int[] signals = new int[6]; 
        BlockPos back = this.neighbors[3]; 
        signals[0] = getSNeighborOutput(back, this.dirs[0], 
            this.dirs[3], this.dirs[0],
            this.dirs[2], this.dirs[1]
        );
        signals[2] = getNeighborOutput(this.neighbors[1], this.dirs[2]);
        signals[3] = getNeighborOutput(this.neighbors[2], this.dirs[1]);
        return signals;
    }

    @Override
    protected int realProcessSignal(int[] inputs){
        int[] wasd = MathHelper.uncompressInt(inputs[0], RedstoneFlightControlSet.S_DIGITS);
        return MathHelper.compressInt(new int[] {
            super.processSignal(wasd[0], inputs[2], inputs[3]), 
            cpid2.processSignal(wasd[1], inputs[2], inputs[3])
        },
        RedstoneFlightControlSet.S_DIGITS); 
    }

    @Override
    public void setAll(short[] data) {
        cpid2.setAll(data);
        super.setAll(data);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, Provider registries) {
        cpid2.loadAdditional(tag, registries);
        super.loadAdditional(tag, registries);
    }
}
