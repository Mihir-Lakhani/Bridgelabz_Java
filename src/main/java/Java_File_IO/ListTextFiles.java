package Java_File_IO;

import java.io.File;

/*
 * Problem: List the names of all .txt files in the current folder.
 * Skip directories and files with other extensions.
 */
public class ListTextFiles {
    public static void main(String[] args) {
        File folder = new File(".");
        File[] files = folder.listFiles();

        // listFiles can return null if the folder cannot be read.
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().endsWith(".txt")) {
                    System.out.println(file.getName());
                }
            }
        }
    }
}
