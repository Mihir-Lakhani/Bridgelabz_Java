/*
 * Problem: Use inheritance to record a pet's care details.
 * Make the objects and show the result in the console.
 */
package Java_Inheritance.AssisstedProblems;

public class PetCareManagement {
    static class Pet {
        String name;
        Pet(String name) { this.name = name; }
        void show() { System.out.println("Name: " + name); }
    }

    static class PetDog extends Pet {
        PetDog(String name) { super(name); }
        void showDetails() {
            // Reuse the name stored by the parent class.
            show();
            System.out.println("Type: PetDog");
        }
    }

    public static void main(String[] args) {
        // A child object can use the parent constructor and method.
        PetDog item = new PetDog("Bruno");
        item.showDetails();
    }
}
