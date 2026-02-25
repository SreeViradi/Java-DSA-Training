package com.basics.methods;

public class Example1 {
    // to access methods without objects , we use static
    static void add(int a , int b){ // Method definition
        // a,b -> Parameters
        // the variables in a method are called parameters
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        //Example1 obj = new Example1(); // heap memory
        add(1,2); // Method call -> 1,2 (Arguments)
        // The actual values passed during method call are arguments
    }
}
