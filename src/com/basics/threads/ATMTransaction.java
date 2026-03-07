package com.basics.threads;

public class ATMTransaction extends Thread{
    public void run(){
        System.out.println("Processing ATM Transaction!");
    }
    public static void main(String[] args) {
        ATMTransaction tx = new ATMTransaction();
        System.out.println("Thread State before start(): " + tx.getState()); // New -> Object Created
        tx.start();
        System.out.println("Thread State after start(): " + tx.getState()); // Runnable
    }
}
/*
ℹ️ Code explanation:
🌟 Initially the thread is in the New State.
🌟 After calling start() it moves to Runnable state, and it executes the run() method
🌟 The exact timing of state change will depend on the JVM Scheduler
ℹ️ Points to remember
🌟 Threads is created only once
🌟 start() changes the state
🌟 Threads cannot be restated
🌟 Final state is Dead or Terminated
🟧 Bullet points for interviews/placement
🟢 A thread can be created by extending the thread class and overriding the run() method.
🟢 run() contains the task()
🟢 start() creates a new thread
🟢 Calling run() directly(❌ No Multithreading)
 */