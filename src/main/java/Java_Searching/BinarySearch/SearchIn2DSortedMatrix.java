/*
Problem: Write a Java program for search in2 dsorted matrix.
Input: Sample values created in the main method.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package Java_Searching.BinarySearch;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class SearchIn2DSortedMatrix {

    private static int FindInSorted2D(int[][] arr, int target){

        // Handle zero separately.
        if (arr.length == 0){
            return -1;
        }

        int low = 0;
        int high = (arr.length)*(arr[0].length) -1;

        // Repeat until the stopping condition is reached.
        while(low<=high){
            int mid = low + (high - low) / 2;
            if (arr[getRow(arr, mid)][getCol(arr, mid)] == target) {
                return mid;
            }
            if (arr[getRow(arr, mid)][getCol(arr, mid)] > target){
                high = mid-1;
            }else{
                low = mid+1;
            }

        }

        return -1;
    }

    // Return row.
    private static int getRow(int[][] arr, int mid){
        return mid / arr[0].length;
    }
    // Return col.
    private static int getCol(int[][] arr, int mid) {
        return mid % arr[0].length;
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        int[][] arr = {
                {1, 3, 5, 7},
                {10, 11, 16, 20},
                {23, 30, 34, 60}
        };

        System.out.println(FindInSorted2D(arr, 16) ); // true
        System.out.println(FindInSorted2D(arr, 13) ); // false
    }
}