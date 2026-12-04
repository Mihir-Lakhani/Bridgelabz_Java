package Java_File_IO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*
 * Problem: Replace Java with Python while copying sample.txt.
 * Save the changed text in updated.txt so the original stays as it is.
 */
public class ReplaceWordInFile {
    public static void main(String[] args) throws IOException {
        // Read each line, replace the word, and write it to the new file.
        try (BufferedReader reader = new BufferedReader(new FileReader("sample.txt"));
             FileWriter writer = new FileWriter("updated.txt")) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line.replace("Java", "Python") + System.lineSeparator());
            }
        }
        System.out.println("Changed text written to updated.txt");
    }
}
