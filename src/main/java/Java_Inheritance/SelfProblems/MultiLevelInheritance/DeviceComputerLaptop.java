/*
 * Problem: Use multilevel inheritance with Device, Computer, and Laptop.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.MultiLevelInheritance;

public class DeviceComputerLaptop {
    static class Device { String name; Device(String name) { this.name = name; } }
    static class Computer extends Device {
        Computer(String name) { super(name); }
        void showName() { System.out.println("Name: " + name); }
    }
    static class Laptop extends Computer {
        Laptop(String name) { super(name); }
        void show() { showName(); System.out.println("Type: Laptop"); }
    }
    public static void main(String[] args) {
        // The last child can use methods from both classes above it.
        Laptop item = new Laptop("Notebook");
        item.show();
    }
}
