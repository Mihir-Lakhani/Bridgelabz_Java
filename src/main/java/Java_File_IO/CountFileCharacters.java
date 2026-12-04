package Java_File_IO;

import java.io.FileReader;
import java.io.IOException;

/*
 * Problem: Count all characters in sample.txt.
 * Include spaces and line breaks in the total.
 */
public class CountFileCharacters {
    public static void main(String[] args) throws IOException {
        int count = 0;

        // Each successful read call returns one character.
        try (FileReader reader = new FileReader("sample.txt")) {
            while (reader.read() != -1) {
                count++;
            }
        }
        System.out.println("Characters: " + count);
    }
}
