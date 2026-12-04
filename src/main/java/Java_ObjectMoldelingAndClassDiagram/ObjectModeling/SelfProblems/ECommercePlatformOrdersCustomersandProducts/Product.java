/*
Problem: Model an online shop with customers, orders, and products; implement the product class.
Input: Values passed to a constructor or method.
Work: Store the data and provide methods to use it.
Result: Other classes can read or use the result.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems.ECommercePlatformOrdersCustomersandProducts;

public class Product {

    // Store the product details used by an order.
    private String productName;
    final private String productId;
    final private double productPrice;
    int itemCount;

    Product(String productName, String productId, double productPrice, int itemCount){
        this.productName = productName;
        this.productId = productId;
        this.productPrice = productPrice;
        this.itemCount = itemCount;
    }

    // Give the product name to the caller.
    String getProductName() {
        return productName;
    }

    String getProductId() {
        return productId;
    }

    double getProductPrice() {
        return productPrice;
    }

    int getItemCount() {
        return itemCount;
    }

}