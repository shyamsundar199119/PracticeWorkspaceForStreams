package org.example;

public class CheckString {
    public static void main(String[] args) {
        String s = "Hello";
        s.concat(" World"); // creates a new String "Hello World"
        System.out.println(s); // still "Hello"
    }
}
