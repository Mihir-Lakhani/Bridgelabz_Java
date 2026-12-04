package Java_File_IO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/*
 * Problem: Count how many lines are present in sample.txt.
 * Print the total number of lines.
 */
public class CountFileLines {
    public static void main(String[] args) throws IOException {
        int count = 0;

        // Every successful readLine call gives us one line.
        try (BufferedReader reader = new BufferedReader(new FileReader("sample.txt"))) {
            while (reader.readLine() != null) {
                count++;
            }
        }
        System.out.println("Lines: " + count);
    }
}
