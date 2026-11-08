package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.block.PIDerBlock;
import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;
import com.yinhe233.redstoneflightcontrolset.utils.SelfCorrectData;
// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class PIDerBlockEntity extends PWMerBlockEntity implements MenuedBlockEntity{
    protected SelfCorrectData input; 
    protected double[] weights = new double[] {0.5, 0.8, 0.8, 0.4, 0.8}; //w_i, decay_i, w_p, w_d, decay_d
    protected double[] leftFilter = new double[] {1.0, 1.0, 1.0}; //i, p, d filter
    protected double[] rightFilter = new double[] {1.0, 1.0, 1.0}; 
    protected int shifter = 0; 
    protected int lastShifter = 0; 
    protected double maxo = 15.0; 
    protected final double PACKAGE_SCALER = 10; 
    protected final double W_PACKAGE_SCALER = 100; 
    protected final double SPD_PACKAGE_SCALER = 100; 
    protected short leftMode = 0; //0 nothing, 1 no int, 2 no p, 3 no deriv, 4 int only, 5 p only, 6 deriv only, 7 disable
    protected short rightMode = 0; //Can stack automatically
    protected short leftModeNow = 0; //mode change tracker
    protected short rightModeNow = 0;
    protected short leftPrevSig = 0;
    protected short rightPrevSig = 0; 
    protected boolean leftToggle = true; //Is mode change toggle on rising edge or when has input
    protected boolean rightToggle = true;
    // private int savePeriod = 1200; //Every this much ticks enforces a data save
    // private int saveCounter = 0; 
    protected boolean ghostBE = false; 
    protected int bf = 0;

    public PIDerBlockEntity(BlockPos pos, BlockState state) {
        this(BlockEntityRegister.PIDER_BE.get(), pos, state);
    }

    public PIDerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
        super(type, pos, state);
        this.input = new SelfCorrectData(); 
        this.input.setCyclingRange(-19,19);
    }

    /** Secret constructor for declaring nested PIDerBEs */
    public PIDerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, boolean ghost){
        this(type, pos, state);
        ghostBE = ghost; 
    }

    private double processHelper(double[] arr, double wt, double dc){
        if(arr == null || arr.length <= 0) return 0;
        double w = wt*dc;
        double rst = arr[0]*wt;
        for(int i=1; i<arr.length; i++){
            rst += arr[i] * w; 
            w *= dc; 
        }
        return rst;
    }

    private void modeEEHelper(int mode, int set, double[] filter){
        switch (mode) {
            case 1: // no int. 
                filter[0] = set; 
                break;
            case 2: // no p. 
                filter[1] = set;
                break;
            case 3: // no d.
                filter[2] = set; 
                break;
            case 4: // i only.
                filter[1] = set; 
                filter[2] = set; 
                break;
            case 5: // p only.
                filter[0] = set; 
                filter[2] = set; 
                break;
            case 6: // d only.
                filter[0] = set; 
                filter[1] = set; 
                break;
            case 7: // disable
                filter[0] = set; 
                filter[1] = set; 
                filter[2] = set; 
                break;
            default: // enter/exit 0 but exit 0 makes no sense so simply reset filter
                filter[0] = 1; 
                filter[1] = 1; 
                filter[2] = 1; 
            }
    }

    protected void enterMode(int mode, double[] filter){
        modeEEHelper(mode, 0, filter);
    }

    protected void exitMode(int mode, double[] filter){
        modeEEHelper(mode, 1, filter);
    }

    protected void updateMode(int prevMode, int intoMode, double[] filter){
        if(prevMode == intoMode) return; 
        if(prevMode == 8) shifter=0;
        exitMode(prevMode, filter);
        enterMode(intoMode, filter);
    }

    protected short singleSigChange(int newSig, int prevSig, short liveMode, short tarMode, boolean isToggle, double[] filter){
        if(isToggle){
            if(newSig > 0 && prevSig <= 0){
                if(liveMode == tarMode){
                    updateMode(liveMode, 0, filter);
                    return 0;
                }else{
                    updateMode(liveMode, tarMode, filter); 
                    return tarMode; 
                }
            }
        }else{
            if(newSig > 0){
                if(liveMode != tarMode){
                    updateMode(liveMode, tarMode, filter);
                    return tarMode; 
                }
            }else{
                if(liveMode == tarMode){
                    updateMode(liveMode, 0, filter);
                    return 0;
                }
            }
        }
        return liveMode;
    }

    protected int[] getShift(int newSig, int prevSig, int liveMode, int tarMode, int nowShift, boolean isToggle){
        if(isToggle){ //@toggle, read-clear
            if(newSig > 0 && prevSig <= 0){
                if(liveMode == tarMode){
                    return new int[] {0, 0};
                }else{
                    return new int[] {bf, 8}; 
                }
            }
        }else{ //@pressed, read at release (falling edge)
            if(newSig <= 0){
                return new int[] {bf, 8};
            }
        }
        return new int[] {nowShift, liveMode}; 
    }

    protected boolean toggled(int a, int b){
        return (a <= 0 && b > 0) || (a > 0 && b <= 0); 
    }

    protected void updateBlk(boolean toAct){
        if(!ghostBE)
            level.setBlock(worldPosition, 
                level.getBlockState(worldPosition).setValue(PIDerBlock.ACTIVATED, toAct), 
                3);
    }

    protected void onSideSigChanged(int left, int right){
        // debugerFc.prtArr("OnSides",new int[] {left, right});
        boolean updated = false; 
        boolean toAct = false; 
        lastShifter = shifter; 
        if(toggled(left, leftPrevSig) || (leftModeNow != 0 && leftMode != leftModeNow)){
            if(leftMode == 8){
                int[] bff = getShift(left, leftPrevSig, leftModeNow, leftMode, shifter, leftToggle);
                shifter = bff[0]; 
                leftModeNow = (short)bff[1];
                modeEEHelper(8, 1, leftFilter);
            }else{
                leftModeNow = singleSigChange(left, leftPrevSig, leftModeNow, leftMode, leftToggle, leftFilter);
            }
            leftPrevSig = (short)left; 
            updated = true; 
            toAct = leftModeNow != 0;
        }
        if(toggled(right, rightPrevSig) || (rightModeNow != 0 && rightMode != rightModeNow)){
            // debugerFc.ppl("righting",rightMode);
            if(rightMode == 8){
                int[] bff = getShift(right, rightPrevSig, rightModeNow, rightMode, shifter, rightToggle);
                shifter = bff[0]; 
                // debugerFc.ppl("Right 8",shifter);
                rightModeNow = (short)bff[1];
                modeEEHelper(8, 1, leftFilter);
            }else{
                rightModeNow = singleSigChange(right, rightPrevSig, rightModeNow, rightMode, rightToggle, rightFilter);
            }
            rightPrevSig = (short)right; 
            updated = true; 
            toAct = rightModeNow != 0;
        }
        if(updated){
            updateCaps(); 
            updateBlk(toAct);
        }
    }

    protected void processInput(int back, int left, int right){
        // Process input signal based on mode setting
        onSideSigChanged(left, right);
        bf = back; 
        if(shifter != lastShifter){
            this.input.setDataOnly(this.input.getData() + (shifter - lastShifter));
        }

        this.input.loadData(bf - shifter, 0.05);
    }

    @Override
    public int processSignal(int back, int left, int right){
        processInput(back, left, right);
        // Get numbers and crunch
        double[] derivs = this.input.getDerivs(); 
        double[] ints = this.input.getInts();
        double tar = this.input.getData()*this.weights[2]*leftFilter[1]*rightFilter[1]; 
        tar += processHelper(ints, this.weights[0], this.weights[1])*leftFilter[0]*rightFilter[0]; 
        tar += processHelper(derivs, this.weights[3], this.weights[4])*leftFilter[2]*rightFilter[2];
        tar = Math.clamp(tar, -maxo, maxo);
        return this.output.setAndGetOut(tar);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putIntArray("pid_data", this.input.saveToIntArray());
        tag.putIntArray("pid_weights", MathHelper.packgeIntoInts(weights, W_PACKAGE_SCALER));
        tag.putShort("pid_lvi", this.input.getIntLevel()); 
        tag.putShort("pid_lvd", this.input.getDerivLevel());
        tag.putShort("pid_dcl", MathHelper.packageIntoShort(this.input.getDataCorrectionLimit(), PACKAGE_SCALER));
        tag.putShort("pid_maxo", (short)this.maxo);
        tag.putShort("pid_left_mode", leftMode);
        tag.putShort("pid_right_mode", rightMode);
        tag.putShort("pid_left_now", leftModeNow);
        tag.putShort("pid_right_now", rightModeNow);
        tag.putBoolean("pid_left_tog", leftToggle);
        tag.putBoolean("pid_right_tog", rightToggle);
        tag.putShort("pid_shift", (short)shifter);
        tag.putShort("pid_int_spd", MathHelper.packageIntoShort(this.input.getIntSpeed(), SPD_PACKAGE_SCALER));
        tag.putBoolean("pid_smarti", this.input.getSmartInt());
        tag.putShort("pid_maxi", MathHelper.packageIntoShort(this.input.getCyclingMax(),1));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, Provider registries) {
        super.loadAdditional(tag, registries);
        this.input.updateLevels(tag.getShort("pid_lvi"), tag.getShort("pid_lvd")); 
        this.input.loadFromIntArray(tag.getIntArray("pid_data"));
        this.input.setDataCorrectionLimit(MathHelper.unpackFromShort(tag.getShort("pid_dcl"), PACKAGE_SCALER));
        double spdt = MathHelper.unpackFromShort(tag.getShort("pid_int_spd"), SPD_PACKAGE_SCALER);
        this.input.setIntSpeed(spdt==0 ? 1.0 : spdt);
        this.weights = MathHelper.unpackFromInts(tag.getIntArray("pid_weights"), W_PACKAGE_SCALER);
        this.maxo = (double)tag.getShort("pid_maxo");
        updateCaps(); 
        this.leftMode = tag.getShort("pid_left_mode"); 
        this.rightMode = tag.getShort("pid_right_mode"); 
        this.leftModeNow = tag.getShort("pid_left_now"); 
        this.rightModeNow = tag.getShort("pid_right_now");
        this.leftToggle = tag.getBoolean("pid_left_tog"); 
        this.rightToggle = tag.getBoolean("pid_right_tog");
        this.shifter = tag.getShort("pid_shift");
        enterMode(leftModeNow, leftFilter);
        enterMode(rightModeNow, rightFilter);
        this.input.setSmartInt(tag.getBoolean("pid_smarti"));
        double maxi = tag.getShort("pid_maxi");
        maxi = maxi==0 ? 19.0 : maxi;
        this.input.setCyclingRange(-maxi, maxi);
    }

    protected void updateCaps(){
        if(this.weights[0] == 0 || this.leftFilter[0]*this.rightFilter[0] == 0){
            this.input.setIntCap(0.001);
        }else{
            this.input.setIntCap(Math.min(Math.abs(15.0/this.weights[0]),20));
        }
    }

    /** {wi, wp, wd, vi, 
     * ni, nd, di, dd, 
     * dclim, smi, maxi, maxo, 
     * lm, rm, lt, rt}
     * -> 
     * {wi, di, wp, wd, dd}, vi, set(ni,nd), set(clim), maxo, lm, rm, lt, rt, smi, maxi
     * */ 
    @Override
    public void setAll(short[] data) {
        this.weights[0] = MathHelper.unpackFromShort(data[0], W_PACKAGE_SCALER);
        this.weights[1] = MathHelper.unpackFromShort(data[6], PACKAGE_SCALER);
        this.weights[2] = MathHelper.unpackFromShort(data[1], W_PACKAGE_SCALER); 
        this.weights[3] = MathHelper.unpackFromShort(data[2], W_PACKAGE_SCALER);
        this.weights[4] = MathHelper.unpackFromShort(data[7], PACKAGE_SCALER);
        this.input.setIntSpeed(MathHelper.unpackFromShort(data[3], SPD_PACKAGE_SCALER));
        this.input.updateLevels(data[4], data[5]);
        this.input.setDataCorrectionLimit(MathHelper.unpackFromShort(data[8], PACKAGE_SCALER));
        this.maxo = (double)data[11];
        this.leftMode = data[12]; 
        this.rightMode = data[13]; 
        this.leftToggle = MathHelper.unpackFromShort(data[14]); 
        this.rightToggle = MathHelper.unpackFromShort(data[15]); 
        if(leftMode == 0 && rightMode == 0) resetModes();
        this.input.setSmartInt(MathHelper.unpackFromShort(data[9]));
        this.input.setCyclingRange(-data[10], data[10]);
        updateCaps(); 
        sendBlockUpdated();
    }

    @Override
    public short[] getAll() {
        return new short[] {
            MathHelper.packageIntoShort(this.weights[0], W_PACKAGE_SCALER), 
            MathHelper.packageIntoShort(this.weights[2], W_PACKAGE_SCALER), 
            MathHelper.packageIntoShort(this.weights[3], W_PACKAGE_SCALER),
            MathHelper.packageIntoShort(this.input.getIntSpeed(), SPD_PACKAGE_SCALER),
            (short) this.input.getIntLevel(),
            (short) this.input.getDerivLevel(),
            MathHelper.packageIntoShort(this.weights[1], PACKAGE_SCALER),
            MathHelper.packageIntoShort(this.weights[4], PACKAGE_SCALER),
            MathHelper.packageIntoShort(this.input.getDataCorrectionLimit(), PACKAGE_SCALER),
            MathHelper.packageIntoShort(this.input.getSmartInt()),
            MathHelper.packageIntoShort(this.input.getCyclingMax(),1),
            (short) this.maxo,
            this.leftMode, 
            this.rightMode, 
            MathHelper.packageIntoShort(this.leftToggle),
            MathHelper.packageIntoShort(this.rightToggle)
        };
    }

    protected void resetModes(){
        shifter = 0; 
        lastShifter = 0; 
        leftMode = 0; 
        rightMode = 0; 
        leftModeNow = 0; 
        rightModeNow = 0;
        leftPrevSig = 0;
        rightPrevSig = 0; 
        bf = 0;
        updateBlk(false);
    }
}
