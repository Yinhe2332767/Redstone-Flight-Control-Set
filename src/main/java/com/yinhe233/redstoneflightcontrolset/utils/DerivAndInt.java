package com.yinhe233.redstoneflightcontrolset.utils;

/**
 * A data tracker that automatically computes derivative and integral of data
 * DerivAndInt
 */
public class DerivAndInt {
    double[] allData;
    short intLevels; 
    short derivLevels; 
    double intCap = 30; // Hard prevention of signal explosion. Scales calculated IDs to corresponding caps
    double derivCap = 40; // In the ideal case, weights should be designed so this is effectively non-existent
    boolean noIntWhenShrinking = false; //feature reserved for tests
    double intSpeed = 1; 
    double lastInput = 0; 
    double lastInputed = 0;
    double ddecay = 0.9;

    public DerivAndInt(int intLevels, int derivLevels, boolean smartInt){
        this.intLevels = (short)intLevels; 
        this.derivLevels = (short)derivLevels;
        this.initAllData();
        this.noIntWhenShrinking = smartInt;
    }

    /**
     * Specifies how many level of integrals and derivatives you want
     * @param derivLevels
     */
    public DerivAndInt(int intLevels, int derivLevels){
        this(intLevels, derivLevels, false);
    }

    /**
     * Specifies only derivative levels (integral default to 1)
     */
    public DerivAndInt(int derivLevels){
        this(1,derivLevels);
    }

    /**
     * The default number for both (1 int & 1 deriv)
     */
    public DerivAndInt(){
        this(1);
    }

    private void initAllData(){
        this.allData = new double[this.intLevels+1+this.derivLevels]; 
    }

    /**
     * Loads a data into self
     * @param newData new data
     * @param dt time since last load (IN GAME. usually 1 tick)
     */
    public void loadData(double newData, double dt){
        this.loadData(newData, newData, dt);
    }
    
    /** For self-correction but leave derivs untouched. Raw data should be used for newDataForDeriv */
    public void loadData(double newData, double newDataForDeriv, double dt){
        if(dt <= 1e-4){ // Should never be used but prevents sigularity/negative time
            this.setDataOnly(newData);
            return;
        }
        this.updateDerivs(newDataForDeriv, dt);
        this.updateInts(newData, dt);
        this.updateData(newData);
    }

    private void updateData(double newData){
        this.allData[this.intLevels] = newData;
    }

    private void updateInts(double newData, double dt){
        if(this.intLevels <= 0) return; 
        if(noIntWhenShrinking && 
            MathHelper.sameSign(newData, this.getData()) && 
            Math.abs(newData) < Math.abs(this.getData())) return; 

        double buffer1 = MathHelper.limTo(this.integral(this.allData[this.intLevels-1], newData*intSpeed, dt), intCap);
        double buffer2 = 0;
        for(int i=this.intLevels-1; i>0; i--){
            buffer2 = MathHelper.limTo(this.integral(this.allData[i-1], buffer1, dt), intCap);
            this.allData[i] = buffer1; 
            buffer1 = buffer2;
        }
        this.allData[0] = buffer1;
    }

    private void updateDerivs(double newData, double dt){
        // debugerFc.ppl("newData",newData);
        if(this.derivLevels <= 0) return; 
        double diff = newData - this.lastInput;
        this.lastInputed += dt; 
        if(Math.abs(diff) < 1e-3){
            decayDerivs();
            // debugerFc.prtArr("allData",this.allData);
            return;
        }

        double buffer1 = MathHelper.limTo(this.deriv(this.allData[this.intLevels], newData, this.lastInputed), derivCap);
        double buffer2 = 0;
        for(int i=this.intLevels+1; i<this.allData.length-1; i++){
            buffer2 = MathHelper.limTo(this.deriv(this.allData[i], buffer1, this.lastInputed), derivCap);
            this.allData[i-1] = buffer1; 
            buffer1 = buffer2;
        }
        this.allData[this.allData.length-1] = buffer1;
        this.lastInput = newData; 
        this.lastInputed = 0;
    }

    private void decayDerivs(){
        for(int i=this.intLevels+1; i<this.allData.length; i++){
            this.allData[i] *= this.ddecay;
        }
    }

    public void updateLevels(int newIntLevel, int newDerivLevel){
        short ni = (short) newIntLevel; 
        short nd = (short) newDerivLevel; 
        if(ni == this.intLevels && nd == this.derivLevels) return; 
        double[] newData = new double[ni+1+nd]; 
        double[] ints = this.getInts();
        double[] derivs = this.getDerivs(); 
        for(int i=0; i<ni && i<this.intLevels; i++){
            newData[ni-1-i] = ints[this.intLevels-1-i];
        }
        newData[ni] = this.getData(); 
        for(int i=0; i<nd && i<this.derivLevels; i++){
            newData[ni+1+i] = derivs[i]; 
        }
        this.intLevels = ni; 
        this.derivLevels = nd; 
        this.allData = newData;
    }

    public short getIntLevel(){return intLevels;}
    public short getDerivLevel(){return derivLevels;}

    public double getData(){
        return this.allData[this.intLevels];
    }
    /**
     * Derivatives lower level to higher level 
     * @return [deriv_1, deriv_2, ..., deriv_n]
     */
    public double[] getDerivs(){
        // debugerFc.log("deriv lvls", this.derivLevels); 
        // debugerFc.logArr("allData", this.allData);
        if(this.derivLevels <= 0) return new double[0];
        double[] derivs = new double[this.derivLevels];
        System.arraycopy(this.allData, this.intLevels+1, derivs, 0, this.derivLevels);
        // debugerFc.prtArr("derivs",derivs);
        return derivs;
    }
    /**
     * Integrals lower level to higher level 
     * @return [int_1, int_2, ..., int_n]
     */
    public double[] getInts(){
        if(this.intLevels <= 0) return new double[0];
        double[] ints = new double[this.intLevels];
        for(int i=0; i<ints.length; i++){
            ints[i] = this.allData[this.intLevels-1-i];
        }
        return ints;
    }

    /***
     * Return this.allData in its raw form. 
     * @return [int_n, int_n-1, ..., int_1, p, deriv_1, ..., deriv_n]
     */
    public double[] getAllData(){
        return this.allData;
    }

    /**
     * Derivative tool func
     * @param y1 value @ x1
     * @param y2 value @ x2
     * @param dx dx
     * @return
     */
    public double deriv(double y1, double y2, double dx){
        if (dx>0) return (y2-y1)/Math.max(dx,1e-6);
        else if (dx<0) return (y2-y1)/Math.min(dx,-1e-6);
        else return (y2-y1)/1e-6;
    }

    /**
     * Integral tool func
     * @param int1 integral @ x1
     * @param y2 value @ x2
     * @param dx dx
     * @return
     */
    public double integral(double int1, double y2, double dx){
        return int1+y2*dx;
    }

    // Practical limits
    public void setDataOnly(double newData){
        this.allData[intLevels] = newData;
    }
    

    public double getIntCap(){return this.intCap;}
    public void setIntCap(double newIntCap){this.intCap = newIntCap;}

    public double getDerivCap(){return this.derivCap;}
    public void setDerivCap(double newDerivCap){this.derivCap = newDerivCap;}

    public double getIntSpeed(){return this.intSpeed;}
    public void setIntSpeed(double newSpd){this.intSpeed = newSpd;}

    public boolean getSmartInt(){return this.noIntWhenShrinking;}
    public void setSmartInt(boolean isSmart){this.noIntWhenShrinking = isSmart;}

    public double getDdecay(){return this.ddecay;}
    public void setDdecay(double newDdcay){this.ddecay = newDdcay;}
}
