/*
Problem: Check whether the entered age allows a person to vote.
Input: Sample values created in the main method.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package Java_Strings.Level_2;

public class VotingCheck {
    static int[] makeAges(int n) {
        int[] ages = new int[n];
        // Try each value in the chosen range.
        for (int i = 0; i < n; i++) {
            ages[i] = 10 + (int) (Math.random() * 90);
        }
        return ages;
    }

    static String[][] checkVote(int[] ages) {
        String[][] data = new String[ages.length][2];

        // Go through the items one at a time.
        for (int i = 0; i < ages.length; i++) {
            data[i][0] = String.valueOf(ages[i]);

            if (ages[i] < 0) data[i][1] = "false";
            else data[i][1] = String.valueOf(ages[i] >= 18);
        }
        return data;
    }

    static void show(String[][] data) {
        System.out.println("Age\tCan Vote");
        for (int i = 0; i < data.length; i++) {
            System.out.println(data[i][0] + "\t" + data[i][1]);
        }
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        int[] ages = makeAges(10);
        show(checkVote(ages));
    }
}