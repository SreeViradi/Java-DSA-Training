package com.basics.loopingStatements;

public class BreakStatement {
    public static void main(String[] args) {
        // break statemnet ends the loop and goes outbof the loop
        for(int i=1;i<5;i++){
            if(i == 3){
                break;
            }
            System.out.print(i + " ");
        }
    }
}
