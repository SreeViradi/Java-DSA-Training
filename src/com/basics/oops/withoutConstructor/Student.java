package com.basics.oops.withoutConstructor;

public class Student {
    // Instance variables
    int USN;
    String name;
    int marks;
    void evaluateMarks(){
        if(marks<45){
            System.out.println(name + " has FAILED");
        }else{
            System.out.println(name + " has PASSED");
        }
    }
    public static void main(String[] args) {
        // Object Creation Syntax: ClassName obj = new ClassName();
        Student s1 = new Student();
        s1.USN = 109;
        s1.name = "Siri";
        s1.marks = 50;
        Student s2 = new Student();
        s2.USN = 96;
        s2.name = "Priya";
        s2.marks = 50;
        Student s3 = new Student();
        s1.evaluateMarks();
        s2.evaluateMarks();
    }
}
