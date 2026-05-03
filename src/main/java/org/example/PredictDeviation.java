package org.example;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.IntStream;

public class PredictDeviation {
    public static void main(String[] args) {
        PredictDeviation predictDeviation=new PredictDeviation();
        int[] xCorr = new int[]{1,2,3,4,5,6,7,12,13,14};
        List<Integer> deviation=predictDeviation.detectDeviation(xCorr);
        deviation.stream().forEach(System.out::println);
    }

    public List<Integer> detectDeviation(int[] xCorr){
        List<Integer> deviation=new ArrayList<Integer>();
         //TODO  revisit and come up with logic to calculate threshold dynamically
        double threshold=determineThreshold(xCorr);

        for(int i=1;i<xCorr.length;i++){
            if(xCorr[i] -  xCorr[i-1]> threshold){
                deviation.add(xCorr[i]);
            }
        }
        //List<Integer> deviation = IntStream.range(1,xCorr.length).filter(operand -> xCorr[operand] - xCorr[operand-1] > threshold).collect(() -> new ArrayList(),(objects, value) -> objects.add(value),(objects, objects2) -> objects.addAll(objects2) );
        return deviation;
    }

    public double determineThreshold(int[] xCorr){
        List<Integer> differenceBetweenXcorrValues=new ArrayList<Integer>();
        for(int i=1;i<xCorr.length;i++){
            differenceBetweenXcorrValues.add(xCorr[i] -  xCorr[i-1]);
        }
        return differenceBetweenXcorrValues.stream().mapToInt(Integer::intValue).average().getAsDouble();
    }
}
