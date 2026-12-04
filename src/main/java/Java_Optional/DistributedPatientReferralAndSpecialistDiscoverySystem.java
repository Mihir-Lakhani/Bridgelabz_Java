/*
 * Problem: Print a specialist only when one is assigned.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class DistributedPatientReferralAndSpecialistDiscoverySystem {
    public static void main(String[] args) {
        String specialist = "Dr Shah";
        Optional<String> assigned = Optional.ofNullable(specialist);
        // ifPresent runs only when a name exists.
        assigned.ifPresent(name -> System.out.println("Specialist: " + name));
    }
}
