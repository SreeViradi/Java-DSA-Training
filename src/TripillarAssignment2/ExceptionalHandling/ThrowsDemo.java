package TripillarAssignment2.ExceptionalHandling;
import java.util.Scanner;

public class ThrowsDemo {

    // Method using throws keyword
    static void checkNumber(int num) throws ArithmeticException {
        if (num < 0) {
            throw new ArithmeticException("Number cannot be negative");
        } else {
            System.out.println("Number is: " + num);
        }
    }

    public static void main(String[] args) {
        try {
            checkNumber(-5);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}