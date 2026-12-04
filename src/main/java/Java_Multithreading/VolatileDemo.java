/*
 * Problem: Use volatile to share a stop flag between threads.
 * Run this small example to see the result.
 */
package Java_Multithreading;


public class VolatileDemo {
    static volatile boolean running = true;
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            while (running) { Thread.yield(); }
            System.out.println("Stopped");
        });
        worker.start();
        // The worker can see this change to the shared flag.
        running = false;
        worker.join();
    }
}
