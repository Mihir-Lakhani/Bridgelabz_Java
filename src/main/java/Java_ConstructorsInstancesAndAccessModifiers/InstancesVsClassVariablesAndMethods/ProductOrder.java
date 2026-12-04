/*
 * Problem: Show order details and count the order objects.
 * Create the object, then print its details and the object count.
 */
package Java_ConstructorsInstancesAndAccessModifiers.InstancesVsClassVariablesAndMethods;

public class ProductOrder {
    static class Order {
        private String name;
        private int quantity;
        private static int count = 0;

        Order(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
            count++;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("quantity: " + quantity);
            System.out.println("Objects created: " + count);
        }
    }

    public static void main(String[] args) {
        // Make one sample order object.
        Order item = new Order("Book", 2);
        item.showDetails();
    }
}
