/*
 * Problem: Use one Vehicle parent for Car and Bike.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HierarchicalInheritance;

public class VehicleCarBike {
    static class Vehicle { String group; Vehicle(String group) { this.group = group; } }
    static class Car extends Vehicle {
        Car(String group) { super(group); }
        void show() { System.out.println(group + ": Car"); }
    }
    static class Bike extends Vehicle {
        Bike(String group) { super(group); }
        void show() { System.out.println(group + ": Bike"); }
    }
    public static void main(String[] args) {
        // The two child objects share a parent type.
        new Car("Transport").show();
        new Bike("Transport").show();
    }
}
