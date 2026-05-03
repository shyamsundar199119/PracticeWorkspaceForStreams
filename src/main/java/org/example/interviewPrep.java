package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class interviewPrep {
    public static void main(String[] args) {
        List<Integer> listOfNumber= Arrays.asList(1,2,3,4,5,6,7,8);
        int target=9;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<listOfNumber.size();i++){
            int complement=target-listOfNumber.get(i);
            if(map.containsKey(complement)){
                System.out.println("Pair found: "+ listOfNumber.get(i) + " and " + complement);
            } else {
                map.put(listOfNumber.get(i),i);
            }

        }

        //problem 3
        List<String> listOfString=Arrays.asList("eat","tea","tan","ate","nat","bat");
        System.out.println(listOfString.stream()
                .collect(Collectors.groupingBy(word -> {
                    char[] chars = word.toCharArray();
                    Arrays.sort(chars);
                    return new String(chars);
                }))
                .values()
                .stream()
                .collect(Collectors.toList()));

        listOfNumber.stream().filter(x->x%2==0).collect(Collectors.toList()).forEach(System.out::println);
        System.out.println(listOfNumber.stream().reduce(Integer::sum));

        listOfNumber.stream().collect(Collectors.groupingBy(integer -> integer,Collectors.counting())).entrySet().stream().filter(integerListEntry -> integerListEntry.getValue()>1).collect(Collectors.toList());

        Employee emp=new Employee("IT",60000,"ram");
        Employee emp1=new Employee("IT",40000,"shyam");
        List<Employee> listOfemp=new ArrayList<>();
        listOfemp.add(emp);
        listOfemp.add(emp1);

        System.out.println(listOfemp.stream().sorted(Comparator.comparingInt(Employee::getSalary).reversed()).collect(Collectors.toList()));



    }
}
