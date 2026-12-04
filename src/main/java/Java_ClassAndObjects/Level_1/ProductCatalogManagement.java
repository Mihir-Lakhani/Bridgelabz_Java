/*
 * Problem: Store product details and calculate the cost of three items.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_1;

public class ProductCatalogManagement {
    static class Product {
        private String name;
        private int unitPrice;

        Product(String name, int unitPrice) {
            this.name = name;
            this.unitPrice = unitPrice;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("unit price: " + unitPrice * 3);
        }
    }

    public static void main(String[] args) {
        // Make one sample product object.
        Product item = new Product("Notebook", 80);
        item.showDetails();
    }
}
