package org.scaleCartV0.inventory.domain;

import org.scaleCartV0.catalog.domain.Product;

import java.time.LocalDateTime;
import java.util.UUID;
//This file is Entity as 2 people can reserve same product with same quantity, so that's why we need two reservations object which are different with different UUID
public class InventoryReservation {
    private final UUID id;
    private final Product product;
    private int quantity;
    private final LocalDateTime reservedAt;

    public InventoryReservation(int quantity, Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        this.quantity = quantity;
        this.product = product;
        this.id = UUID.randomUUID();
        this.reservedAt = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDateTime getReservedAt() {
        return reservedAt;
    }

}
