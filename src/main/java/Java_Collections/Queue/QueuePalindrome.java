/*
 * Problem: Check whether queued characters form a palindrome.
 * Run the example and print the result.
 */
package Java_Collections.Queue;

import java.util.*;

public class QueuePalindrome {
    public static void main(String[] args) {
        Queue<Character> letters = new LinkedList<>(Arrays.asList('m', 'a', 'd', 'a', 'm'));
        StringBuilder word = new StringBuilder();
        // Read the characters in queue order.
        for (char letter : letters) { word.append(letter); }
        System.out.println(word.toString().equals(word.reverse().toString()));
    }
}
