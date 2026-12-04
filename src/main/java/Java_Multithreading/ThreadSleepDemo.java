/*
 * Problem: Pause a worker thread briefly.
 * Run this small example to see the result.
 */
package Java_Multithreading;


public class ThreadSleepDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                // Sleep pauses the current thread for about 100 ms.
                Thread.sleep(100);
                System.out.println("Awake");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        worker.start(); worker.join();
    }
}
