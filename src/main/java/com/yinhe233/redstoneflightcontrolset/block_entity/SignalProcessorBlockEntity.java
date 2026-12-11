package com.yinhe233.redstoneflightcontrolset.block_entity;

// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public abstract class SignalProcessorBlockEntity extends SimpleRSInOutBlockEntity {
    protected int outputSignal = 0;

    public SignalProcessorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    // @Override
    // public BlockPos[] getOutputPoses(){
    //     if (errored) return new BlockPos[1];
    //     return new BlockPos[] {this.neighbors[0]}; 
    // }

    @Override
    public boolean updateOutput(long tickTime) {
        if(!super.updateOutput(tickTime)) return false;

        // 6in6out
        int[] signals = getInputs();

        // 执行自定义公式
        int newOutput = this.processSignal(signals[3],signals[1],signals[2]);

        // 信号变化时通知方块更新红石
        if (newOutput != this.outputSignal) {
            this.outputSignal = newOutput;
            enforce0tUpdate(tickTime);
            sendBlockUpdated();
            return true; 
        }
        return false;
    }

    /**
     * Get signal from back and side then do something to output to front
     * @param back back RS signal (0~15)
     * @param left left RS signal (0~15)
     * @param right right RS signal (0~15)
     * @return RS signal of this tick (0~15)
     */
    public abstract int processSignal(int back, int left, int right);

    // @Override 
    // public void sendBlockUpdated(){
    //     super.sendBlockUpdated(); 
        // if (level instanceof ServerLevel sl) {
        //     sl.updateNeighborsAt(this.neighbors[0], sl.getBlockState(this.neighbors[0]).getBlock()); 
        // }
    // }

    @Override 
    public int getOutputByDir(Direction side){
        if (errored || side != this.dirs[0]) return 0;
        return this.outputSignal;
    }
}