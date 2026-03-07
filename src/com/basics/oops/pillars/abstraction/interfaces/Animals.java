package com.basics.oops.pillars.abstraction.interfaces;

public interface Animals {
    // ℹ️ Interfaces have methods with completely empty bodies
    // ❌ Interfaces don't have normal methods
    // ✅ So they exhibit 100% abstraction
    // ℹ️ The methods are defined in the child class
    void run();
    void loves_to_eat();
}
class Rat implements Animals{

    @Override
    public void run() {
        System.out.println("Rats run fast!");
    }

    @Override
    public void loves_to_eat() {
        System.out.println("Rats love to eat cheese!");
    }
}
class Cat implements Animals{

    @Override
    public void run() {
        System.out.println("Cats run fast!");
    }

    @Override
    public void loves_to_eat() {
        System.out.println("Cats love to eat Rats!");
    }
}
class InterfaceDemo{
    public static void main(String[] args) {
        Rat rat = new Rat();
        rat.run();
        rat.loves_to_eat();
        Cat cat = new Cat();
        cat.run();
        cat.loves_to_eat();
    }
}
