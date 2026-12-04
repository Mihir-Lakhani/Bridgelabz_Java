/*
Problem: Model a university with students, courses, and professors; implement the professor class.
Input: Values passed to a constructor or method.
Work: Store the data and provide methods to use it.
Result: Other classes can read or use the result.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems.UniversityManagementSystem;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

class Professor {

    private String professorName;
    private String professorid;
    ArrayList<Course> courses = new ArrayList<>();

    Professor(String professorName, String professorid){
        this.professorName = professorName;
        this.professorid = professorid;
    }

    // Return professorid.
    public String getProfessorid() { return professorid; }

    // Return professor name.
    public String getProfessorName() { return professorName; }



    void teachCourse(Course course){
        if(!courses.contains(course) && course.getProfessor()==null){
            courses.add(course);
            course.setProfessor(this);
            System.out.printf("Professor %s (%s) will now Teach %s Course\n", getProfessorName(), getProfessorid(), course.getCourseName());
        }else{
            System.out.printf("Professor %s (%s) Already Teaches %s Course\n", getProfessorName(), getProfessorid(), course.getCourseName());
        }
    }


}