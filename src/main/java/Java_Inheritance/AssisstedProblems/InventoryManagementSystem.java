/*
 * Problem: Use a product subclass to show inventory details.
 * Make the objects and show the result in the console.
 */
package Java_Inheritance.AssisstedProblems;

public class InventoryManagementSystem {
    static class Product {
        String name;
        Product(String name) { this.name = name; }
        void show() { System.out.println("Name: " + name); }
    }

    static class FoodProduct extends Product {
        FoodProduct(String name) { super(name); }
        void showDetails() {
            // Reuse the name stored by the parent class.
            show();
            System.out.println("Type: FoodProduct");
        }
    }

    public static void main(String[] args) {
        // A child object can use the parent constructor and method.
        FoodProduct item = new FoodProduct("Rice");
        item.showDetails();
    }
}
