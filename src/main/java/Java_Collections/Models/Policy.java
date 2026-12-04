/*
Problem: Store insurance policy details for the collection exercises.
Input: Values passed to a constructor or method.
Work: Store the data and provide methods to use it.
Result: Other classes can read or use the result.
*/

package Java_Collections.Models;

import java.time.LocalDate;

public class Policy {
    // Keep one policy number and its details together.
    public final String number;
    public final String holder;
    public final LocalDate expiry;
    public final String coverage;
    public final long premium;

    public Policy(String number, String holder, LocalDate expiry, String coverage, long premium) {
        this.number = number;
        this.holder = holder;
        this.expiry = expiry;
        this.coverage = coverage;
        this.premium = premium;
    }

    @Override
    // Two policies are equal when their policy numbers match.
    public boolean equals(Object obj) {
        return obj instanceof Policy && number.equals(((Policy) obj).number);
    }

    @Override
    // Use the same number when placing a policy in a hash collection.
    public int hashCode() { return number.hashCode(); }

    @Override
    public String toString() {
        return number + " | " + holder + " | " + expiry + " | " + coverage
                + " | Premium: " + premium;
    }
}
