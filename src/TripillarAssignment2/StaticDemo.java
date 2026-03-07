package TripillarAssignment2;
class StaticDemo {

    static int count = 0;   // static variable

    StaticDemo() {
        count++;   // increment count when object is created
    }

    static void display() {   // static method
        System.out.println("Number of objects created: " + count);
    }

    public static void main(String[] args) {

        StaticDemo obj1 = new StaticDemo();
        StaticDemo obj2 = new StaticDemo();
        StaticDemo obj3 = new StaticDemo();

        StaticDemo.display();   // calling static method
    }
}
