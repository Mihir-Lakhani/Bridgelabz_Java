/*
Problem: Show how the ioexception practice case works in Java.
*/

package Java_ExceptionHandling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class IOExceptionPractice {
    // Run the example and print its result.
    public static void main(String[] args) {
        String filepath = "src/main/java/Java_ExceptionHandling/data1.txt";

        // Run this work while handling possible errors.
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            // Repeat until the stopping condition is reached.
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        // Handle the error and show what went wrong.
        } catch (FileNotFoundException e) {
            System.out.println("File not found: data1.txt");
        } catch (IOException e) {
            System.out.println("Could not read the file: " + e.getMessage());
        }
    }
}
