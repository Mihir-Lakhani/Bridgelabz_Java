/*
 * Problem: Create a grocery item and calculate the price of two kilograms.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_1;

public class GroceryItemDetails {
    static class GroceryItem {
        private String name;
        private int pricePerKg;

        GroceryItem(String name, int pricePerKg) {
            this.name = name;
            this.pricePerKg = pricePerKg;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("price per kg: " + pricePerKg * 2);
        }
    }

    public static void main(String[] args) {
        // Make one sample groceryitem object.
        GroceryItem item = new GroceryItem("Rice", 60);
        item.showDetails();
    }
}
