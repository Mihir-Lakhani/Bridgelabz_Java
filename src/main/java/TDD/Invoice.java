/*
Problem: Demonstrate invoice with a small Java program.
Input: Values passed to a constructor or method.
Work: Store the data and provide methods to use it.
Result: Other classes can read or use the result.
*/

package TDD;

public class Invoice {
    private final int totalRides;
    private final double totalFare;
    private final double averageFarePerRide;

    public Invoice(int totalRides, double totalFare, double averageFarePerRide) {
        this.totalRides = totalRides;
        this.totalFare = totalFare;
        this.averageFarePerRide = averageFarePerRide;
    }

    // Return total rides.
    public int getTotalRides() {
        return totalRides;
    }

    // Return total fare.
    public double getTotalFare() {
        return totalFare;
    }

    // Return average fare per ride.
    public double getAverageFarePerRide() {
        return averageFarePerRide;
    }
}
