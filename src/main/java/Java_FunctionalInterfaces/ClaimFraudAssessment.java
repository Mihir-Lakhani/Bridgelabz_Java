/*
 * Problem: Flag a large insurance claim for manual review.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class ClaimFraudAssessment {
    @FunctionalInterface
    interface Rule { boolean check(int amount); }
    public static void main(String[] args) {
        Rule rule = amount -> amount > 50000;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(60000));
    }
}
