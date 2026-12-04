/*
 * Problem: Use a normal price if a discount price is missing.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class ProductRecommendationAndFallbackPricing {
    public static void main(String[] args) {
        Integer discountPrice = null;
        // The regular price is used when there is no discount.
        int price = Optional.ofNullable(discountPrice).orElse(500);
        System.out.println("Price: " + price);
    }
}
