package com.basics.oops.pillars.polymorphism.overloading;

public class Addition {
    static void add(int a,int b){
        System.out.println(a+b);
    }
    static void add(int a,int b, int c){
        System.out.println(a+b+c);
    }
    static void add(float a,float b){
        System.out.println(a+b);
        System.out.println("Float");
    }
    static void add(double a,double b){
        System.out.println(a+b);
        System.out.println("Double");
    }
    public static void main(String[] args) {
        add(3,4);
        add(2,4,6);
        add(2.5f,3.5f);
        add(4.5,6.5);
    }
}
