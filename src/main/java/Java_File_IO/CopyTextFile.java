package Java_File_IO;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*
 * Problem: Copy the contents of sample.txt into copy.txt.
 * Read and write one character at a time.
 */
public class CopyTextFile {
    public static void main(String[] args) throws IOException {
        // Read each character and write it to the new file.
        try (FileReader reader = new FileReader("sample.txt");
             FileWriter writer = new FileWriter("copy.txt")) {
            int character;
            while ((character = reader.read()) != -1) {
                writer.write(character);
            }
        }
        System.out.println("File copied to copy.txt");
    }
}
