/*
 * Problem: Check whether a patient record exists.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class PatientMedicalRecordRetrieval {
    public static void main(String[] args) {
        String record = null;
        Optional<String> savedRecord = Optional.ofNullable(record);
        // isPresent tells us if the record was found.
        System.out.println(savedRecord.isPresent() ? savedRecord.get() : "No record found");
    }
}
