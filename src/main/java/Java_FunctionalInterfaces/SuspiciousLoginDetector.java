/*
 * Problem: Flag too many failed login attempts.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class SuspiciousLoginDetector {
    @FunctionalInterface
    interface Rule { boolean check(int attempts); }
    public static void main(String[] args) {
        Rule rule = attempts -> attempts >= 3;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(4));
    }
}
