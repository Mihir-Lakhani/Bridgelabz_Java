/*
 * Problem: Use single inheritance with Shape and Circle.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.SingleInheritance;

public class ShapeAndCircle {
    static class Shape { String name; Shape(String name) { this.name = name; } }
    static class Circle extends Shape {
        Circle(String name) { super(name); }
        void show() { System.out.println(name + ": Circle"); }
    }
    public static void main(String[] args) {
        // The child object uses the field from its parent.
        Circle item = new Circle("Round");
        item.show();
    }
}
