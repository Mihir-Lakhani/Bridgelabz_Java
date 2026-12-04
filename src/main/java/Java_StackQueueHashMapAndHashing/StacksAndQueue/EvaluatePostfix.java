/*
 * Problem: Evaluate a postfix expression containing single-digit numbers.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.StacksAndQueue;

import java.util.Stack;

public class EvaluatePostfix {
    public static void main(String[] args) {
        String expression = "23+4*";
        Stack<Integer> stack = new Stack<>();
        for (char ch : expression.toCharArray()) {
            if (Character.isDigit(ch)) { stack.push(ch - '0'); }
            else {
                // The second number was placed on the stack last.
                int right = stack.pop(), left = stack.pop();
                if (ch == '+') { stack.push(left + right); }
                else if (ch == '-') { stack.push(left - right); }
                else if (ch == '*') { stack.push(left * right); }
                else if (ch == '/') { stack.push(left / right); }
            }
        }
        System.out.println(stack.pop());
    }
}
