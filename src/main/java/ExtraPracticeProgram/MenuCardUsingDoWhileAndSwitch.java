/*
Problem: Show a menu repeatedly and perform the option chosen by the user.
Input: Values entered by the user.
Work: Choose a case and run its steps.
Result: The answer is printed in the console.
*/

package ExtraPracticeProgram;

import java.util.Arrays;
import java.util.Scanner;

public class MenuCardUsingDoWhileAndSwitch {
    // Run the example and print its result.
    public static void main(String[] args) {

        // Read input from the keyboard.
        Scanner sc = new Scanner(System.in);
        int count = 0;
        String[] cart = new String[count];
        int id;
        do{
            System.out.println("This is the menu card, enter item number to add the item in the cart");
            System.out.println("1. Pizza");
            System.out.println("2. Burger");
            System.out.println("3. Sandwich");
            System.out.println("0. End");
            id = sc.nextInt();

            // Choose the matching operation for the input.
            switch (id){
                case 1:
                    System.out.println("Added Pizza");
                    count++;
                    cart = Arrays.copyOf(cart, count);
                    cart[count-1] = "Pizzza";
                    break;
                case 2:
                    System.out.println("Added Burger");
                    count++;
                    cart = Arrays.copyOf(cart, count);
                    cart[count-1] = "Burger";
                    break;
                case 3:
                    System.out.println("Added Sandwich");
                    count++;
                    cart = Arrays.copyOf(cart, count);
                    cart[count-1] = "Sandwich";
                    break;
                case 0:
                    System.out.println("Moving to Cart");
                    break;
                default:
                    System.out.println("Enter correct value");
                    break;
            }

        }while(id!=0);

        System.out.println("YOUR CART");
        System.out.printf("%s", Arrays.toString(cart));

    }
}