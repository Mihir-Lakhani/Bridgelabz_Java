/*
Problem: Write a Java program for insertion sort employee ids.
*/

package Java_Sorting;

import java.util.Arrays;

public class InsertionSortEmployeeIds {

    static void insertionSort(int[] ids) {
        // Go through the items one at a time.
        for (int i = 1; i < ids.length; i++) {
            int currentId = ids[i];
            int j = i - 1;

            // Repeat until the stopping condition is reached.
            while (j >= 0 && ids[j] > currentId) {
                ids[j + 1] = ids[j];
                j--;
            }

            ids[j + 1] = currentId;
        }
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        int[] ids = {105, 102, 108, 101, 104};

        System.out.println("Before: " + Arrays.toString(ids));
        insertionSort(ids);
        System.out.println("After:  " + Arrays.toString(ids));
    }
}
