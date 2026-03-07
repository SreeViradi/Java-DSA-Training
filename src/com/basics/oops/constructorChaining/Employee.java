package com.basics.oops.constructorChaining;

public class Employee {
    int id;
    String name;
    double salary;
    static String company = "Google";
    Employee(){
        this("Not Assigned", 0, 0.0);
    }
    Employee(int id, String name){
        this(name,id,30000);
    }
    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    void display(){
        System.out.println(id + " " + name + " " + salary + " " + company);
    }
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(100,"Siri");
        Employee e3 = new Employee("Teja",101,300000);
        e1.display();
        e2.display();
        e3.display();
    }
}
