package org.example;

import java.util.*;
import java.util.stream.Collectors;

class Product {
    private String name;
    public Product(String name) { this.name = name; }
    public String getName() { return name; }
    @Override
    public String toString() { return name; }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product p = (Product) o;
        return name.equals(p.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

class Category {
    private String name;
    private List<Product> products;

    public Category(String name, List<Product> products) {
        this.name = name;
        this.products = products;
    }


    public List<Product> getProducts() {
        return products;
    }
}

public class SortByValue {

    class Solution {
        public int solution(int[] A) {
            HashSet<Integer> set=new HashSet(Arrays.asList(A));
            System.out.println("set da"+set.toString());
            set.forEach(System.out::println);
            for(int i=1;i<100000;i++){
                if(!set.contains(i))
                    return i;
            }
            return 1;
        }
    }

    public static void main(String[] args) {
        int[] A={1,2,3,4,5,6,7};
        List<int[]> list= Arrays.asList(A);
        //list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        //list.stream().max(Integer::compare);
        //list.stream().reduce(Integer::sum);
        //list.stream().filter(a-> a!=0).collect(Collectors.toList());
        HashSet<Integer> set=new HashSet(list);
        set.forEach(System.out::println);
        //List<Integer> list2=list.stream().filter(a-> a%2==0).collect(Collectors.toList());
        //int findfirst=list.stream().filter(a-> a>5).findFirst().get();

        //System.out.println(list2);
        //System.out.println(findfirst);

        List<String> listOfString=Arrays.asList("apple", "banana", "cherry","Avocado");
        long count=listOfString.stream().filter(s -> String.valueOf(s.charAt(0)).equalsIgnoreCase("a")).count();
        List<String> listOfString2=listOfString.stream().map(s -> s.toUpperCase()).collect(Collectors.toList());
        //listOfString.stream().collect(Collectors.groupingBy(o -> o, Collectors.groupingBy())

        System.out.println(listOfString2);
        System.out.println(count);

        Map<String,Integer> map=new HashMap<String,Integer>();
        map.put("alex",4);
        map.put("alexpa",6);
        map.put("alexpandian",11);
        map.put("alexpandianda",13);



        Map<String, Integer> collect = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (e1, e2) -> e1,LinkedHashMap::new ));

        List<List<String>> nestedList = Arrays.asList(
                Arrays.asList("Apple", "Banana"),
                Arrays.asList("Orange", "Mango"),
                Arrays.asList("Grapes", "Pineapple")
        );

        nestedList.stream().flatMap(strings -> strings.stream()).collect(Collectors.toList());


        Category fruits = new Category("Fruits", Arrays.asList(new Product("Apple"), new Product("Banana")));
        Category tropical = new Category("Tropical", Arrays.asList(new Product("Mango"), new Product("Banana")));

        List<Category> categories = Arrays.asList(fruits, tropical);

        // Extracting a flat list of products using flatMap
        Map<Product, Long> allProducts = categories.stream()
                .flatMap(category -> category.getProducts().stream())
                .collect(Collectors.groupingBy(product -> product,Collectors.counting()));
                //.collect(Collectors.toMap(product -> product,product -> 1,Integer::sum));
        System.out.println(allProducts);

    }
}
