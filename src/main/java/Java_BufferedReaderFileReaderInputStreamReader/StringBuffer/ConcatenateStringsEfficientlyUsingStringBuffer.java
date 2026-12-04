/*
Problem: Write a Java program for concatenate strings efficiently using string buffer.
*/

package Java_BufferedReaderFileReaderInputStreamReader.StringBuffer;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class ConcatenateStringsEfficientlyUsingStringBuffer {
    // Run the example and print its result.
    public static void main(String[] args) {


        String[] arr = {"Mihir", "Shrey", "Rishika"};
        StringBuffer newString = new StringBuffer("");

        // Go through the items one at a time.
        for (int i = 0; i< arr.length; i++){
            newString.append(arr[i]);
            newString.append(" ");
        }

        System.out.println(newString);
    }
}