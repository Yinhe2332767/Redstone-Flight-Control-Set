package com.yinhe233.redstoneflightcontrolset.block_entity;

import java.util.HashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/** Holds a few common variables. No signal processing implemented here due to the vast difference between BE logics */
public abstract class SimpleRSInOutBlockEntity extends BlockEntity {
    protected Direction[] dirs = new Direction[6]; //{front, left, right, back, up, down}
    protected HashMap<Direction, Integer> dir2Index = new HashMap<Direction, Integer>();
    protected BlockPos[] neighbors = new BlockPos[6];
    protected int forceUpdateCounter = 0; 
    protected int forceUpdateAt = 100; // Every this much tick send a forced direction update, so it'll work with mods rotating blocks in weird ways.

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
        this.neighbors = this.neighborPoses();
    }

    public void updateAll(){
        this.updateDirs();
        this.updateNeighborPoses();
    }

    /** Enforces a block update. Used in menu-based blocks. Provided as a toolfunc. Is NOT called in the common process */
    public void sendBlockUpdated(){
        this.setChanged();
        if (this.getLevel() != null && !this.getLevel().isClientSide) {
            this.getLevel().sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
            this.getLevel().updateNeighborsAt(this.getBlockPos(), this.getBlockState().getBlock());
        }
    }

    protected int getNeighborOutput(BlockPos nb, Direction dir_nb_to){
        if(level.getBlockEntity(nb) instanceof SimpleRSInOutBlockEntity srbe){
            return srbe.getOutputByDir(dir_nb_to);
        }
        return Math.max(
            level.getSignal(nb, dir_nb_to), 
            level.getDirectSignal(nb, dir_nb_to.getOpposite()));
    }

    protected int[] getInputs(){
        int[] signals = new int[6]; 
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
    public boolean updateOutput(){
        forceUpdateAdd();
        return true;
    }
}