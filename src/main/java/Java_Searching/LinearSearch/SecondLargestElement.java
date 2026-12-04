/*
 * Problem: Find the second largest distinct number.
 * Use a small sample input and print the answer.
 */
package Java_Searching.LinearSearch;


public class SecondLargestElement {
    public static void main(String[] args) {
        int[] values = {4, 9, 2, 9, 7};
        Integer largest = null, second = null;
        // Keep the two largest distinct values seen so far.
        for (int value : values) {
            if (largest == null || value > largest) { second = largest; largest = value; }
            else if (value != largest && (second == null || value > second)) { second = value; }
        }
        System.out.println("Second largest: " + second);
    }
}
