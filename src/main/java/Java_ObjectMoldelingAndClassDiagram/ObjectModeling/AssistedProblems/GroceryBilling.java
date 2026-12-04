/*
 * Problem: Add grocery items to a bill and show its total.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.AssistedProblems;

public class GroceryBilling {
    static class GroceryItem {
        String name;
        GroceryItem(String name) { this.name = name; }
    }

    static class GroceryBill {
        GroceryItem member;
        GroceryBill(GroceryItem member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("GroceryBill contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        GroceryItem first = new GroceryItem("Rice");
        GroceryBill second = new GroceryBill(first);
        second.show();
    }
}
