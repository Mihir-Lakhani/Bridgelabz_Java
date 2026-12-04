package Java_File_IO;

import java.io.FileWriter;
import java.io.IOException;

/*
 * Problem: Add one more line to an existing text file.
 * Keep the lines that are already present in sample.txt.
 */
public class AppendTextFile {
    public static void main(String[] args) throws IOException {
        // The true argument opens the file in append mode.
        try (FileWriter writer = new FileWriter("sample.txt", true)) {
            writer.write("This line was added later.\n");
        }
        System.out.println("One line added to sample.txt");
    }
}
