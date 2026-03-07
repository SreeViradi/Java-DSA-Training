package com.basics.staticKeyword;

public class Example {
    // Static belongs to the stack memory
    // No objects are needed for it
    static int x = 2;
    static {
        System.out.println("Open the System!");
    }
    public static void main(String[] args) {
        System.out.println("SNPSU-EEE-2027");
        System.out.println(x);
    }
    static {
        System.out.println("Start the app!");
        System.out.println("Start the Game!!");
        System.out.println("Finish the match");
    }

}
