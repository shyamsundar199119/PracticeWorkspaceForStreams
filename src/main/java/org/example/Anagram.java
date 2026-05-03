package org.example;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Anagram {
    public static void main(String[] args) {
        String s= "worth";
        String s2="throw";
        //Map<Character,Integer> map=new HashMap<>();
        Map<String,Long> map = Arrays.stream(s.split("")).collect(Collectors.groupingBy(s1 -> s1,Collectors.counting()));
        Map<String,Long> map2 = Arrays.stream(s2.split("")).collect(Collectors.groupingBy(s1 -> s1,Collectors.counting()));

        String check= map.equals(map2) ? "true":"false";
        System.out.println(check);

        Integer[] arr=new Integer[]{1,2,3,4,5,6,7,8,1,2,3,4,5};
        Map<Integer,Long> map3 = Arrays.stream(arr).collect(Collectors.groupingBy(s1 -> s1,Collectors.counting()));
        List<Integer> duplicateInterger= map3.entrySet().stream().filter(integerLongEntry -> integerLongEntry.getValue()>1?true:false)
                .map(integerLongEntry -> integerLongEntry.getKey()).collect(Collectors.toList());
        System.out.println(duplicateInterger);
    }
}
