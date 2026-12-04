/*
 * Problem: Create a patient record and calculate the bill for two days.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_2;

public class HospitalPatientManagement {
    static class Patient {
        private String name;
        private int dailyCharge;

        Patient(String name, int dailyCharge) {
            this.name = name;
            this.dailyCharge = dailyCharge;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("daily charge: " + dailyCharge * 2);
        }
    }

    public static void main(String[] args) {
        // Make one sample patient object.
        Patient item = new Patient("Rohan", 1500);
        item.showDetails();
    }
}
