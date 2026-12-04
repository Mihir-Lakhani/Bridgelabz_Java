/*
 * Problem: Connect a doctor with an appointment.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.AssistedProblems;

public class DoctorAppointments {
    static class Doctor {
        String name;
        Doctor(String name) { this.name = name; }
    }

    static class Appointment {
        Doctor member;
        Appointment(Doctor member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Appointment contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Doctor first = new Doctor("Dr Mehta");
        Appointment second = new Appointment(first);
        second.show();
    }
}
