package com.basics.oops.pillars.inheritance.hierarchial;

import org.w3c.dom.ls.LSOutput;

public class User {
    void role(){
        System.out.println("Generic user");
    }
}
class Admin extends User{
    @Override
    void role(){
        System.out.println("Admin user");
    }
}
class Guest extends User{
    @Override
    void role(){
        System.out.println("Guest user");
    }
    public static void main(String[] args) {
        User user = new User();
        user.role();
        User user1 = new Admin();
        user1.role();
        User user2 = new Guest();
        user2.role();
    }
}
// ✔️ℹ️ The reference dosen't matter - the object matters
