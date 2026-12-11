package com.yinhe233.redstoneflightcontrolset.block_entity;

// import java.util.ArrayList;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;
// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Logic: WASD mix from back, phase from left, common from right. Has a mirrored version that flippes LR
 */
public class SinerBlockEntity extends SignalProcessorBlockEntity implements MenuedBlockEntity{ //FIN TODO add vertical support

    private short phaseShift = 0;
    private short outLim = 15; 
    private double theta1 = 0;
    private double theta2 = 0;
    private double theta3 = 0;
    private double theta4 = 0;
    // private ArrayList<Double> thetaMs = new ArrayList<Double>();
    private boolean otherway = false; 
    private double thetaBuffer = 0;
    // private double theta0 = 0;
    // private double tpr = 0; 
    // private double rpt = 0; 
    // private double thetaThrough = 0; 
    // private final int CALI_TIME = 20; //Every how much ticks to update rpm count
    private int s1; 
    private int s2; 
    private int s3; 
    private int s4;

    // double debugT1 = 0;

    public SinerBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.SINER_BE.get(), pos, state);
    }

    public SinerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
    }

    @Override //{front, left, right, back, up, down} -> neighbor's, to dir of this {front, back, left, right}
    protected int[] getInputs(){
        int[] signals = new int[6]; 
        signals[3] = getSNeighborOutput(this.neighbors[3], this.dirs[0]);
        signals[1] = getSNeighborOutput(this.neighbors[1], this.dirs[2]);
        signals[2] = getNeighborOutput(this.neighbors[2], this.dirs[1]);
        return signals;
    } //take 3, 1, 2

    private int sigHelper(double ws, double ad, double theta, int right){
        // W=sin, S=-sin, A=-cos, D=cos. If otherway, A<->D
        double sig = ws * Math.cos(theta);
        sig -= ad * Math.sin(theta);
        return Math.clamp(((int)sig) + right, -outLim, outLim);
    }

    private double angleLookup(int y, int x){
        // return Math.atan2(y, x); // Haha navigator is not using sin cos. Well that kind of makes sense cause vector'll be inhomogenious
        double ang = MathHelper.d2r((short)(x*6));
        return MathHelper.in2pi(y < 0 ? Math.PI-ang : ang);
    }

    // protected double getTheta0(double rpt){
    //     double rst = 0;
    //     int n = thetaMs.size();
    //     double rbf = 0; 
    //     for(int i=0; i<n; i++){
    //         rst += thetaMs.get(i) + rbf; 
    //         rbf += rpt;
    //         if(otherway){
    //             if(i<n-1 && thetaMs.get(i) < thetaMs.get(i+1)){
    //                 rbf += 2*Math.PI;
    //             }
    //         }else{
    //             if(i<n-1 && thetaMs.get(i) > thetaMs.get(i+1)){
    //                 rbf -= 2*Math.PI;
    //             }
    //         }
    //     }
    //     return MathHelper.in2pi(rst/n);
    // }

    @Override
    public int processSignal(int back, int left, int right){
        // back: combined WASD signal; left: packed 4-way vector; right: Common shift; out: packed 4-blade signal
        int[] wasd = MathHelper.uncompressInt(back, RedstoneFlightControlSet.S_DIGITS, 3); //ws, ad, cm
        int[] phaseVec = MathHelper.uncompressInt(left, RedstoneFlightControlSet.S_DIGITS); //r-l, f-b
        // Correct theta1
        thetaBuffer = angleLookup(-phaseVec[1], phaseVec[0]); //flip due to S-reading convention
        // if(thetaMs.size()>1){
        //     debugT1 = otherway ? 
        //         -MathHelper.circularMinus(thetaMs.getLast(), thetaBuffer, 2*Math.PI): 
        //         MathHelper.circularMinus(thetaBuffer, thetaMs.getLast(), 2*Math.PI); 
        //     thetaThrough += debugT1;
        // }
        // thetaMs.add(thetaBuffer);
        // tpr++; 
        //Rotor can go through 76.8deg per tick => measurement can be +-76.8deg. Try correct by asserting constant rpm and matching a standard model with measurements
        // if(tpr >= CALI_TIME){ 
        //     if(thetaThrough == 0) return 0;
        //     rpt = thetaThrough / tpr; 
        //     // E = (theta0-thetaMs[-1])^2 + (theta0-rpt-thetaMs[-2])^2 + ...
        //     // => E = n*theta0^2 - 2*(thetaMs[-1]+(thetaMs[-2]+rpt)+(thetaMs[-3]+2*rpt)+...)*theta0 + Some Constant
        //     // => min(E,theta0) = min(n*theta0^2 - 2*f(thetaMs,rpt)*theta0) = min(n*theta0^2 - 2*F_is_a_constant_wrt_theta0*theta0)
        //     // => theta0 = f(thetaMs,rpt)/n. To confirm E''(theta0) = 2*n > 0 @ n > 0. 
        //     theta0 = getTheta0(rpt); //matching offset
        //     tpr = 0; 
        //     thetaThrough = 0;
        //     double thetaLast = thetaMs.getLast(); 
        //     thetaMs.clear();
        //     thetaMs.add(thetaLast); 
        // }
        // out: WASD blades (dir@phaseVec=[0,-1])
        // theta0 = MathHelper.circularAdd(theta0, rpt, 2*Math.PI);
        theta1 = MathHelper.circularAdd(thetaBuffer, MathHelper.d2r(phaseShift), 2*Math.PI); // = theta0 + ...
        theta2 = MathHelper.circularAdd(theta1, Math.PI/2, 2*Math.PI);
        theta3 = MathHelper.circularAdd(theta2, Math.PI/2, 2*Math.PI);
        theta4 = MathHelper.circularAdd(theta3, Math.PI/2, 2*Math.PI);
        s1 = sigHelper(wasd[0], wasd[1], theta1, right+wasd[2]);
        s3 = sigHelper(wasd[0], wasd[1], theta3, right+wasd[2]);
        if(otherway){
            s4 = sigHelper(wasd[0], wasd[1], theta2, right+wasd[2]);
            s2 = sigHelper(wasd[0], wasd[1], theta4, right+wasd[2]);
        }else{
            s2 = sigHelper(wasd[0], wasd[1], theta2, right+wasd[2]);
            s4 = sigHelper(wasd[0], wasd[1], theta4, right+wasd[2]);
        }
        // debugerFc.logArr("DEBUG_ARR: [ws, ad, cm, pvrl, pvfb, theta1, theta2, theta3, theta4, sig1, sig2, sig3, sig4]", 
        //     new double[] {wasd[0], wasd[1], wasd[2]+right, phaseVec[0], phaseVec[1], theta1, theta2, theta3, theta4, s1,s2,s3,s4}
        // );
        return MathHelper.compressInt(new int[] {
            s1,
            s2,
            s3,
            s4
        }, RedstoneFlightControlSet.S_DIGITS); 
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
