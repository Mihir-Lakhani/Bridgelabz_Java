package Java_File_IO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/*
 * Problem: Read a text file one line at a time and print its contents.
 * Use sample.txt created by WriteTextFile.
 */
public class ReadTextFile {
    public static void main(String[] args) throws IOException {
        // BufferedReader lets us read one complete line at a time.
        try (BufferedReader reader = new BufferedReader(new FileReader("sample.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
