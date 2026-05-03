package org.example;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

class Index{
    int var1;
    int var2;

    public Index(int var1, int var2) {
        this.var1 = var1;
        this.var2 = var2;
    }

    @Override
    public String toString() {
        return "Index{" +
                "var1=" + var1 +
                ", var2=" + var2 +
                '}';
    }
}

public class TwoSumProblem {
    public static void main(String[] args) {
        int[] arr=new int[10];
        for(int i=0;i<10;i++){
            arr[i]=i;
        }

        int value =11;
        System.out.println(getIndexOfArraysWhichAddesUpTo(arr,value));

    }

    public static List<Index> getIndexOfArraysWhichAddesUpTo(int[] arr,int value){
        Map<Integer, Index> map=new HashMap<Integer, Index>();

        for(int i=0; i < arr.length ; i++){
            int bal = value - arr[i];
            if(map.containsKey(bal)){
                map.put(bal,new Index(Math.min(bal,arr[i]),Math.max(bal,arr[i])));
            } else {
                map.put(arr[i],null);
            }
        }

        return map.entrySet().stream().filter(integerIndexEntry -> integerIndexEntry.getValue()!=null).map(integerIndexEntry -> integerIndexEntry.getValue()).collect(Collectors.toList());
    }
}
