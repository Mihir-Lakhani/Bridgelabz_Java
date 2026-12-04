/*
 * Problem: Search for a value in a two dimensional array.
 * Use a small sample input and print the answer.
 */
package Java_Searching.LinearSearch;


public class SearchIn2DArray {
    public static void main(String[] args) {
        int[][] grid = {{1, 3}, {5, 7}};
        int target = 5;
        // Check each row and column.
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] == target) {
                    System.out.println("Found at " + row + ", " + col);
                    return;
                }
            }
        }
        System.out.println("Not found");
    }
}
