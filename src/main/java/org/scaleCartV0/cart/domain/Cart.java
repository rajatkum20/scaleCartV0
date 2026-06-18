package org.scaleCartV0.cart.domain;

import org.scaleCartV0.catalog.domain.Product;
import org.scaleCartV0.shared.valueObjects.Money;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> cartItems;

    public Cart() {
        this.cartItems = new ArrayList<>();
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void addProduct(Product product, int quantity){
        for (CartItem item : cartItems) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.increaseQuantity(quantity);
                return;
            }
        }
        cartItems.add(new CartItem(quantity, product));
    }
    public void removeProduct(Product product){
            cartItems.removeIf(item -> item.getProduct().getId().equals(product.getId())
            );
    }

    public boolean isEmpty(){
        return cartItems.isEmpty();
    }

    public Money calculateTotal(){
        Money total = new Money(new BigDecimal("0"),"INR");
        for(CartItem cart : cartItems){
           total =  total.add(cart.getTotalPrice());
        }
        return total;
    }
}
