/*
 * Problem: Compare recursive and iterative Fibonacci calculations.
 * Print the result for a small example.
 */
package Java_Complexity;


public class RecursiveVsIterative {
    static int recursive(int n) {
        if (n <= 1) { return n; }
        return recursive(n - 1) + recursive(n - 2);
    }
    static int iterative(int n) {
        int previous = 0, current = 1;
        // Keep only the last two values.
        for (int i = 2; i <= n; i++) {
            int next = previous + current;
            previous = current; current = next;
        }
        return n == 0 ? 0 : current;
    }
    public static void main(String[] args) {
        System.out.println(recursive(8));
        System.out.println(iterative(8));
    }
}
