package Java_File_IO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/*
 * Problem: Check whether sample.txt contains the word Java.
 * Search without caring about uppercase or lowercase letters.
 */
public class SearchWordInFile {
    public static void main(String[] args) throws IOException {
        boolean found = false;

        // Check every line until the word is found.
        try (BufferedReader reader = new BufferedReader(new FileReader("sample.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.toLowerCase().contains("java")) {
                    found = true;
                    break;
                }
            }
        }
        System.out.println("Contains Java: " + found);
    }
}
