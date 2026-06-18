package org.scaleCartV0.order.domain;

import org.scaleCartV0.catalog.domain.Product;
import org.scaleCartV0.shared.valueObjects.Money;

public class OrderItem {
    private final Product product;
    private final Money purchasePrice;
    private final int quantity;

    public OrderItem(Product product, Money purchasePrice, int quantity) {
        validate(product,purchasePrice,quantity);
        this.product = product;
        this.purchasePrice = purchasePrice;
        this.quantity = quantity;
    }
    private void validate(Product product, Money purchasePrice, int quantity) {
        //Always check null first to avoid NullPointerException also avoid name == "" cause in Java == compares reference not content and isBlank already covers isEmpty
        if (product == null) {
            throw new IllegalArgumentException("product cannot be null");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        if (purchasePrice == null) {
            throw new IllegalArgumentException("Purchase Price cannot be null");
        }
    }

    public Product getProduct() {
        return product;
    }

    public Money getPurchasePrice() {
        return purchasePrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public Money getTotalPrice(){
        return product.getPrice().multiply(quantity);
    }


}
