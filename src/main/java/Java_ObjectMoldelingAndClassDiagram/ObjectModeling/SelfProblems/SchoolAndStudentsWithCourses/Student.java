/*
Problem: Build the school and students with courses example; implement its student class.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems.SchoolAndStudentsWithCourses;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

class Student {

    private String studentName;
    private String studentId;

    private ArrayList<Course> courses = new ArrayList<>();

    Student(String studentName, String studentId){
        this.studentName = studentName;
        this.studentId = studentId;
    }

    // Return student name.
    public String getStudentName(){
        return studentName;
    }
    // Return student id.
    public String getStudentId(){
        return studentId;
    }

    void addCourse(Course course){

        courses.add(course);
    }

    void showCourses(){
        System.out.println("Courses of " + studentName + ":");

        // Visit each course in courses.
        for(Course course : courses){
            System.out.println(course.getCourseName());
        }
    }
}
// c1 c2 c3 c4
// c1.name c1.id