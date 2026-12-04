/*
Problem: Write a Java program for merge sort book prices.
Input: Sample values created in the main method.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package Java_Sorting;

import java.util.Arrays;

public class MergeSortBookPrices {
    static void mergeSort(int[] arr) {
        if (arr.length < 2) return;

        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        mergeSort(left);
        mergeSort(right);

        int i = 0, j = 0, k = 0;

        // Repeat until the stopping condition is reached.
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

        while (i < left.length) arr[k++] = left[i++];
        while (j < right.length) arr[k++] = right[j++];
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3};

        mergeSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}