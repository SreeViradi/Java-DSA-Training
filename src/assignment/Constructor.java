package assignment;

public class Constructor {
    String name;

    // Constructor
    Constructor(String n) {
        name = n;
    }

    void display() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {

        Constructor p = new Constructor("Alice");  // Calling constructor
        p.display();
    }
}
