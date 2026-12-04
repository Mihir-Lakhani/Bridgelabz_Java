package Java_File_IO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/*
 * Problem: Count all words in sample.txt.
 * Ignore blank lines while counting.
 */
public class CountFileWords {
    public static void main(String[] args) throws IOException {
        int count = 0;

        // Split each nonblank line at its spaces.
        try (BufferedReader reader = new BufferedReader(new FileReader("sample.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    count += line.split("\\s+").length;
                }
            }
        }
        System.out.println("Words: " + count);
    }
}
