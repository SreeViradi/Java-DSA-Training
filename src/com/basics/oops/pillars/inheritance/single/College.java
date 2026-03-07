package com.basics.oops.pillars.inheritance.single;

public class College {
    static String name = "SNPSU";
    String address;
    int pincode;

    public College(String address, int pincode) {
        this.address = address;
        this.pincode = pincode;
    }
}
class Department extends College{
    String block;
    int lecturercount;
    Department(String address, int pincode, String block, int lecturercount){
        super(address, pincode);
        this.block = block;
        this.lecturercount = lecturercount;
    }
    void collegeDetails(){
        System.out.println(address + " " + pincode + " " + block + " " + lecturercount + " " + College.name);
    }

    public static void main(String[] args) {
        Department department = new Department("Chikabanavara",73,"C",4);
        department.collegeDetails();
    }
}
/*
Points to remember
✅ super.something -> variable from Parent Class
✔️ super() -> constructor of the Parent Class
❌ Don't use super. for constructor
ℹ️ These are important for interviews & vivas
*/