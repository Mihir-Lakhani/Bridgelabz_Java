/*
Problem: Model a school with students and courses; implement the course class.
Input: Values passed to a constructor or method.
Work: Go through the values one step at a time.
Result: Other classes can read or use the result.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems.SchoolAndStudentsWithCourses;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

class Course {

    private String courseName;
    private String courseId;
    private ArrayList<Student> enrolledStudents = new ArrayList<>();


    Course(String courseName, String courseId){
        this.courseName = courseName;
        this.courseId = courseId;
    }

    void addStudent(Student s1){

        enrolledStudents.add(s1);
        s1.addCourse(this);
    }

    void showEnrolledStudents(){
        System.out.println("====="+courseName+"=====");
        // Visit each student in enrolled students.
        for(Student student : enrolledStudents){
            System.out.println("Name: "+student.getStudentName());
            System.out.println("ID: "+student.getStudentId());
        }
    }

    // Return course name.
    public String getCourseName(){
        return courseName;
    }
    // Return course id.
    public String getCourseId(){
        return courseId;
    }
}