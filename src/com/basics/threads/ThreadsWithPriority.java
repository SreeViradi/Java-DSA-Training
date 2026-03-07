package com.basics.threads; // MaxP, MinP, NorP

public class ThreadsWithPriority extends Thread{
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(Thread.currentThread().getName() + " | Priority: " +
                    Thread.currentThread().getPriority());
        }
    }
    public static void main(String[] args) {
        ThreadsWithPriority t1 = new ThreadsWithPriority();
        ThreadsWithPriority t2 = new ThreadsWithPriority();
        ThreadsWithPriority t3 = new ThreadsWithPriority();
        t1.setName("Low priority thread");
        t2.setName("Medium priority thread");
        t3.setName("High priority thread");
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);
        //t1.setPriority(11); // IllegalArgumentException
        t1.start();
        t2.start();
        t3.start();
    }
}
/*
ℹ️ Points to remember
🌟 Thread Priority is only a suggestion to the JVM or Scheduler
🌟 Higher Priority doesn't guarantee earlier order of execution
🌟 Higher Priority Threads may get more CPU time by the Scheduler
🌟 The actual behaviour depends on JVM & Operating System
 */
