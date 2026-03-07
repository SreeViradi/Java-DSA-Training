package com.basics.strings;

public class DifferenceDemo {
    public static void main(String[] args) {
        String s = "Java";
        // hashcode -> unique id or no given by JVM
        System.out.println("String before: " + s.hashCode());
         s = s + "DSA";
        System.out.println("String after: " + s.hashCode());
        // This proves that Strings sre "immutable"

//        for(int i=0;i<1000;i++){
//            s = s + "DSA";
//        } This is bas because it will create 1000 new objects
        // To do this we have two special "mutable" Strings
        // StringBuffer & StringBuilder -> java.lang
        StringBuilder bulider = new StringBuilder("Java");
        System.out.println("Builder before: " + bulider.hashCode());
        bulider.append("DSA");
        System.out.println("Builder after: " + bulider.hashCode());
    }
}
