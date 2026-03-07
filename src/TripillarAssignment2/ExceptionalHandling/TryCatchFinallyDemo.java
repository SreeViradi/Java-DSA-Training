package TripillarAssignment2.ExceptionalHandling;
public class TryCatchFinallyDemo {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b;   // causes ArithmeticException
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught: Division by zero is not allowed.");
        }
        finally {
            System.out.println("Finally block is always executed.");
        }

        System.out.println("Program continues...");
    }
}