/*
 * Problem: Check if a patient is old enough to book an appointment.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class AppointmentEligibilityEngine {
    @FunctionalInterface
    interface Rule { boolean check(int age); }
    public static void main(String[] args) {
        Rule rule = age -> age >= 18;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(21));
    }
}
