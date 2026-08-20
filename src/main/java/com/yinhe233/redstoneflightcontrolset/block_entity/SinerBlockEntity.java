package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;
// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;
import com.yinhe233.redstoneflightcontrolset.utils.SelfCorrectData;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Logic: WASD mix from back, phase from left, common from right. Has a mirrored version that flippes LR
 */
public class SinerBlockEntity extends SignalProcessorBlockEntity implements MenuedBlockEntity{

    private short phaseShift = 0;
    private short outLim = 15; 
    private double theta1 = 0;
    private double theta2 = 0;
    private double theta3 = 0;
    private double theta4 = 0;
    private boolean otherway = false; 
    protected SelfCorrectData theta0 = new SelfCorrectData(0, 1);

    public SinerBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.SINER_BE.get(), pos, state);
    }

    public SinerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
    }

    @Override //{front, left, right, back, up, down} -> neighbor's, to dir of this {front, back, left, right}
    protected int[] getInputs(){
        int[] signals = new int[6]; 
        signals[3] = getNeighborOutput(this.neighbors[3], this.dirs[0]);
        signals[1] = getSNeighborOutput(this.neighbors[1], this.dirs[2], this.dirs[2], this.dirs[1], this.dirs[0], this.dirs[3]);
        signals[2] = getNeighborOutput(this.neighbors[2], this.dirs[1]);
        return signals;
    } //take 3, 1, 2

    private int sigHelper(double ws, double ad, double theta, int right){
        // W=sin, S=-sin, A=-cos, D=cos. If otherway, A<->D
        double sig = ws * Math.sin(theta);
        if(this.otherway) sig += ad * Math.cos(theta);
        else sig -= ad * Math.cos(theta);
        return Math.clamp(((int)sig) + right, -outLim, outLim);
    }

    private double angleLookup(int y, int x){
        // return Math.atan2(y, x); // Haha navigator is not using sin cos. Well that kind of makes sense cause vector'll be inhomogenious
        double ang = MathHelper.d2r((short)(y*6));
        return x < 0 ? Math.PI-ang : ang;
    }

    @Override
    public int processSignal(int back, int left, int right){
        // back: combined WASD signal; left: packed 4-way vector; right: Common shift; out: packed 4-blade signal
        int[] wasd = MathHelper.uncompressInt(back, 4, 3); //ws, ad, cm
        int[] phaseVec = MathHelper.uncompressInt(left, 4); //r-l, f-b
        // out: WASD blades (dir@phaseVec=[0,-1])
        // phase[0] = sin(theta_1), phase[1] = -cos(theta_1)
        // theta1 = Math.atan2(phaseVec[0], -phaseVec[1]); 
        theta1 = angleLookup(phaseVec[0], -phaseVec[1]);
        theta1 = MathHelper.circularAdd(theta1, MathHelper.d2r(phaseShift), 2*Math.PI);
        theta2 = MathHelper.circularAdd(theta1, Math.PI/2, 2*Math.PI);
        theta3 = MathHelper.circularAdd(theta2, Math.PI/2, 2*Math.PI);
        theta4 = MathHelper.circularAdd(theta3, Math.PI/2, 2*Math.PI);
        return MathHelper.compressInt(new int[] {
            sigHelper(wasd[0], wasd[1], theta1, right+wasd[2]),
            sigHelper(wasd[0], wasd[1], theta2, right+wasd[2]),
            sigHelper(wasd[0], wasd[1], theta3, right+wasd[2]),
            sigHelper(wasd[0], wasd[1], theta4, right+wasd[2]),
        }, 4); 
    }

    @Override
    public void setAll(short[] data) {
        this.phaseShift = data[0];
        this.outLim = data[1]; 
        this.otherway = MathHelper.unpackFromShort(data[2]);
        sendBlockUpdated();
    }

    @Override
    public short[] getAll() {
        return new short[] {
            this.phaseShift,
            this.outLim,
            MathHelper.packageIntoShort(this.otherway)
        };
    }

    @Override
    protected void saveAdditional(CompoundTag tag, Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putShort("siner_shift", this.phaseShift);
        tag.putShort("siner_lim", this.outLim);
        tag.putBoolean("siner_rev", this.otherway);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, Provider registries) {
        super.loadAdditional(tag, registries);
        this.phaseShift = tag.getShort("siner_shift");
        this.outLim = tag.getShort("siner_lim");
        this.otherway = tag.getBoolean("siner_rev");
    }
}
