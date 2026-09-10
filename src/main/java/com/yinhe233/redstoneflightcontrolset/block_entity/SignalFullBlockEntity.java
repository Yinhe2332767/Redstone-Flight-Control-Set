package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.block.SignalFullBlock;
import com.yinhe233.redstoneflightcontrolset.utils.DirectionHelper;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public abstract class SignalFullBlockEntity extends SimpleRSInOutBlockEntity{
    // 缓存当前输出信号&dirs
    protected int[] outputSignals = new int[6];
    protected boolean outputChanged = false; 
    
    public SignalFullBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state); 
    }

    /** Returns directions in {front, left, right, back, up, down} */
    @Override 
    public Direction[] getDirs(Direction facing, Direction norm){
        if (errored) return new Direction[6];
        return new Direction[] {
            facing, 
            DirectionHelper.fakeCross(norm, facing), 
            DirectionHelper.fakeCross(facing, norm), 
            facing.getOpposite(),
            norm, 
            norm.getOpposite()
        };
    }

    @Override 
    public void updateDirs(){
        if (errored) return; 
        BlockState selfState = this.getBlockState();
        if (selfState == null) {
            raiseError();
            return;
        }
        Direction facing = selfState.getValue(SignalFullBlock.FACING);
        Direction norm = selfState.getValue(SignalFullBlock.NORM);
        if (MathHelper.hasNull(new Object[] {facing, norm})) {
            raiseError();
            return;
        }
        this.dirs = getDirs(facing, norm); 
        this.dir2Index.clear();
        for(int i=0; i<this.dirs.length; i++){
            this.dir2Index.put(this.dirs[i], i);
        }
    }

    protected boolean hasSigChanged(int[] newSig){
        if (errored) return false;
        for(int i=0; i<6; i++){
            if(newSig[i] != this.outputSignals[i]){return true;}
        }
        return false; 
    }

    /** Contains an universal signal change detector. Is liteally scan over all faces though, which is not efficient. 
     * Should override hasSigChanged() to a more efficient form whenever possible. 
     * */
    @Override
    public boolean updateOutput(long tickTime) {
        if(!super.updateOutput(tickTime)) return false;

        // 6in6out
        int[] signals = getInputs();

        // 执行自定义公式
        int[] newOutput = this.processSignal(signals);
        this.outputChanged = this.hasSigChanged(newOutput);

        // 信号变化时通知方块更新红石
        if (this.outputChanged) {
            this.outputSignals = newOutput;
            this.outputChanged = false;
            enforce0tUpdate(tickTime);
            sendBlockUpdated();
            return true; 
        }
        return false;
    }

    public int[] getOutputs(){
        return this.outputSignals;
    }

    public int getOutputByDir(Direction side){
        if (errored) return 0;
        return this.outputSignals[this.dir2Index.get(side)];
    }

    /**
     * Override this function for redstone processes. Need also to implement setting this.outputChange=true when output is updated.
     * @param 6 directional RS inputs (0~15) {front, left, right, back, up, down}
     * @return 6 directional RS outputs of this tick (0~15) {front, left, right, back, up, down}
     */
    public abstract int[] processSignal(int front, int left, int right, int back, int up, int down);

    /**
     * Array form for compact usage. No need to implement. 
     * @param sigs RS signal inputs {front, left, right, back, up, down}
     * @return RS signal outputs {front, left, right, back, up, down}
     */
    public int[] processSignal(int[] sigs){
        return this.processSignal(sigs[0],sigs[1],sigs[2],sigs[3],sigs[4],sigs[5]);
    }
}
