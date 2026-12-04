/*
Problem: Use a stream to demonstrate student.
*/

package Java_Streams.DisplayAllStudentNames;

class Student {

    private String firstName;
    private String lastName;
    int marks;

    Student(String firstName, String lastName, int marks){
        this.firstName = firstName;
        this.lastName = lastName;
        this.marks = marks;
    }

    // Return first name.
    public String getFirstName() {
        return firstName;
    }

    // Return last name.
    public String getLastName() {
        return lastName;
    }

    // Return marks.
    public int getMarks() {
        return marks;
    }

    public String fullName(){
        return (getFirstName() + " " + getLastName());
    }
}