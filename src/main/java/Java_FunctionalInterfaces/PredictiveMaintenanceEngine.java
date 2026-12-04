/*
 * Problem: Check whether a machine is due for service.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class PredictiveMaintenanceEngine {
    @FunctionalInterface
    interface Rule { boolean check(int hours); }
    public static void main(String[] args) {
        Rule rule = hours -> hours >= 1000;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(1200));
    }
}
