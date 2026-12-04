/*
 * Problem: Flag a flight delayed by at least one hour.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class FlightDisruptionSystem {
    @FunctionalInterface
    interface Rule { boolean check(int minutes); }
    public static void main(String[] args) {
        Rule rule = minutes -> minutes >= 60;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(90));
    }
}
