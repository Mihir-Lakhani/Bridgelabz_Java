/*
Problem: Write a Java program for buffered reader example.
*/

package Java_BufferedReaderFileReaderInputStreamReader.BufferedReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderExample {
    // Run the example and print its result.
    public static void main(String[] args) {

        String filePath =
                "src/main/java/Java_BufferedReaderFileReaderInputStreamReader/BFRDExampleFile.txt";

        // Run this work while handling possible errors.
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;
            // Repeat until the stopping condition is reached.
            while ((line = br.readLine()) != null){
                System.out.println(line);
            }
        }catch (IOException e){
            e.printStackTrace();
        }

    }
}