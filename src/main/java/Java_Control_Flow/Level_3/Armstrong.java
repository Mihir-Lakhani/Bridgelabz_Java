/*
 A program to check if a number is Armstrong or not
 */

package Java_Control_Flow.Level_3;
import java.util.Scanner;

public class Armstrong {
    // Run the example and print its result.
    public static void main(String[] args){

        // Read input from the keyboard.
        Scanner sc = new Scanner(System.in); //Initialize the Scanner as sc

        System.out.println("Enter any number to check: ");
        int ognum = sc.nextInt();
        int num =  ognum;
        int sum = 0;

        // Repeat until the stopping condition is reached.
        while(num!=0){
            int remainder = num%10;
            num /= 10;
            sum += (int) Math.pow(remainder, 3);
        }

        System.out.printf("Is the number %d Armstrong? %s", ognum, (ognum == sum)? "Yes":"No");
    }
}
