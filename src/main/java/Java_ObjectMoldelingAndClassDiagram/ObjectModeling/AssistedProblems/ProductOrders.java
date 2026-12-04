/*
 * Problem: Connect a product with an order.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.AssistedProblems;

public class ProductOrders {
    static class Product {
        String name;
        Product(String name) { this.name = name; }
    }

    static class Order {
        Product member;
        Order(Product member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Order contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Product first = new Product("Notebook");
        Order second = new Order(first);
        second.show();
    }
}
