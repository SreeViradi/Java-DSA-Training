package TripillarAssignment2.ExceptionalHandling;
class LifeCycleDemo extends Thread {

    public void run() {
        try {
            System.out.println("Thread is running");

            // Thread goes to waiting state
            Thread.sleep(1000);

            System.out.println("Thread execution completed");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        LifeCycleDemo t1 = new LifeCycleDemo();

        // New State
        System.out.println("Thread state after creation: " + t1.getState());

        t1.start();

        // Runnable / Running State
        System.out.println("Thread state after start(): " + t1.getState());
    }
}