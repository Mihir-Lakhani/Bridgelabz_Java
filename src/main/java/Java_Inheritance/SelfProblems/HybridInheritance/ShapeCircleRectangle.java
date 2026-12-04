/*
 * Problem: Combine a Shape parent class and an interface for two child types.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HybridInheritance;

public class ShapeCircleRectangle {
    interface Describable { void describe(); }
    static class Shape { String group; Shape(String group) { this.group = group; } }
    static class Circle extends Shape implements Describable {
        Circle(String group) { super(group); }
        public void describe() { System.out.println(group + ": Circle"); }
    }
    static class Rectangle extends Shape implements Describable {
        Rectangle(String group) { super(group); }
        public void describe() { System.out.println(group + ": Rectangle"); }
    }
    public static void main(String[] args) {
        // Each child inherits a field and follows the interface.
        Describable first = new Circle("Geometry");
        Describable second = new Rectangle("Geometry");
        first.describe(); second.describe();
    }
}
