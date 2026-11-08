// package com.yinhe233.redstoneflightcontrolset.utils;

// import java.text.DecimalFormat;

// import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;

// public class debugerFc {
//     public static void ppl(String nm, Object info){
//         sop(nm);
//         sop(":\n\t");
//         sopl(info);
//     }

//     public static void sop(Object stuff){
//         System.out.print(stuff); 
//     }

//     public static void sopl(Object stuff){
//         System.out.println(stuff);
//     }

//     public static void log(Object stuff){
//         RedstoneFlightControlSet.LOGGER.info(stuff.toString());
//     }

//     public static void log(String nm, Object stuff){
//         debugerFc.log(nm.concat(": ").concat(stuff.toString()));
//     }

//     public static void logSpl(String nm, Object stuff){
//         debugerFc.log(nm.concat(":\n\t").concat(stuff.toString()));
//     }

//     public static void logArr(String nm, Object[] arr, boolean oneLineEach){
//         StringBuilder sb = new StringBuilder(); 
//         sb.append(nm);
//         if(oneLineEach){
//             sb.append(":\n\t[");
//         }else{
//             sb.append(": [");
//         }
//         for(int i=0; i<arr.length-1; i++){
//             sb.append(arr[i]); 
//             sb.append(", "); 
//             if(oneLineEach){sb.append("\n\t");}
//         }
//         sb.append(arr[arr.length-1]);
//         sb.append("]");
//         log(sb.toString());
//     }

//     public static void logArr(String nm, boolean[] arr){
//         Boolean[] arrr = new Boolean[arr.length]; 
//         for (int i=0; i<arr.length; i++){
//             arrr[i] = arr[i]; 
//         }
//         logArr(nm, arrr, false);
//     }

//     public static void logArr(String nm, int[] arr){
//         Integer[] arrr = new Integer[arr.length]; 
//         for (int i=0; i<arr.length; i++){
//             arrr[i] = arr[i]; 
//         }
//         logArr(nm, arrr, false);
//     }

//     public static void logArr(String nm, short[] arr){
//         Integer[] arrr = new Integer[arr.length]; 
//         for (int i=0; i<arr.length; i++){
//             arrr[i] = (int)arr[i]; 
//         }
//         logArr(nm, arrr, false);
//     }

//     public static void logArr(String nm, double[] arr){
//         String[] arrr = new String[arr.length]; 
//         DecimalFormat df = new DecimalFormat("#.00");
//         for (int i=0; i<arr.length; i++){
//             arrr[i] = df.format(arr[i]); 
//         }
//         logArr(nm, arrr, false);
//     }

//     public static void prtArr(String nm, Object[] arr, boolean oneLineEach){
//         sop(nm);
//         sop(":\n\t[");
//         for(int i=0; i<arr.length-1; i++){
//             sop(arr[i]); 
//             sop(", "); 
//             if(oneLineEach){sopl("");}
//         }
//         sop(arr[arr.length-1]);
//         sopl("]");
//     }

//     public static void prtArr(String nm, Object[] arr){
//         prtArr(nm, arr, false);
//     }

//     public static void prtArr(String nm, int[] arr){
//         Integer[] arrr = new Integer[arr.length]; 
//         for (int i=0; i<arr.length; i++){
//             arrr[i] = arr[i]; 
//         }
//         prtArr(nm, arrr, false);
//     }

//     public static void prtArr(String nm, double[] arr){
//         Double[] arrr = new Double[arr.length]; 
//         for (int i=0; i<arr.length; i++){
//             arrr[i] = arr[i]; 
//         }
//         prtArr(nm, arrr, false);
//     }

//     public static void prtArr(Object[] arr){
//         prtArr("", arr, false);
//     }
// }
