/*
Problem: Build the school and students with courses example; implement its school class.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems.SchoolAndStudentsWithCourses;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

class School {

    private String schoolName;
    private ArrayList<Course> courses;

// c1 c2
    //c1 <Students>
    //c2 <Students>

    School(String schoolName){
        this.schoolName = schoolName;
        courses = new ArrayList<>();
    }

    void addCourse(Course c1){
        courses.add(c1);
    }

    void showDetails(){
        for (Course course : courses){
            //c1
            System.out.println("Course: "+course.getCourseName());
            System.out.println("Students: ");
            course.showEnrolledStudents();
        }
    }
    //for(int i:list)

}

