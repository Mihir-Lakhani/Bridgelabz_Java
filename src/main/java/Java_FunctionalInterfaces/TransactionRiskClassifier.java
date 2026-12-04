/*
 * Problem: Flag a large transaction for review.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class TransactionRiskClassifier {
    @FunctionalInterface
    interface Rule { boolean check(int amount); }
    public static void main(String[] args) {
        Rule rule = amount -> amount >= 10000;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(12000));
    }
}
