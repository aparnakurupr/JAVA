package basics;

public class ThreadDemo {

    // MyThread1 class extending Thread
    static class MyThread1 extends Thread {
        public void run() {
            System.out.println("Thread1 is running");
        }
    }

    // MyThread2 class extending Thread
    static class MyThread2 extends Thread {
        public void run() {
            System.out.println("Thread2 is running");
        }
    }

    public static void main(String[] args) {
        // Creating instances of MyThread1 and MyThread2
        MyThread1 obj1 = new MyThread1();
        MyThread2 obj2 = new MyThread2();
        
        // Starting the threads
        obj1.start();
        obj2.start();
    }
}
