/*
 * Problem: Read a file one line at a time without loading every line into a list.
 * Print the result for a small example.
 */
package Java_Complexity;

import java.io.BufferedReader;
import java.io.StringReader;

public class LargeFileReadingEfficiency {
    public static void main(String[] args) throws Exception {
        String sample = "first line\nsecond line\nthird line";
        int count = 0;
        // BufferedReader uses the same line-by-line approach for large files.
        try (BufferedReader reader = new BufferedReader(new StringReader(sample))) {
            while (reader.readLine() != null) { count++; }
        }
        // Only the current line is needed while counting.
        System.out.println("Lines read: " + count);
    }
}
