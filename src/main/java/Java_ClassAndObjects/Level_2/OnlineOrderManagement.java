/*
 * Problem: Create an online order and calculate the price of two units.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_2;

public class OnlineOrderManagement {
    static class Order {
        private String name;
        private int unitPrice;

        Order(String name, int unitPrice) {
            this.name = name;
            this.unitPrice = unitPrice;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("unit price: " + unitPrice * 2);
        }
    }

    public static void main(String[] args) {
        // Make one sample order object.
        Order item = new Order("Headphones", 900);
        item.showDetails();
    }
}
