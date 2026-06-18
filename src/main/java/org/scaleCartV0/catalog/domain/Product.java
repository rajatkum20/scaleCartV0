package org.scaleCartV0.catalog.domain;

import org.scaleCartV0.shared.valueObjects.Money;

import java.util.UUID;

//A good design tries to avoid storing information that can be computed.
//the Product controls its own lifecycle.
//This is called behavior-driven modeling and is generally preferred in rich domain models. No setter method for status and stock
public class Product {
    private  final UUID id;
    String name;
    Money price;
    int stock;
    Category category;
    ProductStatus status;

    public UUID getId() {
        return id;
    }

    public Product(String name, Money price, int stock, Category category, ProductStatus status) {
        validate(name,price,stock,category,status);
        this.id = UUID.randomUUID();
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
        this.status = status;
    }

    public Money getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public String getName() {
        return name;
    }

    private void validate(String name,
                          Money price,
                          int stock,
                          Category category,
                          ProductStatus status) {
        //Always check null first to avoid NullPointerException also avoid name == "" cause in Java == compares reference not content and isBlank already covers isEmpty
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }

        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }

        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }

        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
    }

     //we will avoid setters directly instead we will create methods to increase or decrease the stock
    public void increaseStock(int quantity){
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        this.stock = +quantity;
    };
    public void reduceStock(int quantity){
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");        }

        if (quantity > stock) {
            throw new IllegalArgumentException("Insufficient stock");
        }
        this.stock -= quantity;
    }
    public void changePrice(Money newPrice){
        if (newPrice == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }
        this.price = newPrice;
    }
    public void activate(){
        this.status = ProductStatus.ACTIVE;
    }
    public void deactivate(){
        this.status = ProductStatus.INACTIVE;
    }

    public boolean isAvailable(){
        return  ProductStatus.ACTIVE == status && stock > 0;
    }
}
