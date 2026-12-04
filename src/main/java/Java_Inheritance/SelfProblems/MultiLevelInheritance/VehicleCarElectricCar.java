/*
 * Problem: Use multilevel inheritance with Vehicle, Car, and ElectricCar.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.MultiLevelInheritance;

public class VehicleCarElectricCar {
    static class Vehicle { String name; Vehicle(String name) { this.name = name; } }
    static class Car extends Vehicle {
        Car(String name) { super(name); }
        void showName() { System.out.println("Name: " + name); }
    }
    static class ElectricCar extends Car {
        ElectricCar(String name) { super(name); }
        void show() { showName(); System.out.println("Type: ElectricCar"); }
    }
    public static void main(String[] args) {
        // The last child can use methods from both classes above it.
        ElectricCar item = new ElectricCar("EV");
        item.show();
    }
}
