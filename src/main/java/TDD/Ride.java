/*
Problem: Demonstrate ride with a small Java program.
Input: Values passed to a constructor or method.
Work: Store the data and provide methods to use it.
Result: Other classes can read or use the result.
*/

package TDD;

public class Ride {
    private final double distance;
    private final int time;
    private final boolean premium;

    public Ride(double distance, int time) {

        this(distance, time, false);
    }

    public Ride(double distance, int time, boolean premium) {
        this.distance = distance;
        this.time = time;
        this.premium = premium;
    }

    // Return distance.
    public double getDistance() {
        return distance;
    }

    // Return time.
    public int getTime() {
        return time;
    }

    public boolean isPremium() {
        return premium;
    }
}
