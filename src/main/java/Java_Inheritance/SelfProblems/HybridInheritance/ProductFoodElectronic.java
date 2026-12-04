/*
 * Problem: Combine a Product parent class and an interface for two child types.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HybridInheritance;

public class ProductFoodElectronic {
    interface Describable { void describe(); }
    static class Product { String group; Product(String group) { this.group = group; } }
    static class Food extends Product implements Describable {
        Food(String group) { super(group); }
        public void describe() { System.out.println(group + ": Food"); }
    }
    static class Electronic extends Product implements Describable {
        Electronic(String group) { super(group); }
        public void describe() { System.out.println(group + ": Electronic"); }
    }
    public static void main(String[] args) {
        // Each child inherits a field and follows the interface.
        Describable first = new Food("Store");
        Describable second = new Electronic("Store");
        first.describe(); second.describe();
    }
}
