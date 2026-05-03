package org.example;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Sample {

    public static void main(String[] args) {
        String str = "Hi good morning friends";
        System.out.println(Arrays.stream(str.split(" ")).reduce((s, s2) -> s.concat(s2.toUpperCase())));

        String[] strArray=str.split(" ");
        String f=Arrays.asList(strArray).stream().reduce((s, s2) -> s.concat(" ").concat(s2.substring(0,1).toUpperCase()).concat(s2.substring(1).toLowerCase())).get();
        System.out.println(f);

        List<String> listOfString=Arrays.asList("apple", "banana", "cherry","Avocado");
        Map<Integer,List<String>> map1= listOfString.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(map1);

        Map<String,Integer> map=new HashMap<String,Integer>();
        map.put("alex",4);
        map.put("alexpa",6);
        map.put("alexpandian",11);
        map.put("alexpandianda",13);

        List<Map.Entry> mapEntryList= map.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toList());
        Map<String,Integer> map2= map.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toMap(stringIntegerEntry ->stringIntegerEntry.getKey(),stringIntegerEntry -> stringIntegerEntry.getValue(),(o, o2) -> o2,LinkedHashMap::new));

        Function<Integer,Integer> fun= integer -> integer+1;
        Predicate<Integer> pre=integer -> {return false;};


        String input = "stream";
        Map<String, Long> map3 = Arrays.stream(input.split("")).collect(Collectors.groupingBy(s -> s,LinkedHashMap::new, Collectors.counting()));
        String s=map3.entrySet().stream().filter(stringLongEntry -> stringLongEntry.getValue()==1).map(stringLongEntry -> stringLongEntry.getKey()).findFirst().get();
        System.out.println(s);
        //List<Employee>  employees=new ArrayList<>();
        //Map<String, Optional<Employee>> topEarners = employees.stream().collect(Collectors.groupingBy(employee -> employee.getDepartment(),Collectors.maxBy(Comparator.comparing(Employee::getSalary))));


        String sentence = "apple banana apple orange banana apple";
        Map<String, Long> map5= Arrays.stream(sentence.split(" ")).collect(Collectors.groupingBy(o -> o,Collectors.counting()));
        System.out.println("map5");
        Arrays.stream(sentence.split("")).collect(Collectors.groupingBy(o -> o,Collectors.counting()));
        System.out.println(map5);
    }
}
