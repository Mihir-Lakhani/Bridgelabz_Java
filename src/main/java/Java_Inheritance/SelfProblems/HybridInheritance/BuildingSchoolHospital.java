/*
 * Problem: Combine a Building parent class and an interface for two child types.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HybridInheritance;

public class BuildingSchoolHospital {
    interface Describable { void describe(); }
    static class Building { String group; Building(String group) { this.group = group; } }
    static class School extends Building implements Describable {
        School(String group) { super(group); }
        public void describe() { System.out.println(group + ": School"); }
    }
    static class Hospital extends Building implements Describable {
        Hospital(String group) { super(group); }
        public void describe() { System.out.println(group + ": Hospital"); }
    }
    public static void main(String[] args) {
        // Each child inherits a field and follows the interface.
        Describable first = new School("City");
        Describable second = new Hospital("City");
        first.describe(); second.describe();
    }
}
