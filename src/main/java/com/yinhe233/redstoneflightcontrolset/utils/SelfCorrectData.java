package com.yinhe233.redstoneflightcontrolset.utils;

/**
 * To compensate for the low precision of RS system, attempts to "fill-up" the decimal part by assuming the motion is continous and thus add weighted derivatives
 * 
 * SeflCorrectData
 */
public class SelfCorrectData extends DerivAndInt{
    private double dataCorrectionLimit;
    private final int SAVE_DIGITS = 5; 
    private double cyclingMin = -Double.MAX_VALUE;
    private double cyclingMax = Double.MAX_VALUE; 
    private double cyclingPeriod = Double.MAX_VALUE; 

    // The input is considered "cycled" when: 
    // (The predicted data is 
    //      < cyclingMin + cyclePredTol*cyclingPeriod
    // && The new input is 
    //      > cyclingMax - cycleDataTol*cyclingPeiord
    // ) || (
    // The predicted data is 
    //      > cyclingMax - cyclePredTol*cyclingPeriod
    // && The new input is 
    //      < cyclingMin + cycleDataTol*cyclingPeiord
    //)
    private double cyclePredTol = 0.1; 
    private double cycleDataTol = 0.3; 
    // Just to speed things up
    private double cyclePTm = cyclingMin+cyclingPeriod*cyclePredTol;
    private double cyclePTM = cyclingMax-cyclingPeriod*cyclePredTol;

    public SelfCorrectData(int intLevels, int derivLevels, double dataCorrectionLimit, boolean smartInt){
        super(intLevels, derivLevels, smartInt);
        this.dataCorrectionLimit = dataCorrectionLimit;
    }

    public SelfCorrectData(int intLevels, int derivLevels, double dataCorrectionLimit){
        this(intLevels, derivLevels, dataCorrectionLimit, false);
    }

    public SelfCorrectData(int intLevels, int derivLevels){
        this(intLevels,derivLevels,0.3);
    }

    public SelfCorrectData(int derivLevels){
        this(1,derivLevels);
    }

    public SelfCorrectData(){
        this(1);
    }

    @Override
    public void loadData(double newData, double dt){
        super.loadData(this.correctData(Math.clamp(newData, cyclingMin, cyclingMax), dt), newData, dt);
    }

    private double correctData(double newData, double dt){ // Attempt to correct input data using derivatives. Also "corrects" derivatives along the way
        double cor = this.scaleToDCL(this.predDelta(dt));
        prepCycling(cor, newData);
        return cor + newData;
    }

    private void prepCycling(double cor, double newData){ // Getting internal storage ready for a warp. 
        double crs = this.getData() + cor;
        double diffJ = (newData-cyclingMin)/cyclingPeriod;
        if(crs < cyclePTm && diffJ > 1-cycleDataTol) {
            super.setDataOnly(this.getData() + cyclingPeriod);
        }else if(crs > cyclePTM && diffJ < cycleDataTol) {
            super.setDataOnly(this.getData() - cyclingPeriod);
        }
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
            this.allData[i] = MathHelper.limTo(this.allData[i] + scaleToDCL(dd), derivCap); 
        }
        return dd;
    }

    public void setDataCorrectionLimit(double newLim){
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

    /** Set cycling limits to enable cycling data. Range [min, max+0.01) */
    public void setCyclingRange(double min, double max){
        if(min > max) setCyclingRange(max, min);
        this.cyclingMin = min; this.cyclingMax = max+0.01; 
        this.cyclingPeriod = cyclingMax-cyclingMin;
        this.cyclePTm = cyclingMin+cyclingPeriod*cyclePredTol;
        this.cyclePTM = cyclingMax-cyclingPeriod*cyclePredTol;
    }
    public double getCyclingMin(){return this.cyclingMin;}
    public double getCyclingMax(){return this.cyclingMax;} 
    public double getCyclingPredTol(){return this.cyclePredTol;}
    public void setCyclingPredTol(double newTol){this.cyclePredTol = newTol;}
    public double getCyclingDataTol(){return this.cycleDataTol;}
    public void setCyclingDataTol(double newTol){this.cycleDataTol = newTol;}
}
