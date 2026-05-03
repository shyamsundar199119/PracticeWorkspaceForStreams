package org.example;

import java.util.*;
import java.util.stream.Collectors;

class  Catelog {
    List<Products> productList=new ArrayList<Products>();
}

class Products {

    String name="";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class Attempt2 {

    public static void main(String[] args) {
        List<Catelog> clist=new ArrayList<Catelog>();
        List<Double> xCorr= Arrays.asList(1.0,2.0,3.0,4.0,10.0,11.0,12.0);

        Map<String,Long> productMap=clist.stream().flatMap(catelog -> catelog.productList.stream())
                .collect(Collectors.groupingBy(products -> products.getName(), Collectors.counting()));

    }
}
