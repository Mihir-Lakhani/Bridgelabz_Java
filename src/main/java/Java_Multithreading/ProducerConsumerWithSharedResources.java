/*
Problem: Demonstrate producer consumer with shared resources with a small Java program.
Input: Values entered by the user.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package Java_Multithreading;

import java.util.*;

class ProducerConsumer{
    public int[] buffer = new int[5];
    int count = -1;

    synchronized public void input() throws InterruptedException {
        // Repeat until the stopping condition is reached.
        while (count == buffer.length-1){
            System.out.println("Inside input loop");
            wait();
        }
        int number = 1 + (int)(Math.random() * 20);
        count++;
        buffer[count] = number;
        System.out.println("Added number: " + number);
        notify();

    }

    synchronized public void output() throws InterruptedException {
        while (count == -1){
            System.out.println("Inside output loop");
            wait();
        }

        System.out.println("Removed Number: " + buffer[count]);
        count--;
        notify();

    }
}


public class ProducerConsumerWithSharedResources {
    // Run the example and print its result.
    public static void main(String[] args) throws InterruptedException {

        ProducerConsumer pc = new ProducerConsumer();

        Thread producer = new Thread(() -> {
            // Try each value in the chosen range.
            for(int i = 0; i < 500; i++){
                // Run this work while handling possible errors.
                try {
                    pc.input();
                // Handle the error and show what went wrong.
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 500; i++){
                try {
                    pc.output();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        // Read input from the keyboard.
        Scanner sc = new Scanner(System.in);

    }
}