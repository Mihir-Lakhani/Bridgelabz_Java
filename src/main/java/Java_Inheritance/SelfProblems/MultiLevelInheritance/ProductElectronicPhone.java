/*
 * Problem: Use multilevel inheritance with Product, ElectronicProduct, and Phone.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.MultiLevelInheritance;

public class ProductElectronicPhone {
    static class Product { String name; Product(String name) { this.name = name; } }
    static class ElectronicProduct extends Product {
        ElectronicProduct(String name) { super(name); }
        void showName() { System.out.println("Name: " + name); }
    }
    static class Phone extends ElectronicProduct {
        Phone(String name) { super(name); }
        void show() { showName(); System.out.println("Type: Phone"); }
    }
    public static void main(String[] args) {
        // The last child can use methods from both classes above it.
        Phone item = new Phone("Mobile");
        item.show();
    }
}
