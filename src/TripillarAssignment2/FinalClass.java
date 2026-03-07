package TripillarAssignment2;
class Animal {
    void display() {
        System.out.println("This is a final class");
    }
}

// Trying to inherit the final class
class Dog extends Animal {   // This will cause an error
    void show() {
        System.out.println("Dog class");
    }
}

public class FinalClass {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.display();
    }
}