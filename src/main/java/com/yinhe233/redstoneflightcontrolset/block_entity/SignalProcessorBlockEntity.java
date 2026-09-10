package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.block.SignalProcessorBlock;
import com.yinhe233.redstoneflightcontrolset.utils.DirectionHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public abstract class SignalProcessorBlockEntity extends SimpleRSInOutBlockEntity {
    // 缓存当前输出信号
    protected int outputSignal = 0;

    public SignalProcessorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    // 每游戏刻执行，更新信号
    @Override
    public boolean updateOutput(long tickTime) {
        if(!super.updateOutput(tickTime)) return false;

        // getSignal(方块坐标, 该方块朝向本方块的方向)
        int[] signals = getInputs();

        int newOutput = this.processSignal(signals[3], signals[1], signals[2]);

        // 信号变化时通知方块更新红石
        if (newOutput != this.outputSignal) {
            this.outputSignal = newOutput;
            enforce0tUpdate(tickTime);
            sendBlockUpdated();
            return true; 
        }
        return false;
    }

    public int getOutput(){
        if (errored) return 0;
        return this.outputSignal;
    }

    @Override
    public int getOutputByDir(Direction dir){
        if (errored) return 0;
        if(dir == this.dirs[0]){
            return this.outputSignal;
        }
        return 0;
    }

    @Override
    public BlockPos[] getOutputPoses(){
        if (errored) return new BlockPos[1];
        return new BlockPos[] {this.neighbors[0]}; 
    }

    /**
     * Get signal from back and side then do something to output to front
     * @param back back RS signal (0~15)
     * @param left left RS signal (0~15)
     * @param right right RS signal (0~15)
     * @return RS signal of this tick (0~15)
     */
    public abstract int processSignal(int back, int left, int right);

    @Override
    public Direction[] getDirs(Direction facing, Direction norm) {
        if (errored) return new Direction[6];
        Direction nrm = Direction.UP; 
        if(facing == Direction.UP){
            nrm = Direction.SOUTH; 
        }else if(facing == Direction.DOWN){
            nrm = Direction.NORTH;
        }
        return new Direction[] {
            facing, 
            DirectionHelper.fakeCross(nrm, facing), 
            DirectionHelper.fakeCross(facing, nrm), 
            facing.getOpposite(),
            nrm, 
            nrm.getOpposite()
        };
    }

    @Override
    public void updateDirs() {
        if (errored) return; 
        BlockState selfState = this.getBlockState();
        if (selfState == null) {
            raiseError();
            return;
        }
        Direction facing = selfState.getValue(SignalProcessorBlock.FACING);
        if (facing == null) {
            raiseError();
            return;
        }
        this.dirs = this.getDirs(facing, facing); 
    }
}