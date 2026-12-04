/*
 * Problem: Ask a sleeping thread to stop.
 * Run this small example to see the result.
 */
package Java_Multithreading;


public class ThreadInterruptDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try { Thread.sleep(5000); }
            catch (InterruptedException e) {
                // The interrupt wakes the sleeping thread.
                System.out.println("Worker stopped");
            }
        });
        worker.start();
        worker.interrupt();
        worker.join();
    }
}
