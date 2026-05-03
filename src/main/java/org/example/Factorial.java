package org.example;

public class Factorial {
    public static void main(String[] args) {
         int i = 5;
        System.out.println(factorial(i,1));
    }
    public static int factorial(int n,int finalValue){
        if(n==1){
            return finalValue;
        } else {
            finalValue = factorial(n-1, finalValue*n);
        }
        return finalValue;
    }
}
