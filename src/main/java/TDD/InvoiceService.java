/*
Problem: Demonstrate invoice service with a small Java program.
Input: Values passed to a constructor or method.
Work: Store the data and provide methods to use it.
Result: Other classes can read or use the result.
*/

package TDD;

public class InvoiceService {
    private final RideRepository rideRepository;
    private final CabInvoiceGenerator invoiceGenerator;

    public InvoiceService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
        this.invoiceGenerator = new CabInvoiceGenerator();
    }

    // Return invoice.
    public Invoice getInvoice(String userId) {
        Ride[] rides = rideRepository.getRides(userId).toArray(new Ride[0]);
        return invoiceGenerator.calculateFare(rides);
    }
}
