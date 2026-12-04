/*
 * Problem: Store a student's name and marks in an object.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_1;

public class StudentManagement {
    static class Student {
        private String name;
        private int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("marks: " + marks);
        }
    }

    public static void main(String[] args) {
        // Make one sample student object.
        Student item = new Student("Riya", 84);
        item.showDetails();
    }
}
