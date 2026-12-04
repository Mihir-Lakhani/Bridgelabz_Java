/*
Problem: Write a Java program for reverse astring.
Input: Sample values created in the main method.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package Java_BufferedReaderFileReaderInputStreamReader.StringBuilder;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.io.InputStreamReader;
import java.io.IOException;


public class ReverseAString {
    // Run the example and print its result.
    public static void main(String[] args) throws IOException {

        InputStreamReader isr = new InputStreamReader(System.in);
        StringBuilder text = new StringBuilder();
        StringBuilder reversed = new StringBuilder();


        int value;
        // Repeat until the stopping condition is reached.
        while ((value = isr.read()) != -1 && value != '\n'){
            text.append((char)value);
            reversed.insert(0, (char) value);
        }

        System.out.println(text);
        System.out.println(reversed);
        System.out.println(text.reverse());


    }
}