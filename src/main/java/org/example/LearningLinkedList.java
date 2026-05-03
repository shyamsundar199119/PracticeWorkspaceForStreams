package org.example;

import java.util.PriorityQueue;

public class LearningLinkedList {
    public static void main(String[] args) {
        int[] arr=new int[]{1,2,3,4,5,6,8,9};
        System.out.println(findNthLargestValue(arr,3));
    }

    public static int  findNthLargestValue(int[] arr, int n){
        PriorityQueue<Integer> priorityQueue=new PriorityQueue<Integer>();

        int i=0;
        while(i<arr.length){
            priorityQueue.add(arr[i]);
            if(priorityQueue.size()>n){
                priorityQueue.poll();
            }
            i++;

        }
        return priorityQueue.peek();
    }
}
