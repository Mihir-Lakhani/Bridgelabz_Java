/*
Problem: Use a stream to demonstrate students main.
Input: Sample values created in the main method.
Work: Process the values with a stream.
Result: The answer is printed in the console.
*/

package Java_Streams.DisplayAllStudentNames;

import java.util.*;

public class StudentsMain {
    // Run the example and print its result.
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Mihir", "Lakhani", 94));
        students.add(new Student("Rishika", "Sahu", 39));
        students.add(new Student("Shrey", "Modi", 78));

        students.stream()
                .forEach(x -> System.out.println(x.fullName()));


        System.out.println("Students with marks > 40");


        students.stream()
                .filter(x -> x.getMarks()>40)
                .forEach(x -> {
                    System.out.println(x.fullName());
                    System.out.println("Marks: " + x.getMarks());
                });
    }
}