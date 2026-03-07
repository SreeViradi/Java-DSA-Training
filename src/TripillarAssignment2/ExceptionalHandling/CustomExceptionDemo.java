package TripillarAssignment2.ExceptionalHandling;
// Custom Exception Class
class MyException extends Exception {
    MyException(String message) {
        super(message);
    }
}

public class CustomExceptionDemo {
    public static void main(String[] args) {
        try {
            int number = -5;

            if (number < 0) {
                throw new MyException("Number cannot be negative.");
            }

            System.out.println("Number is: " + number);
        }
        catch (MyException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }
    }
}