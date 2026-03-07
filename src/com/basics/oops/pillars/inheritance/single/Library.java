package com.basics.oops.pillars.inheritance.single;

public class Library {
    String name;
    int id;

    public Library(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
class Book extends Library{
    double price;
    Book(int id, String name, double price){
        super(id, name);
        this.price = price;
    }
    void display(){
        System.out.println(id + " " + name + " " + price);
    }
    public static void main(String[] args) {
        Book book = new Book(99,"Harry Potter",1000);
        book.display();
    }
}