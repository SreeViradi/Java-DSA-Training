package TripillarAssignment2.ExceptionalHandling;
// Create a thread by extending Thread class
class MyThread extends Thread {
    MyThread() {
    }

    public void run() {
        System.out.println("Thread is running...");
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();  // Create thread object
        t1.start();                    // Start the thread
    }
}