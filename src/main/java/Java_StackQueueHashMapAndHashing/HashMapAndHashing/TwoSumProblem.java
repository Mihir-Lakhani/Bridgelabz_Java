/*
Problem: Write a Java program for two sum problem.
Input: Sample values created in the main method.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package Java_StackQueueHashMapAndHashing.HashMapAndHashing;

import java.util.HashMap;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class TwoSumProblem {

    static ArrayList<ArrayList<Integer>> FindTheIndices(int[] arr, int k){

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

        ArrayList<ArrayList<Integer>> indices = new ArrayList<>(); //[ [ ], [ ] ]

        // Go through the items one at a time.
        for (int i = 0; i < arr.length; i++){
            int partner = k - arr[i];

            if (map.containsKey(partner)){

                for(int j = 0; j < map.get(partner).size(); j++){
                    ArrayList<Integer> nestedIndices = new ArrayList<>();
                    ArrayList<Integer> partnerIndices = map.get(partner);
                    nestedIndices.add(i);
                    nestedIndices.add(partnerIndices.get(j));
                    indices.add(nestedIndices);
                }
            }
            ArrayList<Integer> row =  map.getOrDefault(arr[i], new ArrayList<>());
            row.add(i);
            map.put(arr[i], row);

        }



        return indices;

    }


    // Run the example and print its result.
    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 2, 3, 4, 2, 4, 5};
        int target = 6;

        ArrayList<ArrayList<Integer>> ans = FindTheIndices(arr, target);

        System.out.println(ans);
    }
}