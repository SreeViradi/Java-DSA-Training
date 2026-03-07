package TripillarAssignment2.ExceptionalHandling;
class NumberPrinter {
    int number = 1;
    int limit = 10;

    synchronized void printOdd() {
        while (number <= limit) {
            if (number % 2 == 0) {
                try {
                    wait();
                } catch (Exception e) {}
            }
            else {
                System.out.println("Odd Thread: " + number);
                number++;
                notify();
            }
        }
    }

    synchronized void printEven() {
        while (number <= limit) {
            if (number % 2 == 1) {
                try {
                    wait();
                } catch (Exception e) {}
            }
            else {
                System.out.println("Even Thread: " + number);
                number++;
                notify();
            }
        }
    }
}

public class AlternateThreadDemo {
    public static void main(String[] args) {

        NumberPrinter np = new NumberPrinter();

        Thread t1 = new Thread(() -> np.printOdd());
        Thread t2 = new Thread(() -> np.printEven());

        t1.start();
        t2.start();
    }
}