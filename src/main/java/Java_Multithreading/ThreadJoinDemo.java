/*
 * Problem: Wait for another thread with join.
 * Run this small example to see the result.
 */
package Java_Multithreading;


public class ThreadJoinDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> System.out.println("Work finished"));
        worker.start();
        // Do not continue until the worker finishes.
        worker.join();
        System.out.println("Main continues");
    }
}
