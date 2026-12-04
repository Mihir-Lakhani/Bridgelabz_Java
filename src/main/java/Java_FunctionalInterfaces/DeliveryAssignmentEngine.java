/*
 * Problem: Check whether an order is within delivery range.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class DeliveryAssignmentEngine {
    @FunctionalInterface
    interface Rule { boolean check(int distance); }
    public static void main(String[] args) {
        Rule rule = distance -> distance <= 10;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(7));
    }
}
