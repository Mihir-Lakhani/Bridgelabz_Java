/*
Problem: Model a school with students, teachers, and courses; implement the school class.
Input: Values passed to a constructor or method.
Work: Go through the values one step at a time.
Result: Other classes can read or use the result.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SchoolManagementPracticeExample;

import java.util.ArrayList;
import java.util.Scanner;

public class School {

    private String schoolName;
    private ArrayList<Course> courses;

    School(String schoolName) {

        this.schoolName = schoolName;
        courses = new ArrayList<>();
    }

    void addCourse(Course course){
        courses.add(course);
    }
    String getSchoolName(){
        return schoolName;
    }
    void displayCoursesAndInstructors(){
        System.out.println("====="+schoolName+"=====");
        System.out.println("Courses\t\t\tInstructors");
        // Visit each course in courses.
        for(Course course : courses){
            System.out.println(course.getCourseName()+"\t\t"+course.getInstructor().getInstructorName());
        }
    }
}