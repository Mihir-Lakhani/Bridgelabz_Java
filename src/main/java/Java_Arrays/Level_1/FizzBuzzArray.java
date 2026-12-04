/*
 * Problem: Store FizzBuzz results for numbers 1 to 15 in an array.
 * Print each value after filling the array.
 */
package Java_Arrays.Level_1;

public class FizzBuzzArray {
    public static void main(String[] args) {
        String[] results = new String[15];
        // Fill one array position for every number.
        for (int number = 1; number <= 15; number++) {
            if (number % 15 == 0) { results[number - 1] = "FizzBuzz"; }
            else if (number % 3 == 0) { results[number - 1] = "Fizz"; }
            else if (number % 5 == 0) { results[number - 1] = "Buzz"; }
            else { results[number - 1] = String.valueOf(number); }
        }
        // Read the finished array in order.
        for (String result : results) { System.out.println(result); }
    }
}
