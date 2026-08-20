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

    /**
     * Specifies how many level of integrals and derivatives you want
     * @param derivLevels
     */
    public DerivAndInt(int intLevels, int derivLevels){
        this.intLevels = (short)intLevels; 
        this.derivLevels = (short)derivLevels;
        this.initAllData();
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
        this.updateDerivs(newData, dt);
        this.updateInts(newData, dt);
        this.updateData(newData);
    }

    /** int overload for convinence */
    public void loadData(int newData, double dt){
        if(dt <= 1e-4){ // Should never be used but prevents sigularity/negative time
            this.setDataOnly(newData);
            return;
        }
        this.loadData((double)newData, dt);
    }

    private void updateData(double newData){
        this.allData[this.intLevels] = newData;
    }

    private void updateInts(double newData, double dt){
        if(this.intLevels <= 0) return; 
        if(noIntWhenShrinking && 
            MathHelper.sameSign(newData, this.getData()) && 
            Math.abs(newData) < Math.abs(this.getData())) return; 

        double buffer1 = limTo(this.integral(this.allData[this.intLevels-1], newData*intSpeed, dt), intCap);
        double buffer2 = 0;
        for(int i=this.intLevels-1; i>0; i--){
            buffer2 = limTo(this.integral(this.allData[i-1], buffer1, dt), intCap);
            this.allData[i] = buffer1; 
            buffer1 = buffer2;
        }
        this.allData[0] = buffer1;
    }

    private void updateDerivs(double newData, double dt){
        if(this.derivLevels <= 0) return; 
        double buffer1 = limTo(this.deriv(this.allData[this.intLevels], newData, dt), derivCap);
        double buffer2 = 0;
        for(int i=this.intLevels+1; i<this.allData.length-1; i++){
            buffer2 = limTo(this.deriv(this.allData[i], buffer1, dt), derivCap);
            this.allData[i-1] = buffer1; 
            buffer1 = buffer2;
        }
        this.allData[this.allData.length-1] = buffer1;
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
        // debugerFc.log("deriv y1", y1); 
        // debugerFc.log("deriv y2", y2); 
        // debugerFc.log("deriv dx", dx); 
        return (y2-y1)/dx;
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
    protected double limTo(double num, double lim){
        if(num > lim) return lim; 
        if(num < -lim) return -lim; 
        return num;
    }

    public double getIntCap(){return this.intCap;}
    public void setIntCap(double newIntCap){this.intCap = newIntCap;}

    public double getDerivCap(){return this.derivCap;}
    public void setDerivCap(double newDerivCap){this.derivCap = newDerivCap;}

    public double getIntSpeed(){return this.intSpeed;}
    public void setIntSpeed(double newSpd){this.intSpeed = newSpd;}
}
