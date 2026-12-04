/*
 * Problem: Use inheritance to represent an online order.
 * Make the objects and show the result in the console.
 */
package Java_Inheritance.AssisstedProblems;

public class OnlineRetailManagement {
    static class Order {
        String name;
        Order(String name) { this.name = name; }
        void show() { System.out.println("Name: " + name); }
    }

    static class OnlineOrder extends Order {
        OnlineOrder(String name) { super(name); }
        void showDetails() {
            // Reuse the name stored by the parent class.
            show();
            System.out.println("Type: OnlineOrder");
        }
    }

    public static void main(String[] args) {
        // A child object can use the parent constructor and method.
        OnlineOrder item = new OnlineOrder("Book");
        item.showDetails();
    }
}
