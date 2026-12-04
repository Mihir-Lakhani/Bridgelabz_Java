/*
 * Problem: Use static and final fields in a simple counter.
 * Make the objects and show the result in the console.
 */
package Java_ThisStaticFinalAndInstanceOf;

public class StaticFinalDemo {
    static class Ticket {
        static int count = 0;
        final int ticketNumber;
        Ticket() {
            // Increase the shared count for each new ticket.
            count++;
            ticketNumber = count;
        }
    }
    public static void main(String[] args) {
        Ticket first = new Ticket();
        Ticket second = new Ticket();
        // Each ticket keeps its own fixed number.
        System.out.println(first.ticketNumber + " and " + second.ticketNumber);
    }
}
