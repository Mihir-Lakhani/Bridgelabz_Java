/*
Problem: Find the length of a string without using its length method.
Input: Values entered by the user.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package Java_Strings.Level_2;

import java.util.Scanner;

public class ReturnTheLength {
    // Run the example and print its result.
    public static void main(String[] args) {

        // Read input from the keyboard.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the text: ");
        String text = sc.next();

        int length = FindTheLength(text);
        int lengthUsingBuiltIn = text.length();

        System.out.printf("The length using the exception method: %s\n", length);
        System.out.printf("The length using the Built-In method: %s", lengthUsingBuiltIn);

    }

    public static int FindTheLength(String text){
        int index = 0;
        // Repeat until the stopping condition is reached.
        while(true){
            try{
                text.charAt(index);

                index++;

            }catch(StringIndexOutOfBoundsException e){
                System.out.printf("StringIndexOutOfBoundsException => %s\n", e.getMessage());
                break;
            }
        }
        return index;
    }
}