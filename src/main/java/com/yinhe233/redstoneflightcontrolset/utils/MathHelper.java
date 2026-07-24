package com.yinhe233.redstoneflightcontrolset.utils;

/**
 * Method holder for math. Might become a lib in the future. 
 * MathHelper
 */
public class MathHelper {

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

}
