/*
 * Problem: Use single inheritance with Device and Phone.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.SingleInheritance;

public class DeviceAndPhone {
    static class Device { String name; Device(String name) { this.name = name; } }
    static class Phone extends Device {
        Phone(String name) { super(name); }
        void show() { System.out.println(name + ": Phone"); }
    }
    public static void main(String[] args) {
        // The child object uses the field from its parent.
        Phone item = new Phone("Smartphone");
        item.show();
    }
}
