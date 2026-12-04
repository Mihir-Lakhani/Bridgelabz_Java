/*
Problem: Convert a temperature from Celsius to Fahrenheit
or from Fahrenheit to Celsius using two methods.
*/
package Java_Built_In_Functions;

import java.util.Scanner;

public class TemperatureConverter {
    public static double toFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    public static double toCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter C for Celsius or F for Fahrenheit: ");
        String unit = scanner.nextLine().trim();
        System.out.print("Enter the temperature: ");
        double temperature = scanner.nextDouble();

        // Convert from the unit entered by the user.
        if (unit.equalsIgnoreCase("C")) {
            System.out.println("Fahrenheit: " + toFahrenheit(temperature));
        } else if (unit.equalsIgnoreCase("F")) {
            System.out.println("Celsius: " + toCelsius(temperature));
        } else {
            System.out.println("Unknown unit. Use C or F.");
        }
    }
}
