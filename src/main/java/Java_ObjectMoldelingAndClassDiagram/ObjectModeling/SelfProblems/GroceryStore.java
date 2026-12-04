/*
 * Problem: Model a grocery store and the item it sells.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems;

public class GroceryStore {
    static class GroceryItem {
        String name;
        GroceryItem(String name) { this.name = name; }
    }

    static class Store {
        GroceryItem member;
        Store(GroceryItem member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Store contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        GroceryItem first = new GroceryItem("Flour");
        Store second = new Store(first);
        second.show();
    }
}
