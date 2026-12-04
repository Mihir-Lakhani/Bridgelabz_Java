/*
 * Problem: Combine a Device parent class and an interface for two child types.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HybridInheritance;

public class DevicePhoneLaptop {
    interface Describable { void describe(); }
    static class Device { String group; Device(String group) { this.group = group; } }
    static class Phone extends Device implements Describable {
        Phone(String group) { super(group); }
        public void describe() { System.out.println(group + ": Phone"); }
    }
    static class Laptop extends Device implements Describable {
        Laptop(String group) { super(group); }
        public void describe() { System.out.println(group + ": Laptop"); }
    }
    public static void main(String[] args) {
        // Each child inherits a field and follows the interface.
        Describable first = new Phone("Technology");
        Describable second = new Laptop("Technology");
        first.describe(); second.describe();
    }
}
