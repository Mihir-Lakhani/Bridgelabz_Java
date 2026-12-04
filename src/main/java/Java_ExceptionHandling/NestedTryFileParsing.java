/*
Problem: Show how nested try file parsing works with exception handling.
*/

package Java_ExceptionHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class NestedTryFileParsing {

    static void readNumbers(String filePath) {
        // Run this work while handling possible errors.
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Repeat until the stopping condition is reached.
            while ((line = reader.readLine()) != null) {
                try {
                    int number = Integer.parseInt(line);
                    System.out.println("Number: " + number);
                // Handle the error and show what went wrong.
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid number: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read the file: " + e.getMessage());
        }
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        readNumbers("src/main/java/Java_ExceptionHandling/numbers.txt");
    }
}
