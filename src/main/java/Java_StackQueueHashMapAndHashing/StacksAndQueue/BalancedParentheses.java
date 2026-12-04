/*
 * Problem: Check whether brackets are balanced.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.StacksAndQueue;

import java.util.Stack;

public class BalancedParentheses {
    public static void main(String[] args) {
        String text = "({[]})";
        Stack<Character> stack = new Stack<>();
        boolean balanced = true;
        for (char ch : text.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') { stack.push(ch); }
            else {
                if (stack.isEmpty()) { balanced = false; break; }
                char open = stack.pop();
                // Each closing bracket must match the latest opening bracket.
                if ((ch == ')' && open != '(') || (ch == '}' && open != '{') || (ch == ']' && open != '[')) { balanced = false; break; }
            }
        }
        System.out.println(balanced && stack.isEmpty());
    }
}
