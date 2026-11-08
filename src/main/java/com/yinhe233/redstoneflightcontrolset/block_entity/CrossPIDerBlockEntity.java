package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CrossPIDerBlockEntity extends PIDerBlockEntity{
    
    public CrossPIDerBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.CROSS_PIDER_BE.get(), pos, state);
    }

    public CrossPIDerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
    }

    public CrossPIDerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, boolean ghost){
        super(type, pos, state, ghost);
    }

    @Override 
    public int getOutputByDir(Direction side){
        int rst = super.getOutputByDir(side); 
        return rst;
    }

    @Override //{front, left, right, back, up, down} -> neighbor's, to dir of this {front, back, left, right}
    protected int[] getInputs(){
        int[] signals = new int[4]; 
        BlockPos back = this.neighbors[3]; 
        signals[0] = getNeighborOutput(back, this.dirs[0]);
        signals[1] = getNeighborOutput(back, this.dirs[3]);
        signals[2] = getNeighborOutput(this.neighbors[1], this.dirs[2]);
        signals[3] = getNeighborOutput(this.neighbors[2], this.dirs[1]);
        return signals;
    }

    @Override 
    public boolean updateOutput(long tickTime) {
        if(!updateOutputRaw(tickTime)) return false;

        int[] signals = getInputs();

        int newOutput = this.realProcessSignal(signals);

        // 信号变化时通知方块更新红石
        if (newOutput != this.outputSignal) {
            this.outputSignal = newOutput;
            enforce0tUpdate(tickTime);
            sendBlockUpdated(); 
            return true; 
        }
        return false;
    }

    protected int realProcessSignal(int[] inputs){
        return super.processSignal(inputs[0]-inputs[1], inputs[2], inputs[3]);
    }
}
