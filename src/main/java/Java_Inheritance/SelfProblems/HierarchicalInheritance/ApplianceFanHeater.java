/*
 * Problem: Use one Appliance parent for Fan and Heater.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HierarchicalInheritance;

public class ApplianceFanHeater {
    static class Appliance { String group; Appliance(String group) { this.group = group; } }
    static class Fan extends Appliance {
        Fan(String group) { super(group); }
        void show() { System.out.println(group + ": Fan"); }
    }
    static class Heater extends Appliance {
        Heater(String group) { super(group); }
        void show() { System.out.println(group + ": Heater"); }
    }
    public static void main(String[] args) {
        // The two child objects share a parent type.
        new Fan("Home").show();
        new Heater("Home").show();
    }
}
