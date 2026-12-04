/*
 * Problem: Filter even numbers with a stream.
 * Run the example and print the result.
 */
package Java_Streams;

import java.util.*;

public class StreamFilterDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
        // Keep only numbers divisible by two.
        numbers.stream().filter(number -> number % 2 == 0).forEach(number -> System.out.println(number));
    }
}
