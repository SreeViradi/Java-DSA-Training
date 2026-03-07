package TripillarAssignment2.ExceptionalHandling;
class thread implements Runnable {

    public void run() {
        System.out.println("Thread is running...");
    }

    public static void main(String[] args) {
        MyThread obj = new MyThread();   // Create object of class
        Thread t = new Thread(obj);      // Pass Runnable object to Thread
        t.start();                       // Start the thread
    }
}