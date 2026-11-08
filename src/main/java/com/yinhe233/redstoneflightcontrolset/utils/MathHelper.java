package com.yinhe233.redstoneflightcontrolset.utils;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;

/**
 * Method holder for math. Might become a lib in the future. 
 * MathHelper
 */
public class MathHelper {

    protected static boolean digitsErrorLogged = false; 

    public enum TriState{
        T,F,O
    }

    /** Returns if at least one element in objs is null */
    public static boolean hasNull(Object[] objs){
        for (int i=0; i<objs.length; i++){
            if(objs[i] == null) return true; 
        }
        return false; 
    }

    public static double d2r(short deg){
        return ((double)deg) * Math.PI/180.0;
    }

    public static boolean sameSign(double a, double b){
        return (a>0&&b>0) || (a==0&&b==0) || (a<0&&b<0);
    }

    public static Object[] swap(Object[] arr, int ia, int ib){
        Object a = arr[ia]; 
        arr[ia] = arr[ib]; 
        arr[ib] = a; 
        return arr;
    }

    public static double limTo(double num, double lim){
        if(num > lim) return lim; 
        if(num < -lim) return -lim; 
        return num;
    }

    /** Lims num to at least +-lim. e.g. atLeast(-1e-7,1e-6) -> -1e-6. If num==0, returns lim.*/
    public static double atLeast(double num, double lim){
        double lima = Math.abs(lim);
        if (num>0) return Math.max(num, lima); 
        else if (num<0) return Math.min(num, -lima); 
        else return lim;
    }

    /** Adds a+b but cycles in [min, max)*/
    public static double circularAdd(double a, double b, double min, double max){
        double raw = a+b; 
        double diff = max-min; 
        while(raw<min){raw += diff;}
        while(raw>=max){raw -= diff;}
        return raw;
    }

    public static double circularAdd(double a, double b, double max){
        return circularAdd(a, b, 0, max); 
    }

    public static double in2pi(double a){
        return circularAdd(a, 0, 2*Math.PI); 
    }

    public static double circularMinus(double a, double b, double min, double max, double tol){
        double aInR = circularAdd(a, 0, min, max); 
        double bInR = circularAdd(b, 0, min, max); 
        if(aInR > bInR - tol && aInR < bInR + tol) return 0; 
        return aInR > bInR ? aInR - bInR : aInR-min + max-bInR; 
    }

    public static double circularMinus(double a, double b, double max){
        return circularMinus(a, b, 0, max, 1e-6);
    }

    /** Clear out 0xs and end spaces from ori */
    public static String rmvUnnes(String ori){
        String bf = ori.trim();
        char second = bf.charAt(1); 
        if(second == 'x' || second == 'X'){
            return bf.substring(2); 
        }
        return bf;
    }

    public static int[] packgeIntoInts(double[] arr, double scaler){ 
        int[] out = new int[arr.length]; 
        for(int i=0; i<arr.length; i++){
            out[i] = (int) Math.floor(arr[i]*scaler); 
        }
        return out; 
    }
    public static double[] unpackFromInts(int[] arr, double scaler){
        double[] out = new double[arr.length]; 
        for(int i=0; i<arr.length; i++){
            out[i] = ((double)arr[i])/scaler; 
        }
        return out; 
    }

    public static short packageIntoShort(double data, double scaler){
        return (short)Math.floor(data*scaler); 
    }
    public static double unpackFromShort(short data, double scaler){ 
        return ((double)data)/scaler; 
    }

    public static short packageIntoShort(boolean data){
        if(data) return (short)1; 
        return (short)0;
    }
    public static boolean unpackFromShort(short data){ 
        return data>0; 
    }

    private static int compressProcessIdv(int raw, int digits, int i, int extc){
        boolean neg = raw < 0; 
        int prs = neg ? ((-raw)&extc) + (1<<digits) : raw&extc; 
        prs <<= (digits+1)*i; 
        return prs;
    }

    /** 
     * Compresses int array into one integer by shifting digits+1 forward. Each int uses digits+1 bits.
     * Minus sign is encoded by forming 2's complement at n*(digits+1) bit. 
     * Encodes lower-bits to higher-bits. (so [int0,int1,...,intn] -> [intn<<(n-1)*digits + int(n-1)<<(n-1*digits) + ... + int1<<digits + int0])
     * Note it is ASSUMED that digits can fully store anyone of abs(btm) and abs(top). This is NOT checked and overflow bits will simply be discarded.
     * */
    public static int compressInt(int[] raw, int digits){
        if(!digitsErrorLogged && (digits <= 0 || digits > 32/raw.length)){
            RedstoneFlightControlSet.LOGGER.error(
                "compressInt ERROR: The assigned digits is NOT supported and will likely generate unwanted results! Inputs: Array of {} numbers, {}",
                raw.length,digits);
            Exception e = new RuntimeException(); 
            e.printStackTrace();
            digitsErrorLogged = true; 
        }
        int b111 = (1<<digits) - 1; 
        int rst = 0; 
        for(int i=0; i<raw.length; i++){
            rst += compressProcessIdv(raw[i], digits, i, b111);
        }
        return rst; 
    }

    /** Use compressInt(int[] raw, int digits) instead to avoid confusion. */
    @Deprecated 
    public static int compressInt(int top, int btm, int digits){ return compressInt(new int[] {btm, top}, digits);} 

    /** The reverse operation of compressInt. Shares the same assumptions. [intn<<(n-1)*digits + int(n-1)<<(n-1*digits) + ... + int1<<digits + int0] -> [int0,int1,...,intn]*/
    public static int[] uncompressInt(int compressed, int digits, int expectedInts){
        if(!digitsErrorLogged && (digits <= 0 || digits > 32/expectedInts)){
            RedstoneFlightControlSet.LOGGER.error(
                "uncompressInt ERROR: The assigned digits is NOT supported and will likely generate unwanted results! Inputs: {}, {}",
                compressed,digits);
            Exception e = new RuntimeException(); 
            e.printStackTrace();
            digitsErrorLogged = true; 
        }
        int b111 = (1<<digits) - 1; 
        int bn = 1<<digits; 
        int[] rst = new int[expectedInts]; 
        int bf = compressed;

        for(int i=0; i<expectedInts; i++){
            rst[i] = (bf&bn)>0 ? -(bf&b111) : bf&b111; 
            bf >>= digits+1;
        }
        return rst; 
    }

    /** 2 args shortcut */
    public static int[] uncompressInt(int compressed, int digits){return uncompressInt(compressed, digits, 2);} 
}
