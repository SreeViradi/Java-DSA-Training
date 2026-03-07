package TripillarAssignment2;
class StaticBlockDemo {

    static int number;

    // Static block
    static {
        System.out.println("Static block executed");
        number = 50;
    }

    public static void main(String[] args) {
        System.out.println("Value of number: " + number);
    }
}