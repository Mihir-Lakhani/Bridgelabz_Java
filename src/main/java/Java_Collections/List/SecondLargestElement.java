/*
 * Problem: Find the second largest distinct value in a list.
 * Run the example and print the result.
 */
package Java_Collections.List;

import java.util.*;

public class SecondLargestElement {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 9, 2, 9, 7);
        int largest = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        // Ignore another copy of the largest value.
        for (int number : numbers) {
            if (number > largest) { second = largest; largest = number; }
            else if (number < largest && number > second) { second = number; }
        }
        System.out.println(second);
    }
}
