/*
A program to find the factorial of a positive integer using while loop.
 */

package Java_Control_Flow.Level_1;
import java.util.Scanner;

public class FactorialWhile {
    // Run the example and print its result.
    public static void main(String[] args){

        // Read input from the keyboard.
        Scanner sc = new Scanner(System.in); //Initialize scanner as sc

        System.out.println("Enter the number: ");
        int number = sc.nextInt(); //Taking input

        //Check if the number is positive
        if(number > 0){

            long factorial = 1;
            int counter = 1;

            //Calculate factorial using while loop
            while(counter <= number){

                factorial = factorial * counter;

                counter++;
            }

            System.out.printf("The factorial of %d is %d", number, factorial);

        }else{
            System.out.println("Please enter a positive integer");
        }
    }
}