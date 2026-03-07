package com.basics.exceptions;

public class E1 {
    public static void main(String[] args) {
        int i,j,k=0;
        i = 10;
        j = 2;
        try {
            k = i / j;
            String name = "Java";
            System.out.println(name.charAt(6));
        }catch (ArithmeticException e){
            System.out.println("Cannot be divisible by Zero");
            e.printStackTrace();
        }catch (StringIndexOutOfBoundsException e){
            System.out.println("The index of string is OOB");
        }
        System.out.println("The value of k is: " + k);
    }
}
