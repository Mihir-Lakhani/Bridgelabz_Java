/*
 * Problem: Protect a shared counter with synchronized.
 * Run this small example to see the result.
 */
package Java_Multithreading;


public class SynchronizedBlockDemo {
    static int count = 0;
    public static void main(String[] args) throws InterruptedException {
        Runnable work = () -> {
            for (int i = 0; i < 100; i++) {
                // Only one thread changes count at a time.
                synchronized (SynchronizedBlockDemo.class) { count++; }
            }
        };
        Thread first = new Thread(work), second = new Thread(work);
        first.start(); second.start();
        first.join(); second.join();
        System.out.println(count);
    }
}
