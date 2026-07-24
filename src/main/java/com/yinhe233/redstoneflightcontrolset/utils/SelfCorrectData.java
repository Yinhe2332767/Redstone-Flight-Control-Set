package com.yinhe233.redstoneflightcontrolset.utils;

/**
 * To compensate for the low precision of RS system, attempts to "fill-up" the decimal part by assuming the motion is continous and thus add weighted derivatives
 * 
 * SeflCorrectData
 */
public class SelfCorrectData extends DerivAndInt{
    private double dataCorrectionLimit;
    private final int SAVE_DIGITS = 5; 

    public SelfCorrectData(int intLevels, int derivLevels, double dataCorrectionLimit){
        super(intLevels, derivLevels);
        this.dataCorrectionLimit = dataCorrectionLimit;
    }

    public SelfCorrectData(int intLevels, int derivLevels){
        this(intLevels,derivLevels,0.5);
    }

    public SelfCorrectData(int derivLevels){
        this(1,derivLevels,0.5);
    }

    public SelfCorrectData(){
        this(1,1,0.5);
    }

    @Override
    public void loadData(double newData, double dt){
        super.loadData(this.correctData(newData, dt), dt);
    }

    @Override
    public void loadData(int newData, double dt){
        this.loadData((double)newData, dt);
    }

    private double correctData(double newData, double dt){ // Attempt to correct input data using derivatives. Also "corrects" derivatives along the way
        return this.scaleToDCL(this.predDelta(dt)) + newData;
    }

    private double scaleToDCL(double raw){ // raw -> (-DCL, DCL)
        return this.scalerFc(raw, this.getDCL());
    }

    private double scalerFc(double x, double lim){ // x -> (-lim,lim), while dout/dx -> 0.5 around x=0. Current fc: (1-e^(-x/(2*lim)))*lim
        if(lim <= 1e-4) return 0;
        if(x>=0){                                  // Having deriv -> 1 @0 could lead to oscillation
            return (1-Math.exp(-x/(2*lim)))*lim;
        }
        return (Math.exp(x/(2*lim))-1)*lim;
    }

    private double predDelta(double dt){
        if(this.derivLevels == 0) return 0;
        if(this.dataCorrectionLimit <= 1e-4) return 0;
        double dd = this.allData[this.allData.length-1]*dt; 
        for(int i=this.allData.length-2; i>this.intLevels; i--){
            dd += this.allData[i]; 
            dd *= dt;
            this.allData[i] = limTo(this.allData[i] + scaleToDCL(dd), derivCap); 
        }
        return dd;
    }

    public void changeDataCorrectionLimit(double newLim){
        this.dataCorrectionLimit = newLim;
    }
    public double getDataCorrectionLimit(){return this.dataCorrectionLimit;}

    private double getDCL(){
        return this.dataCorrectionLimit;
    }

    public int[] saveToIntArray(){
        int[] rtn = new int[allData.length]; 
        for(int i=0; i<allData.length; i++){
            rtn[i] = (int) Math.floor(allData[i] * Math.pow(10, SAVE_DIGITS));
        }
        return rtn;
    }

    public void loadFromIntArray(int[] data){
        allData = new double[data.length]; 
        for(int i=0; i<allData.length; i++){
            double dd = (double) data[i];
            allData[i] = dd/Math.pow(10, SAVE_DIGITS);
        }
    }
}
