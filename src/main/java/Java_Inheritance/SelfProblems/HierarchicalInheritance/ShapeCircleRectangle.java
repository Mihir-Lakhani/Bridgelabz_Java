/*
 * Problem: Use one Shape parent for Circle and Rectangle.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HierarchicalInheritance;

public class ShapeCircleRectangle {
    static class Shape { String group; Shape(String group) { this.group = group; } }
    static class Circle extends Shape {
        Circle(String group) { super(group); }
        void show() { System.out.println(group + ": Circle"); }
    }
    static class Rectangle extends Shape {
        Rectangle(String group) { super(group); }
        void show() { System.out.println(group + ": Rectangle"); }
    }
    public static void main(String[] args) {
        // The two child objects share a parent type.
        new Circle("Geometry").show();
        new Rectangle("Geometry").show();
    }
}
