package com.basics.threads;

public class FestRegistration {
    // Form Fill-up
    static class FormFilling extends Thread{
        public void run(){
            System.out.println("Form Filling Has Started!!");
        }
    }
    // Upload Documents
    static class DocumentUpload extends Thread{
        public void run(){
            System.out.println("Document Upload Gas Started!!");
        }

    }
    // Email Notification
    static class EmailNotification extends Thread{
        public void run(){
            System.out.println("Email Notification Sent!!");
        }
    }
    public static void main(String[] args) {
        FormFilling t1 = new FormFilling();
        DocumentUpload t2 = new DocumentUpload();
        EmailNotification t3 = new EmailNotification();
        t1.start();
        t2.start();
        t3.start();
    }
}
/*
ℹ️ Points to remember:
🌟 Java Program starts with one main thread
🌟 Threads allow "parallel execution" -> Concurrency
🌟 Output order is never guaranteed
🌟 Threads share the same memory
🌟 Improves the performance and responsiveness
🌟 When start() function is called the JVM creates a new thread
🌟 When run() is called directly, there is no Concurrency
ℹ️ Process vs Thread
🌟 Process is a running program
🌟 Thread is a path of execution inside the program
🌟 A process has its own memory
🌟 Threads share the same memory
🌟 Creating a Threads is cheaper than creating a Process
🟢 Example:
🌟 Process -> Google Chrome Browser; Thread -> New tab of Chrome
🌟 Closing a tab will not close Chrome or will not kill Chrome
 */