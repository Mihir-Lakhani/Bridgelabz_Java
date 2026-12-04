/*
Problem: Test regular and premium cab fares and the invoice totals.
Input: Sample values written in the tests.
Work: Store the data and provide methods to use it.
Result: Assertions check the expected answer.
*/

package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CabInvoiceGeneratorTest {
    private final CabInvoiceGenerator generator = new CabInvoiceGenerator();

    // Check the fare for one regular ride.
    @Test
    void calculatesFareFromDistanceAndTime() {
        assertEquals(55, generator.calculateFare(5, 5), 0.001);
    }

    @Test
    // A short ride still has a minimum charge.
    void appliesMinimumFare() {
        assertEquals(5, generator.calculateFare(0.2, 1), 0.001);
    }

    @Test
    // Add two rides and check the invoice summary.
    void createsInvoiceForMultipleRides() {
        Ride[] rides = {
                new Ride(10, 5),
                new Ride(2, 1)
        };

        Invoice invoice = generator.calculateFare(rides);

        assertEquals(2, invoice.getTotalRides());
        assertEquals(126, invoice.getTotalFare(), 0.001);
        assertEquals(63, invoice.getAverageFarePerRide(), 0.001);
    }

    @Test
    // Only rides belonging to this user should be included.
    void invoiceServiceGetsRidesForTheGivenUser() {
        RideRepository repository = new RideRepository();
        repository.addRide("user-1", new Ride(10, 5));
        repository.addRide("user-1", new Ride(2, 1));
        repository.addRide("user-2", new Ride(1, 1));
        InvoiceService invoiceService = new InvoiceService(repository);

        Invoice invoice = invoiceService.getInvoice("user-1");

        assertEquals(2, invoice.getTotalRides());
        assertEquals(126, invoice.getTotalFare(), 0.001);
    }

    @Test
    // Premium rides use a different rate and minimum.
    void calculatesPremiumFareAndMinimum() {
        assertEquals(32, generator.calculateFare(new Ride(2, 1, true)), 0.001);
        assertEquals(20, generator.calculateFare(new Ride(0.5, 1, true)), 0.001);
    }
}
