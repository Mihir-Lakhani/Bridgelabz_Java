/*
 * Problem: Check voting eligibility for ages stored in an array.
 * Print the answer for each person.
 */
package Java_Arrays.Level_1;

public class VotingEligibilityArray {
    public static void main(String[] args) {
        int[] ages = {16, 18, 21, 17};
        // Check each age separately.
        for (int age : ages) {
            if (age >= 18) { System.out.println(age + ": Eligible"); }
            else { System.out.println(age + ": Not eligible"); }
        }
    }
}
