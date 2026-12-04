/*
Problem: Remove extra spaces from the start and end of a string.
Input: Values entered by the user.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

import java.util.Scanner;

public class MyTrim {
    static int[] trimPoints(String text) {
        int start = 0;
        int end = text.length();

        // Repeat until the stopping condition is reached.
        while (start < end && text.charAt(start) == ' ') start++;
        while (end > start && text.charAt(end - 1) == ' ') end--;

        return new int[]{start, end};
    }

    static String makeSub(String text, int start, int end) {
        String ans = "";
        // Try each value in the chosen range.
        for (int i = start; i < end; i++) {
            ans += text.charAt(i);
        }
        return ans;
    }

    static boolean same(String a, String b) {
        if (a.length() != b.length()) return false;
        // Go through the items one at a time.
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) return false;
        }
        return true;
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text with spaces: ");
        String text = sc.nextLine();

        int[] p = trimPoints(text);
        String myResult = makeSub(text, p[0], p[1]);
        String builtInResult = text.trim();

        System.out.println("My result: " + myResult);
        System.out.println("Built-in result: " + builtInResult);
        System.out.println("Both are same: " +
                same(myResult, builtInResult));
        sc.close();
    }
}