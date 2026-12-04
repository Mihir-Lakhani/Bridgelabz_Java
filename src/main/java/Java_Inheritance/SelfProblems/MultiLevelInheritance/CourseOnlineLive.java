/*
 * Problem: Use multilevel inheritance with Course, OnlineCourse, and LiveCourse.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.MultiLevelInheritance;

public class CourseOnlineLive {
    static class Course { String name; Course(String name) { this.name = name; } }
    static class OnlineCourse extends Course {
        OnlineCourse(String name) { super(name); }
        void showName() { System.out.println("Name: " + name); }
    }
    static class LiveCourse extends OnlineCourse {
        LiveCourse(String name) { super(name); }
        void show() { showName(); System.out.println("Type: LiveCourse"); }
    }
    public static void main(String[] args) {
        // The last child can use methods from both classes above it.
        LiveCourse item = new LiveCourse("Java");
        item.show();
    }
}
