package org.scaleCartV0.cart.domain;

import org.scaleCartV0.catalog.domain.Product;
import org.scaleCartV0.shared.valueObjects.Money;

public class CartItem {
    private int quantity;
    private final Product product;

    public CartItem(int quantity, Product product) {
        this.quantity = quantity;
        this.product = product;
    }

    public void increaseQuantity(int orderQuantity){
        quantity+=orderQuantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void decreaseQuantity(int quantity){

    }

    public Money getTotalPrice(){
        return product.getPrice().multiply(quantity);
    }
}
