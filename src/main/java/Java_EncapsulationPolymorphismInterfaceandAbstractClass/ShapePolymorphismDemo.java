/*
 * Problem: Find the areas of two shapes using polymorphism.
 * Make the objects and show the result in the console.
 */
package Java_EncapsulationPolymorphismInterfaceandAbstractClass;

public class ShapePolymorphismDemo {
    interface Shape { double area(); }
    static class Rectangle implements Shape {
        public double area() { return 4 * 5; }
    }
    static class Circle implements Shape {
        public double area() { return 3.14 * 3 * 3; }
    }
    public static void main(String[] args) {
        // Both objects follow the same Shape interface.
        Shape rectangle = new Rectangle();
        Shape circle = new Circle();
        // Java calls the area method of the actual object.
        System.out.println(rectangle.area());
        System.out.println(circle.area());
    }
}
