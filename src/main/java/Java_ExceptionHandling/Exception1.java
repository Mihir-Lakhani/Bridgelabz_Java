/*
Problem: Show how the exception1 case works in Java.
*/

package Java_ExceptionHandling;

public class Exception1 {
    // Run the example and print its result.
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        // Run this work while handling possible errors.
        try {
            System.out.println(numbers[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("That position does not exist in the array.");
        } finally {
            System.out.println("Program finished.");
        }
    }
}
