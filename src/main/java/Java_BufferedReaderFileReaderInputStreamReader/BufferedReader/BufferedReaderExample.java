/*
Problem: Write a Java program for buffered reader example.
*/

package Java_BufferedReaderFileReaderInputStreamReader.BufferedReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderExample {
    public static void main(String[] args) {

        String filePath =
                "src/main/java/Java_BufferedReaderFileReaderInputStreamReader/BFRDExampleFile.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;
            while ((line = br.readLine()) != null){
                System.out.println(line);
            }
        }catch (IOException e){
            e.printStackTrace();
        }

    }
}