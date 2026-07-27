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

    /** Adds a+b but cycles in [min, max)*/
    public static int circularAdd(int a, int b, int min, int max){
        int raw = a+b; 
        int diff = max-min; 
        while(raw<min){raw += diff;}
        while(raw>=max){raw -= diff;}
        return raw;
    }

    public static int circularAdd(int a, int b, int max){
        return circularAdd(a, b, 0, max); 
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

    /** 
     * Compresses top and btm into one integer by shifting top digits forward. 
     * Minus sign is encoded by actually shifting one more bit and form 2's complement. 
     * Therefore, the maximum digits you can shift is 31. 
     * Note it is ASSUMED that digits can fully store anyone of abs(btm) and abs(top).
     * */
    public static int compressInt(int top, int btm, int digits){
        if(!digitsErrorLogged && (digits <= 0 || digits > 31)){
            RedstoneFlightControlSet.LOGGER.error(
                "compressInt ERROR: The assigned digits is NOT supported and will likely generate unwanted results! Inputs: {}, {}, {}",
                top,btm,digits);
            Exception e = new RuntimeException(); 
            e.printStackTrace();
            digitsErrorLogged = true; 
        }
        int b111 = (1<<digits) - 1; 
        boolean topNeg = top < 0; 
        boolean btmNeg = btm < 0;
        int pa = topNeg ? -top&b111 : top&b111; 
        int pb = btmNeg ? -btm&b111 : btm&b111; 
        pa <<= digits+1; 
        int rst = pa+pb; 
        rst += topNeg ? 1 << (2*digits+1) : 0;
        rst += btmNeg ? 1 << digits : 0;
        return rst; 
    }

    /** The reverse operation of compressInt. Shares the same assumptions. Returns {top, btm}*/
    public static int[] uncompressInt(int compressed, int digits){
        if(!digitsErrorLogged && (digits <= 0 || digits > 31)){
            RedstoneFlightControlSet.LOGGER.error(
                "uncompressInt ERROR: The assigned digits is NOT supported and will likely generate unwanted results! Inputs: {}, {}",
                compressed,digits);
            Exception e = new RuntimeException(); 
            e.printStackTrace();
            digitsErrorLogged = true; 
        }
        int b111 = (1<<digits) - 1; 
        int[] rst = new int[2]; 

        rst[0] = compressed&(b111<<(digits+1));
        rst[0] >>= digits+1; 
        if ((compressed & (1 << (2*digits+1))) > 0) rst[0] *= -1; 
        rst[1] = compressed&b111;
        if ((compressed & (1 << digits)) > 0) rst[1] *= -1;
        return rst; 
    }

}
