/*
 * Problem: Use a final tax rate while calculating a bill.
 * Make the objects and show the result in the console.
 */
package Java_ThisStaticFinalAndInstanceOf;

public class FinalPriceDemo {
    static class Bill {
        final int taxPercent = 5;
        int price;
        Bill(int price) { this.price = price; }
        int total() {
            // The tax rate stays the same for every bill.
            return price + price * taxPercent / 100;
        }
    }
    public static void main(String[] args) {
        Bill bill = new Bill(200);
        // Print the amount after adding tax.
        System.out.println("Total: " + bill.total());
    }
}
