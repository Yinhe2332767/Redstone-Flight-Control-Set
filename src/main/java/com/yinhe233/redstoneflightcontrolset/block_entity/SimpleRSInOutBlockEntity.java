package com.yinhe233.redstoneflightcontrolset.block_entity;

import java.util.HashMap;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/** Holds a few common variables. No signal processing implemented here due to the vast difference between BE logics */
public abstract class SimpleRSInOutBlockEntity extends BlockEntity {
    protected Direction[] dirs = new Direction[6]; //{front, left, right, back, up, down}
    protected HashMap<Direction, Integer> dir2Index = new HashMap<Direction, Integer>();
    protected BlockPos[] neighbors = new BlockPos[6];
    protected int forceUpdateCounter = 0; 
    protected int forceUpdateAt = 1200; // Every this much tick send a forced direction update, so it'll work with mods rotating blocks in weird ways.
    private long lastUpdatedTick = 0; 
    protected boolean errored = false; 

    /** To make a two-arg constructor: 
     * this(BlockEntityRegister.YOUR_BE.get(), pos, state)
     * First arg defined in xxx.register.BlockEntityRegister
     */
    
    public SimpleRSInOutBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.updateAll();
    }

    /** Returns directions in {front, left, right, back, up, down} */
    public abstract Direction[] getDirs(Direction facing, Direction norm);

    /** Update this.dirs */
    public abstract void updateDirs();

    public BlockPos[] neighborPoses(Direction[] dirs){
        BlockPos[] poses = new BlockPos[dirs.length]; 
        if (errored) return poses; 
        if (worldPosition == null || MathHelper.hasNull(dirs)){
            raiseError();
            return poses;
        } 
        for(int i=0; i<dirs.length; i++){
            poses[i] = worldPosition.relative(dirs[i]);
        }
        return poses;
    }

    /** {front, left, right, back, up, down} */
    public BlockPos[] neighborPoses(){
        return this.neighborPoses(this.dirs);
    }

    public void updateNeighborPoses(){
        if (errored) return;
        this.neighbors = this.neighborPoses();
    }

    public void updateAll(){
        if (errored) return;
        this.updateDirs();
        this.updateNeighborPoses();
    }

    /** Enforces a block update. Used in menu-based blocks. Provided as a toolfunc. Is NOT called in the common process */
    public void sendBlockUpdated(){
        if (errored) return;
        this.setChanged();
        if (this.getLevel() != null && !this.getLevel().isClientSide) {
            this.getLevel().sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
            this.getLevel().updateNeighborsAt(this.getBlockPos(), this.getBlockState().getBlock());
        }
    }

    private int rsGetHelper(BlockPos nb, Direction dir_nb_to){
        if (errored) return 0;
        return Math.max(
            level.getSignal(nb, dir_nb_to), 
            level.getDirectSignal(nb, dir_nb_to.getOpposite()));
    }

    protected int getNeighborOutput(BlockPos nb, Direction dir_nb_to){
        if (errored) return 0;
        if(level.getBlockEntity(nb) instanceof SimpleRSInOutBlockEntity srbe){
            return srbe.getOutputByDir(dir_nb_to);
        }
        return rsGetHelper(nb, dir_nb_to);
    }

    protected int getSNeighborOutput(BlockPos nb, Direction dir_nb_to, Direction p1, Direction n1, Direction p2, Direction n2){
        if (errored) return 0;
        if(level.getBlockEntity(nb) instanceof SimpleRSInOutBlockEntity srbe){
            return srbe.getOutputByDir(dir_nb_to);
        }
        return MathHelper.compressInt(rsGetHelper(nb, p1)-rsGetHelper(nb, n1), rsGetHelper(nb, p2)-rsGetHelper(nb, n2), 4);
    }

    protected int[] getInputs(){
        int[] signals = new int[6]; 
        if (errored) return signals;
        for(int i=0; i<signals.length; i++){
            signals[i] = getNeighborOutput(this.neighbors[i], this.dirs[i].getOpposite()); 
        }
        return signals;
    }

    public abstract BlockPos[] getOutputPoses(); 
    /**
     * return new BlockPos[] {this.neighbors[a], this.neighbors[b], ...}
     */

    public abstract int getOutputByDir(Direction dir); 
    /**
     * Must be able to return an output by specified direction. Can be simply return the only output. 
     */

    protected void forceUpdateAdd(){
        if (errored) return;
        this.forceUpdateCounter++; 
        if(this.forceUpdateCounter > forceUpdateAt){
            this.forceUpdateCounter = 0;
            this.updateAll();
        }
    }

    /**
     * Provides an implementation of force update counting. Please do super.updateOutput() when overriding.
     * Note you do need to enable self-ticking in Block (i.e. @override ... tick(...){super.tick(); level.scheduleTick(pos, this, 1);})
     * @return updated / not-updated
     */
    public boolean updateOutput(long tickTime){
        return this.updateOutputRaw(tickTime);
    }

    protected boolean updateOutputRaw(long tickTime){
        if (errored) return false; 
        if (this.level == null || this.level.isClientSide()) return false;
        if (!shouldUpdate(tickTime)) return false; 
        forceUpdateAdd();
        this.lastUpdatedTick = tickTime; 
        return true;
    }

    /** Call after calculation complete for 0t update chain */
    protected void enforce0tUpdate(long tickTime){
        if (errored) return; 
        for(int i=0; i<6; i++){
            if(level.getBlockEntity(this.neighbors[i]) instanceof SimpleRSInOutBlockEntity be){
                be.updateOutput(tickTime);
            }
        }
    }

    public boolean shouldUpdate(long tickTime) {
        if (errored) return false; 
        return tickTime != lastUpdatedTick;
    }

    protected void raiseError(){
        errored = true; 
        String pos = "UNKNOWN"; 
        if(worldPosition != null){
            pos = worldPosition.toString();
        }
        String msg = "[RSFC]" +
        RedstoneFlightControlSet.trans("error", "1") +pos+ 
        RedstoneFlightControlSet.trans("error", "2");
        RedstoneFlightControlSet.LOGGER.error(msg); 
        if(level instanceof ServerLevel sl) RedstoneFlightControlSet.sayAtA(sl.getServer(), msg);
    }
}