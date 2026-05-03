package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ChangeDeviation {
    public static void main(String[] args) {
        List<Double> xCorr= Arrays.asList(1.0,2.0,3.0,4.0,10.0,6.0,7.0);
        List<Double> suddenChange= determineSuddenDeviation(xCorr);
        System.out.println(suddenChange);
        suddenChange.stream().forEach(System.out::println);
    }
    public static List<Double> determineSuddenDeviation(List<Double> xCorr){
        List<Double> suddenChange=new ArrayList<Double>();
        Double threshold= determineThreshold(xCorr);

        for(int i=1;i<xCorr.size();i++){
            if(Math.abs(xCorr.get(i) - xCorr.get(i-1)) > threshold){
                suddenChange.add(xCorr.get(i));

                if(i+1 <xCorr.size() && !(xCorr.get(i-1) - xCorr.get(i+1) > threshold)){
                    i++;
                }
            }
        }
        return suddenChange;
    }

    public static Double determineThreshold(List<Double> xCorr){
        List<Double> differentList=new ArrayList<Double>();
        for(int i=1;i<xCorr.size();i++) {
            differentList.add(Math.abs(xCorr.get(i) - xCorr.get(i-1)));
        }
        return differentList.stream().mapToDouble(Double::doubleValue).average().getAsDouble();
    }
}
