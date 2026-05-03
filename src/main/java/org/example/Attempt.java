package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Attempt {

    public static void main(String[] args) {
        Attempt attempt=new Attempt();
        List<Double> xCorr= Arrays.asList(1.0,2.0,3.0,4.0,10.0,6.0,7.0);
        List<Double> suddenChanges=attempt.determineSuddenChanges(xCorr);
        suddenChanges.stream().forEach(System.out::println);
    }

    public List<Double> determineSuddenChanges(List<Double> xCorr){
        List<Double> suddenChanges=new ArrayList<Double>();

        Double allowedDeviation = calculateAllowedDeviation(xCorr);

        for(int index=1;index<xCorr.size();index++){
            if(xCorr.get(index) - xCorr.get(index-1) > allowedDeviation) {
                suddenChanges.add(xCorr.get(index));
            }
        }

        return suddenChanges;
    }

    public Double calculateAllowedDeviation(List<Double> xCorr){
        //formula to find this standard deviation
        List<Double> listTodetermineAverage=new ArrayList<Double>();
        for(int index=1;index<xCorr.size();index++){
            listTodetermineAverage.add(xCorr.get(index) - xCorr.get(index-1));
        }
        return listTodetermineAverage.stream().mapToDouble(Double::doubleValue).average().getAsDouble();
    }
}
