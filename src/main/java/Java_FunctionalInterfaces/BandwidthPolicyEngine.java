/*
 * Problem: Check if data usage is below the allowed limit.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class BandwidthPolicyEngine {
    @FunctionalInterface
    interface Rule { boolean check(int usage); }
    public static void main(String[] args) {
        Rule rule = usage -> usage <= 100;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(75));
    }
}
