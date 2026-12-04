/*
Problem: Convert a distance from kilometers to miles.
*/

public class KmToMiles {
    // Run the example and print its result.
    public static void main(String[] args){

        double dist_km = 10.8;

        double miles_in_km = 0.6;

        double dist_miles= dist_km * miles_in_km;

        System.out.println("The distance " + dist_km + "km in miles is " + dist_miles);
    }
}
