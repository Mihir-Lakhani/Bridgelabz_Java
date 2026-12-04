/*
Problem: Write a Java program for console input example.
*/

package Java_BufferedReaderFileReaderInputStreamReader.BufferedReader;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;


public class ConsoleInputExample {
    // Run the example and print its result.
    public static void main(String[] args) {

        // Run this work while handling possible errors.
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
            System.out.println("Enter your name: ");
            String name = br.readLine();
            System.out.println(name);
        }catch (IOException e){
            e.printStackTrace();
        }

    }
}