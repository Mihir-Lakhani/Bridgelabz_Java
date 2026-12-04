/*
Problem: Write a Java program for longest consecutive sequence.
*/

package Java_StackQueueHashMapAndHashing.HashMapAndHashing;

import java.util.*;

public class LongestConsecutiveSequence {

    // Find the length of sequence.
    static int findTheLengthOfSequence(int[] arr){

        HashMap<Integer, Boolean> values = new HashMap<>();

        // Visit each num in arr.
        for(int num: arr){
            values.put(num, true);
        }

        int n = 0;
        int m = 0;

        // Go through the items one at a time.
        for(int i = 0; i < arr.length; i++){
            int num = arr[i];
            n=1;
            if (values.get(num-1) == null){

                // Repeat until the stopping condition is reached.
                while (values.get(num + 1) != null){
                    num++;
                    n++;
                }
            }
            m = Math.max(n, m);
        }
        return m;
    }


    // Run the example and print its result.
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2, 6, 5 };

        int length = findTheLengthOfSequence(arr);

        System.out.println("Longest consecutive sequence length: " + length);
        // Expected: 4
    }
}