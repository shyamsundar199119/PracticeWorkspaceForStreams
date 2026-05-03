package org.example;

public class LongestSubString {
    public static void main(String[] args) {
        String s="edhoda";
        String longest="";
        for(int i=0;i<s.length();i++){
            for(int j=1;j<s.length();j++){
                if(String.valueOf(s.charAt(i)).equals(s.charAt(j))){
                    longest=s.substring(i,j-1);
                } else {

                }
            }
        }
    }
}
