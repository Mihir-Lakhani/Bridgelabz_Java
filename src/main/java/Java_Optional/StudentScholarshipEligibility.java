/*
 * Problem: Check that an optional marks value meets the scholarship rule.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class StudentScholarshipEligibility {
    public static void main(String[] args) {
        Integer marks = 85;
        Optional<Integer> score = Optional.ofNullable(marks);
        // filter keeps the score only when it meets the rule.
        System.out.println(score.filter(value -> value >= 80).isPresent());
    }
}
