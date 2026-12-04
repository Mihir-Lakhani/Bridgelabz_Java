/*
 * Problem: Use a parent pet class and a child dog class in a pet shop.
 * Make the objects and show the result in the console.
 */
package Java_Inheritance.SelfProblems;

public class PetShopManagement {
    static class ShopPet {
        String name;
        ShopPet(String name) { this.name = name; }
        void show() { System.out.println("Name: " + name); }
    }

    static class ShopDog extends ShopPet {
        ShopDog(String name) { super(name); }
        void showDetails() {
            // Reuse the name stored by the parent class.
            show();
            System.out.println("Type: ShopDog");
        }
    }

    public static void main(String[] args) {
        // A child object can use the parent constructor and method.
        ShopDog item = new ShopDog("Buddy");
        item.showDetails();
    }
}
