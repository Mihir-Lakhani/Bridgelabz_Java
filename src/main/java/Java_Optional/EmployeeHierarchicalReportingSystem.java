/*
 * Problem: Show a manager name in uppercase when available.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class EmployeeHierarchicalReportingSystem {
    public static void main(String[] args) {
        String manager = "Asha";
        Optional<String> saved = Optional.ofNullable(manager);
        // map changes the value only when it is present.
        System.out.println(saved.map(name -> name.toUpperCase()).orElse("No manager"));
    }
}
