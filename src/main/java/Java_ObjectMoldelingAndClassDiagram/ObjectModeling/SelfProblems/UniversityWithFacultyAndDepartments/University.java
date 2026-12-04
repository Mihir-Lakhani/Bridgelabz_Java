/*
Problem: Model a university with faculties and departments; implement the university class.
Input: Values passed to a constructor or method.
Work: Go through the values one step at a time.
Result: Other classes can read or use the result.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems.UniversityWithFacultyAndDepartments;

import java.util.ArrayList;

class University {

    private String universityName;
    private ArrayList<Department> departments;
    private ArrayList<Faculty> faculties;

    University(String universityName){
        this.universityName = universityName;

        departments = new ArrayList<>();
        faculties = new ArrayList<>();

    }

    Department addDepartment(String departmentName){
        Department department = new Department(departmentName);

        departments.add(department);

        return department;    }



    void addFaculty(Faculty faculty){
        faculties.add(faculty);
    }

    // Return university name.
    public String getUniversityName() {
        return universityName;
    }

    void DisplayAll(){
        System.out.println("University Data=============");
        // Visit each d in departments.
        for(Department d: departments){
            System.out.println(d.getDepartmentName());
        }
        // Visit each f in faculties.
        for (Faculty f : faculties){
            System.out.println(f.getFacultyName());
        }
    }


}