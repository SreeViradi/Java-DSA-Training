package com.basics.oops.pillars.inheritance.multi;

public class SimpleCalculator {
    void add(int a, int b){
        System.out.println(a+b);
    }
    void subtract(int a, int b){
        System.out.println(a-b);
    }
}
class AdvancedCalculator extends SimpleCalculator{
    void divide(int a,int b){
        System.out.println(a/b);
    }
    void multiply(int a,int b){
        System.out.println(a*b);
    }
}
class SuperAdvancedCalculater extends AdvancedCalculator{
    void square(int x){
        System.out.println(Math.pow(x,2));
    }
    void cube(int x){
        System.out.println(Math.pow(x,3));
    }
    public static void main(String[] args) {
        System.out.println("=====================================");
        SimpleCalculator c1 = new SimpleCalculator();
        c1.add(2,4);
        c1.subtract(8,4);
        System.out.println("=====================================");
        AdvancedCalculator c2 = new AdvancedCalculator();
        c2.add(3,5);
        c2.subtract(9,2);
        c2.multiply(4,5);
        c2.divide(8,2);
        System.out.println("=====================================");
        SuperAdvancedCalculater c3 = new SuperAdvancedCalculater();
        c3.add(3,4);
        c3.subtract(5,4);
        c3.multiply(15,17);
        c3.divide(40,5);
        c3.square(4);
        c3.cube(5);
        System.out.println("=====================================");
    }
}