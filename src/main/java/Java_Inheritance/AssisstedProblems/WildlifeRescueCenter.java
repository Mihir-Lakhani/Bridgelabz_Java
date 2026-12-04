/*
 * Problem: Use inheritance to record a rescued animal.
 * Make the objects and show the result in the console.
 */
package Java_Inheritance.AssisstedProblems;

public class WildlifeRescueCenter {
    static class WildAnimal {
        String name;
        WildAnimal(String name) { this.name = name; }
        void show() { System.out.println("Name: " + name); }
    }

    static class RescuedAnimal extends WildAnimal {
        RescuedAnimal(String name) { super(name); }
        void showDetails() {
            // Reuse the name stored by the parent class.
            show();
            System.out.println("Type: RescuedAnimal");
        }
    }

    public static void main(String[] args) {
        // A child object can use the parent constructor and method.
        RescuedAnimal item = new RescuedAnimal("Tiger");
        item.showDetails();
    }
}
