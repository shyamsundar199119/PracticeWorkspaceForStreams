package org.example;

import java.util.Arrays;

public class RotateAnArray {
    public static void main(String[] args) {
        int[] xCorr = new int[]{1,2,3,4,5,6,7,12,13,14};
        int k=5;
        rotateArrKtime(xCorr,k);
    }

    public static void  rotateArrKtime(int[] xCorr,int k){
        xCorr=reverse(xCorr,0,xCorr.length-1);
        xCorr=reverse(xCorr,0,k-1);
        xCorr=reverse(xCorr,k,xCorr.length-1);

        Arrays.stream(xCorr).forEach(System.out::println);
    }

    public static int[] reverse(int[] xCorr,int firstIndex,int lastIndex){
        for(int i=0;i<=((lastIndex-firstIndex)/2);i++) {
            int temp = xCorr[firstIndex];
            xCorr[firstIndex] = xCorr[lastIndex-i];
            xCorr[lastIndex-i] = temp;
        }
        return xCorr;
    }
}
