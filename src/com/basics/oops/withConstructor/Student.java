package com.basics.oops.withConstructor;

public class Student {
    // Instance variables
    int USN;
    String name;
    int marks;
    static String college = "SNPSU";
    Student(int USN, String name, int marks){
        this.USN = USN;
        this.name = name;
        this.marks = marks;
    }
    void evaluateMarks(){
        if(marks<45){
            System.out.println(name + " has FAILED");
        }else{
            System.out.println(name + " has PASSED");
        }
    }
    void studentDetails(){
        System.out.println(name + "-" + USN + "-" + marks + "-" + college);
    }
    public static void main(String[] args) {
        // Object Creation Syntax: ClassName obj = new ClassName();
        Student s1 = new Student(109,"Siri",45);
        Student s2 = new Student(69,"Dhanu",45);
        s1.studentDetails();
        s2.studentDetails();
    }
}

