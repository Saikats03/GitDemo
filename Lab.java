class MyThread2 extends Thread {
    public void run() {
        System.out.println("MyThread is running 1.");
    }
}
class MyThread3 extends Thread {
    public void run() {
        System.out.println("MyThread is running 2.");
    }
}

public class Lab {
    public static void main(String[] args) {
        MyThread2 thread1 = new MyThread2();
        MyThread3 thread2 = new MyThread3();
        thread1.start(); // Start the thread
        thread2.start();

    }
}
