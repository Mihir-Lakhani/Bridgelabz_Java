/*
 * Problem: Keep product quantity private and show the available stock.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.AccessModifiers;

public class ProductInventoryManagement {
    static class InventoryItem {
        private String name;
        private int quantity;

        InventoryItem(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("quantity: " + quantity);
        }
    }

    public static void main(String[] args) {
        // Make one sample inventoryitem object.
        InventoryItem item = new InventoryItem("Pen", 40);
        item.showDetails();
    }
}
