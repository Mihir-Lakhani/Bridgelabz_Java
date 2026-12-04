/*
 * Problem: Add an animal to a shelter using inheritance.
 * Make the objects and show the result in the console.
 */
package Java_Inheritance.AssisstedProblems;

public class AnimalShelterManagement {
    static class Animal {
        String name;
        Animal(String name) { this.name = name; }
        void show() { System.out.println("Name: " + name); }
    }

    static class ShelterDog extends Animal {
        ShelterDog(String name) { super(name); }
        void showDetails() {
            // Reuse the name stored by the parent class.
            show();
            System.out.println("Type: ShelterDog");
        }
    }

    public static void main(String[] args) {
        // A child object can use the parent constructor and method.
        ShelterDog item = new ShelterDog("Dog");
        item.showDetails();
    }
}
