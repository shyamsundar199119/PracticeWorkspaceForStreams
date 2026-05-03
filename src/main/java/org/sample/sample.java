package org.sample;

import org.example.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class sample {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5,6,7,51,1);
        list.stream().forEach(System.out::print);
        list.stream().filter(x->x>50).forEach(System.out::println);
        List<String> listOfStr= Arrays.asList("Shyam","Sundar","durai","ian");
        listOfStr.stream().max(Comparator.comparingInt(String::length));
        listOfStr.stream().map(str->str.toUpperCase()).forEach(System.out::println);
        System.out.println("Total count of elements in list --> "+list.stream().count());
        System.out.println("First elements in list --> "+list.stream().findFirst().get());
        System.out.println("Is negative elements present in list --> "+list.stream().filter(x->x<0).findFirst().isPresent());
        System.out.println("Is all elements positive in list --> "+list.stream().filter(x->x<0).findFirst().isEmpty());

        list.stream().map(x-> x*x).collect(Collectors.toList());
        //try duplicate
        list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        list.stream().skip(3).collect(Collectors.toList());
        list.stream().limit(5).forEach(System.out::println);
        System.out.println(list.stream().min(Comparator.comparingInt(Integer::intValue)).get());
        System.out.println(list.stream().reduce(Integer::sum).get());



        listOfStr.stream().filter(str-> str.startsWith("a") || str.startsWith("A")).forEach(System.out::println);
        Map<String, Integer> map= listOfStr.stream().collect(Collectors.toMap(String::valueOf,String::length));
        Map.Entry entryset=map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).findFirst().get();
        System.out.println("Longest word--?"+entryset.getKey());
        System.out.println("Total elements with value greaters than 5 is "+map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).filter(stringIntegerEntry -> stringIntegerEntry.getValue()>5).count());
        List<String> listOfStr2= Arrays.asList("Shyam","Sundar","durai","ian",null);
        listOfStr2.stream().filter(Objects::isNull).collect(Collectors.toList());
        listOfStr2.stream().filter(Objects::nonNull).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(Objects::isNull).filter(stringLongEntry -> stringLongEntry.getValue()>1).collect(Collectors.toList());
        System.out.println("map " + list.stream().collect(Collectors.groupingBy(integer -> integer%2==0? "even":"odd",Collectors.counting())));

        System.out.println("group by length"+listOfStr.stream().collect(Collectors.groupingBy(o -> o.length())));
        System.out.println("Count how many times each number appears."+list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));
        System.out.println("the most frequent number.."+list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()));


        Employee emp=new Employee("IT",60000,"ram");
        Employee emp1=new Employee("IT",40000,"shyam");
        Employee emp2=new Employee("Op",50000,"sundar");
        List<Employee> listOfemp=new ArrayList<>();
        listOfemp.add(emp);
        listOfemp.add(emp1);
        listOfemp.add(emp2);

        System.out.println("Group employees by department"+listOfemp.stream().collect(Collectors.groupingBy(employee -> employee.getDepartment())));
        System.out.println("Find average salary per department."+listOfemp.stream().collect(Collectors.groupingBy(employee -> employee.getDepartment(),Collectors.averagingInt(value -> value.getSalary()))));


        System.out.println("Find second highest salary"+listOfemp.stream().sorted(Comparator.comparingInt(value -> value.getSalary())).skip(1).findFirst());
        System.out.println("top 3 highest numbers");
        list.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::print);

        List<Integer> sortedList=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());




    }
}
