/*
 * Problem: Check whether a product qualifies for a discount.
 * Use a functional interface and a lambda for the rule.
 */
package Java_FunctionalInterfaces;

public class ProductDiscountEngine {
    @FunctionalInterface
    interface Rule { boolean check(int price); }
    public static void main(String[] args) {
        Rule rule = price -> price >= 1000;
        // The lambda supplies the single method's behavior.
        System.out.println(rule.check(1500));
    }
}
