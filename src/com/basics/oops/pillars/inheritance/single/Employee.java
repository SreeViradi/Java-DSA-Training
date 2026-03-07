package com.basics.oops.pillars.inheritance.single;

public class Employee {
    int id;
    String name;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
}
class Lecturer extends Employee{
    String subject;
    Lecturer(int id, String name, String subject){
        super(name, id);
        this.subject = subject;
    }
    void details(){
        System.out.println(id + " " + name + " " + subject);
    }
    public static void main(String[] args) {
        Lecturer lecturer = new Lecturer(109,"Siri","EEE");
        lecturer.details();
    }
}