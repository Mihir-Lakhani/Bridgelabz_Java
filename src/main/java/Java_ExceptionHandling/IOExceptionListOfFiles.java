/*
Problem: Show how the ioexception list of files case works in Java.
*/

package Java_ExceptionHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class IOExceptionListOfFiles {

    static void processFiles(List<String> filePaths) {
        // Visit each file path in file paths.
        for (String filePath : filePaths) {
            System.out.println("Reading file: " + filePath);
            // Run this work while handling possible errors.
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                // Repeat until the stopping condition is reached.
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            // Handle the error and show what went wrong.
            } catch (IOException e) {
                System.out.println("Could not read " + filePath + ": " + e.getMessage());
            }
            System.out.println();
        }
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        String folder = "src/main/java/Java_ExceptionHandling/";
        processFiles(List.of(folder + "data1.txt", folder + "data2.txt"));
    }
}
