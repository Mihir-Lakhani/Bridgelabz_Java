/*
 * Problem: Set and print a thread's priority.
 * Run this small example to see the result.
 */
package Java_Multithreading;


public class ThreadPriorityDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> System.out.println("Running"));
        // Priority is a scheduling hint, not a guaranteed order.
        worker.setPriority(Thread.NORM_PRIORITY + 1);
        System.out.println(worker.getPriority());
        worker.start(); worker.join();
    }
}
