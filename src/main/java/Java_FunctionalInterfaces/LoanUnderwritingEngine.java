/*
 * Problem: Check the minimum income for a sample loan.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class LoanUnderwritingEngine {
    @FunctionalInterface
    interface Rule { boolean check(int income); }
    public static void main(String[] args) {
        Rule rule = income -> income >= 30000;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(45000));
    }
}
