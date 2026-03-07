package com.basics.oops.pillars.inheritance.multiple;

public interface IceCream1 {
    String icecream1();
}
interface IceCream2{
    String icecream2();
}
interface IceCream3{
    String icecream3();
}
class IceCreams implements IceCream1,IceCream2,IceCream3{

    @Override
    public String icecream1() {
        return "Chocolate!";
    }

    @Override
    public String icecream2() {
        return "Cotton Candy!";
    }

    @Override
    public String icecream3() {
        return "Roasted Coffee!";
    }
    public static void main(String[] args) {
        IceCreams cream = new IceCreams();
        System.out.println("Customer likes: " + cream.icecream1());
        System.out.println("Customer likes: " + cream.icecream2());
        System.out.println("Customer likes: " + cream.icecream3());
    }
}
