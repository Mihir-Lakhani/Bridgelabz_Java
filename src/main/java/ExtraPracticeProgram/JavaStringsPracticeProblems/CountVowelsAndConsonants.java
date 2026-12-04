/*
Problem: Count vowels and consonants in a string.
Input: Values entered by the user.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package ExtraPracticeProgram.JavaStringsPracticeProblems;

import java.util.Scanner;

public class CountVowelsAndConsonants {


    boolean vowelCheck(char ch){
        char[] vowels = {'A', 'E', 'I', 'O', 'U'};
        // Visit each vowel in vowels.
        for (char vowel : vowels){
            if (ch == vowel){
                return true;
            }
        }
        return false;
    }

    int[] Count(char[] charArray){

        int vowels = 0;
        int consonants = 0;

        // Go through the items one at a time.
        for (int i=0; i<charArray.length; i++){
            if (Character.toUpperCase(charArray[i]) >= 65 && Character.toUpperCase(charArray[i]) <=90){
                if (vowelCheck(Character.toUpperCase(charArray[i]))){
                    vowels++;
                }else{
                    consonants++;
                }

            }
        }
        int[] ans = {vowels, consonants};
        return ans;



    }

    // Run the example and print its result.
    public static void main(String[] args) {

        // Read input from the keyboard.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        CountVowelsAndConsonants obj = new CountVowelsAndConsonants();

        char[] charArray = str.toCharArray();
        int[] ans = obj.Count(charArray);

        System.out.printf("Number of Vowels: %d\n" +
                "Number of Consonants: %d", ans[0], ans[1]);



    }
}