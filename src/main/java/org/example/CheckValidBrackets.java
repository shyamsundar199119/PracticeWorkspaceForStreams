package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class CheckValidBrackets {
    public static void main(String[] args) {
        String s="{[()]}";
        List<String> list= Arrays.asList(s.split(""));
        Stack stack=new Stack();

        
        for(int i=0;i<list.size();i++){
            if(list.get(i).equals("{")|| list.get(i).equals("[") || list.get(i).equals("(")){
                stack.push(list.get(i));
            } else if((list.get(i).equals("}") && stack.peek().equals("{")) ||
                    (list.get(i).equals("]") && stack.peek().equals("[") )  ||
                    (list.get(i).equals(")") && stack.peek().equals("(") ) ){
                stack.pop();
                continue;
            } else {
                System.out.println("Incorrect bracket order");
            }
        }

        if(stack.empty()) System.out.println("Correct bracket order");
    }
}
