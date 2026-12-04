/*
 * Problem: Use single inheritance with Vehicle and Car.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.SingleInheritance;

public class VehicleAndCar {
    static class Vehicle { String name; Vehicle(String name) { this.name = name; } }
    static class Car extends Vehicle {
        Car(String name) { super(name); }
        void show() { System.out.println(name + ": Car"); }
    }
    public static void main(String[] args) {
        // The child object uses the field from its parent.
        Car item = new Car("Sedan");
        item.show();
    }
}
