/*
Problem: Demonstrate single threaded counter with a small Java program.
Input: Values entered by the user.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package Java_Multithreading;

import java.util.*;


class Counter{
    int count = 1;
    int limit;

    synchronized void increment(){
        count++;
    }
}

public class SingleThreadedCounter {
    // Run the example and print its result.
    public static void main(String[] args) {


        Counter counter = new Counter();
        // Read input from the keyboard.
        Scanner sc = new Scanner(System.in);
        counter.limit = 10000;


        Thread t1 = new Thread(() -> {
            // Try each value in the chosen range.
            for(int i = 1; i<=counter.limit; i++){
                counter.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i = 1; i<counter.limit; i++){
                counter.increment();
            }
        });
        t1.start();
        t2.start();
        // Run this work while handling possible errors.
        try {
        t1.join();
        t2.join();
        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }

        System.out.println(counter.count);
    }
}
