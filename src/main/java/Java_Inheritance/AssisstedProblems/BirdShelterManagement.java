/*
 * Problem: Show a bird and a parrot using inheritance.
 * Make the objects and show the result in the console.
 */
package Java_Inheritance.AssisstedProblems;

public class BirdShelterManagement {
    static class Bird {
        String name;
        Bird(String name) { this.name = name; }
        void show() { System.out.println("Name: " + name); }
    }

    static class Parrot extends Bird {
        Parrot(String name) { super(name); }
        void showDetails() {
            // Reuse the name stored by the parent class.
            show();
            System.out.println("Type: Parrot");
        }
    }

    public static void main(String[] args) {
        // A child object can use the parent constructor and method.
        Parrot item = new Parrot("Parrot");
        item.showDetails();
    }
}
