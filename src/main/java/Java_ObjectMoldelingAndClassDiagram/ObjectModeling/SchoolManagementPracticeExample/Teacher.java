/*
Problem: Model a school with students, teachers, and courses; implement the teacher class.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SchoolManagementPracticeExample;

public class Teacher{

    // Keep the teacher name and ID together.
    private String teacherName;
    private String teacherId;

    Teacher(String teacherName, String teacherId){
        this.teacherName = teacherName;
        this.teacherId = teacherId;
    }

    // Return the teacher name to the school.
    String getInstructorName(){
        return teacherName;
    }
    String getTeacherId(){
        return teacherId;
    }

}