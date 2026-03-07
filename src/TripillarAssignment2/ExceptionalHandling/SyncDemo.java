package TripillarAssignment2.ExceptionalHandling;
class Counter {
    int count = 0;

    // synchronized method
    synchronized void increment() {
        count++;
    }
}

class Mythread extends Thread {
    Counter c;

    Mythread(Counter c) {
        this.c = c;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            c.increment();
        }
    }
}

public class SyncDemo {
    public static void main(String[] args) throws Exception {
        Counter c = new Counter();

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Counter Value: " + c.count);
    }
}