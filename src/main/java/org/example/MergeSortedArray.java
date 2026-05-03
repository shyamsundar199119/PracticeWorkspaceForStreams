package org.example;

import java.util.Arrays;

public class MergeSortedArray {

    public static void main(String[] args) {
        Integer[] arr2=new Integer[]{1,2,3,4,5,6};
        Integer[] arr=new Integer[]{7,8};
        int size=arr.length+arr2.length;
        Integer[] arr3=new Integer[size];
        int i=0,firstArrIndex=0,secondArrIndex=0;
        while(i<size){
            System.out.println("firstArrIndex"+firstArrIndex);
            System.out.println("secondArrIndex"+secondArrIndex);
            if((firstArrIndex<arr.length || secondArrIndex<arr2.length) && arr[firstArrIndex]<=arr2[secondArrIndex]){
                arr3[i]=arr[firstArrIndex];
                firstArrIndex++;
            } else {
                arr3[i]=arr2[secondArrIndex];
                secondArrIndex++;
            }
            i++;
        }
        System.out.println(Arrays.asList(arr3));
    }
}
