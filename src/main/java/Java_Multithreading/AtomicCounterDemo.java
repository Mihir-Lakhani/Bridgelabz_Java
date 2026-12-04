/*
 * Problem: Count changes made by two threads safely.
 * Run this small example to see the result.
 */
package Java_Multithreading;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounterDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger count = new AtomicInteger();
        Runnable work = () -> {
            for (int i = 0; i < 100; i++) { count.incrementAndGet(); }
        };
        Thread first = new Thread(work), second = new Thread(work);
        first.start(); second.start();
        // Wait for both threads before reading the total.
        first.join(); second.join();
        System.out.println(count.get());
    }
}
