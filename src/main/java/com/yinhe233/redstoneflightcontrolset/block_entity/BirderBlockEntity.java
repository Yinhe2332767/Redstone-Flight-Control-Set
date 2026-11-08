package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
// import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;
// import com.yinhe233.redstoneflightcontrolset.utils.SelfCorrectData;
// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;

import net.minecraft.core.BlockPos;
// import net.minecraft.nbt.CompoundTag;
// import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Bypassed. Fun math: turns out this algorithm, in the ideal case, is exaclt equal to PID, yet it's slightly worse due to not using P directly.
 * The block is made as a PIDer skin. 
 * BirderBlockEntity
 */
public class BirderBlockEntity extends PIDerBlockEntity{ 
    // protected double intSpeed = 1.0;
    // protected double derivSpeed = 0.1;
    // protected double wa = 0.5; 
    // protected double wd = 0.5; 
    // protected double outraw = 0;

    public BirderBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.BIRDER_BE.get(), pos, state);
    }

    public BirderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
        // this.input = new SelfCorrectData(0,1,0.3,true); 
        // this.input.setCyclingRange(-19,19);
    }

    /** Secret constructor for declaring nested BirderBEs */
    public BirderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, boolean ghost){
        this(type, pos, state);
        ghostBE = ghost; 
    }

    // @Override
    // public int processSignal(int back, int left, int right){
    //     // debugerFc.ppl("shift",shifter);
    //     processInput(back, left, right);
    //     // Get numbers and crunch
    //     double deriv = this.input.getDerivs()[0]; 
    //     // debugerFc.ppl("deriv",deriv);
    //     this.outraw = Math.clamp(this.outraw + deriv*this.derivSpeed*0.05 + (back-this.shifter)*this.intSpeed*0.05, -maxo, maxo);
    //     // debugerFc.ppl("outraw",outraw);
    //     return this.output.setAndGetOut(Math.clamp(this.outraw*wa*this.leftFilter[0]*this.rightFilter[0] + deriv*wd*this.leftFilter[1]*this.rightFilter[1], -maxo, maxo));
    // }

    // protected short modeRewiring(int mode){
    //     switch (mode) {
    //         case 1:
    //             return 7;
    //         case 2: 
    //             return 8;
    //         default:
    //             return (short)mode;
    //     }
    // }

    // protected short modeRewiringBack(int mode){
    //     switch (mode) {
    //         case 7:
    //             return 1;
    //         case 8: 
    //             return 2;
    //         default:
    //             return (short)mode;
    //     }
    // }

    // @Override 
    // protected void updateMode(int prevMode, int intoMode, double[] filter){
    //     int actualInto = modeRewiring(intoMode);
    //     // debugerFc.ppl("-------------", "--------------");
    //     // debugerFc.ppl("prev",prevMode);
    //     // debugerFc.ppl("into",intoMode);
    //     // debugerFc.ppl("filter",filter);
    //     // debugerFc.ppl("ainto",actualInto);
    //     if(prevMode == actualInto) return; 
    //     if(prevMode == 8) shifter=0;
    //     exitMode(prevMode, filter);
    //     enterMode(actualInto, filter);
    //     // debugerFc.ppl("Switch run-through", 1);
    // }

    // @Override 
    // protected short singleSigChange(int newSig, int prevSig, short liveMode, short tarMode, boolean isToggle, double[] filter){
    //     return super.singleSigChange(newSig, prevSig, liveMode, modeRewiring(tarMode), isToggle, filter);
    // }

    // @Override
    // protected void saveAdditional(CompoundTag tag, Provider registries) {
    //     tag.putIntArray("bid_data", this.input.saveToIntArray());
    //     tag.putShort("bid_dcl", MathHelper.packageIntoShort(this.input.getDataCorrectionLimit(), PACKAGE_SCALER));
    //     tag.putShort("bid_maxo", (short)this.maxo);
    //     tag.putShort("bid_left_mode", leftMode);
    //     tag.putShort("bid_right_mode", rightMode);
    //     tag.putShort("bid_left_now", leftModeNow);
    //     tag.putShort("bid_right_now", rightModeNow);
    //     tag.putBoolean("bid_left_tog", leftToggle);
    //     tag.putBoolean("bid_right_tog", rightToggle);
    //     tag.putShort("bid_shift", (short)shifter);
    //     tag.putShort("bid_int_spd", MathHelper.packageIntoShort(this.input.getIntSpeed(), SPD_PACKAGE_SCALER));
    //     tag.putShort("bid_deriv_speed", MathHelper.packageIntoShort(this.derivSpeed, SPD_PACKAGE_SCALER));
    //     tag.putShort("bid_wa", MathHelper.packageIntoShort(this.wa, W_PACKAGE_SCALER)); 
    //     tag.putShort("bid_wd", MathHelper.packageIntoShort(this.wd, W_PACKAGE_SCALER)); 
    //     tag.putShort("bid_outraw", MathHelper.packageIntoShort(this.outraw, W_PACKAGE_SCALER)); 
    // }

    // @Override
    // protected void loadAdditional(CompoundTag tag, Provider registries) {
    //     this.input.loadFromIntArray(tag.getIntArray("bid_data"));
    //     this.input.setDataCorrectionLimit(MathHelper.unpackFromShort(tag.getShort("bid_dcl"), PACKAGE_SCALER));
    //     double spdt = MathHelper.unpackFromShort(tag.getShort("bid_int_spd"), SPD_PACKAGE_SCALER);
    //     this.input.setIntSpeed(spdt==0 ? 1.0 : spdt);
    //     double spdd = MathHelper.unpackFromShort(tag.getShort("bid_deriv_spd"), SPD_PACKAGE_SCALER);
    //     this.derivSpeed = spdd==0 ? 1.0 : spdd; 
    //     this.maxo = (double)tag.getShort("bid_maxo");
    //     updateCaps(); 
    //     this.leftMode = tag.getShort("bid_left_mode"); 
    //     this.rightMode = tag.getShort("bid_right_mode"); 
    //     this.leftModeNow = tag.getShort("bid_left_now"); 
    //     this.rightModeNow = tag.getShort("bid_right_now");
    //     this.leftToggle = tag.getBoolean("bid_left_tog"); 
    //     this.rightToggle = tag.getBoolean("bid_right_tog");
    //     this.shifter = tag.getShort("bid_shift");
    //     this.wa = MathHelper.unpackFromShort(tag.getShort("bid_wa"), W_PACKAGE_SCALER);
    //     this.wd = MathHelper.unpackFromShort(tag.getShort("bid_wd"), W_PACKAGE_SCALER);
    //     this.outraw = MathHelper.unpackFromShort(tag.getShort("bid_outraw"), W_PACKAGE_SCALER);
    //     enterMode(leftModeNow, leftFilter);
    //     enterMode(rightModeNow, rightFilter);
    // }

    // /** {vi, vd, wa, wd, dclim, maxo, lm, rm, lt, rt}  * */ 
    // @Override
    // public void setAll(short[] data) {
    //     this.input.setIntSpeed(MathHelper.unpackFromShort(data[0], SPD_PACKAGE_SCALER));
    //     this.derivSpeed = MathHelper.unpackFromShort(data[1], SPD_PACKAGE_SCALER);
    //     this.wa = MathHelper.unpackFromShort(data[2], W_PACKAGE_SCALER);
    //     this.wd = MathHelper.unpackFromShort(data[3], W_PACKAGE_SCALER);
    //     this.input.setDataCorrectionLimit(MathHelper.unpackFromShort(data[4],PACKAGE_SCALER));
    //     this.maxo = (double)data[5];
    //     this.leftMode = modeRewiring(data[6]); 
    //     this.rightMode = modeRewiring(data[7]); 
    //     this.leftToggle = MathHelper.unpackFromShort(data[8]); 
    //     this.rightToggle = MathHelper.unpackFromShort(data[9]); 
    //     if(leftMode == 0 && rightMode == 0) resetModes();
    //     updateCaps(); 
    //     sendBlockUpdated();
    // }

    // @Override
    // public short[] getAll() {
    //     return new short[] {
    //         MathHelper.packageIntoShort(this.input.getIntSpeed(), SPD_PACKAGE_SCALER),
    //         MathHelper.packageIntoShort(this.derivSpeed, SPD_PACKAGE_SCALER),
    //         MathHelper.packageIntoShort(this.wa, W_PACKAGE_SCALER),
    //         MathHelper.packageIntoShort(this.wd, W_PACKAGE_SCALER),
    //         MathHelper.packageIntoShort(this.input.getDataCorrectionLimit(), PACKAGE_SCALER),
    //         (short) this.maxo,
    //         modeRewiringBack(this.leftMode), 
    //         modeRewiringBack(this.rightMode), 
    //         MathHelper.packageIntoShort(this.leftToggle),
    //         MathHelper.packageIntoShort(this.rightToggle)
    //     };
    // }
}
