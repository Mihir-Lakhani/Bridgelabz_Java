package Java_File_IO;

import java.io.FileWriter;
import java.io.IOException;

/*
 * Problem: Write a few lines of text into a file named sample.txt.
 * Run this program first to create a file for the other exercises.
 */
public class WriteTextFile {
    public static void main(String[] args) throws IOException {
        // FileWriter creates the file if it does not exist.
        try (FileWriter writer = new FileWriter("sample.txt")) {
            writer.write("Java file handling is useful.\n");
            writer.write("We can read and write files.\n");
        }
        System.out.println("Text written to sample.txt");
    }
}
