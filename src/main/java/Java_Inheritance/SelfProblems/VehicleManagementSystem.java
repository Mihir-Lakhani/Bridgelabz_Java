/*
 * Problem: Use a vehicle parent class and a bus child class.
 * Make the objects and show the result in the console.
 */
package Java_Inheritance.SelfProblems;

public class VehicleManagementSystem {
    static class Vehicle {
        String name;
        Vehicle(String name) { this.name = name; }
        void show() { System.out.println("Name: " + name); }
    }

    static class Bus extends Vehicle {
        Bus(String name) { super(name); }
        void showDetails() {
            // Reuse the name stored by the parent class.
            show();
            System.out.println("Type: Bus");
        }
    }

    public static void main(String[] args) {
        // A child object can use the parent constructor and method.
        Bus item = new Bus("School bus");
        item.showDetails();
    }
}
