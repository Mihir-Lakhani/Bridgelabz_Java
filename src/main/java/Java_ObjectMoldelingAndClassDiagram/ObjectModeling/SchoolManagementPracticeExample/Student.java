/*
Problem: Model a school with students, teachers, and courses; implement the student class.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SchoolManagementPracticeExample;

public class Student {

    // Keep the student name and ID together.
    private String studentName;
    private String studentId;

    Student(String studentName, String studentId){
        this.studentName = studentName;
        this.studentId = studentId;
    }

    // Return the student name to the school.
    String getStudentName(){
        return studentName;
    }
    String getStudentId(){
        return studentId;
    }

}