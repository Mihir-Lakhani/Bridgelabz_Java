/*
 * Problem: Run a task with the Runnable interface.
 * Run this small example to see the result.
 */
package Java_Multithreading;


public class RunnableDemo {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> System.out.println("Task running");
        // Give the task to a new thread.
        Thread worker = new Thread(task);
        worker.start();
        worker.join();
    }
}
