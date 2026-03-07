package com.basics.oops.pillars.inheritance.single;

public class Animal { //Parent class or super class
    void eat(){
        System.out.println("Animal eats some food!!");
    }
}
class Cat extends Animal{ // Child class or sub class
    void run(){
        System.out.println("Cats run very fast!!");
    }
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.run();
        cat.eat();
    }
}