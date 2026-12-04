/*
 * Problem: Calculate factorial using a loop and recursion.
 * Print the result for a small example.
 */
package Java_Complexity;


public class RecursionVsIterationFactorial {
    static int recursive(int number) {
        if (number <= 1) { return 1; }
        return number * recursive(number - 1);
    }
    static int iterative(int number) {
        int answer = 1;
        // The loop avoids adding a new call for every number.
        for (int i = 2; i <= number; i++) { answer *= i; }
        return answer;
    }
    public static void main(String[] args) {
        System.out.println("Recursive: " + recursive(5));
        System.out.println("Iterative: " + iterative(5));
    }
}
