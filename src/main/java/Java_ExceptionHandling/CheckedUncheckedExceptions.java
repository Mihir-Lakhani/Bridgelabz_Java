/*
Problem: Show how the checked unchecked exceptions case works in Java.
*/

package Java_ExceptionHandling;

import java.io.IOException;

public class CheckedUncheckedExceptions {

    static int processData(String text) throws IOException {
        if (text == null || text.isEmpty()) {
            throw new IOException("Input data is missing");
        }
        int number = Integer.parseInt(text);
        return 100 / number;
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        String[] inputs = {"5", "0", "hello", ""};

        // Visit each input in inputs.
        for (String input : inputs) {
            // Run this work while handling possible errors.
            try {
                System.out.println(input + " -> " + processData(input));
            // Handle the error and show what went wrong.
            } catch (IOException e) {
                System.out.println("Checked exception: " + e.getMessage());
            } catch (NumberFormatException | ArithmeticException e) {
                System.out.println("Unchecked exception: " + e.getMessage());
            }
        }
    }
}
