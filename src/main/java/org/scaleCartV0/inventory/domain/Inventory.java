package org.scaleCartV0.inventory.domain;

import org.scaleCartV0.catalog.domain.Product;

import java.util.UUID;

public class Inventory {
    private final UUID id;
    private InventoryStatus inventoryStatus;
    private final Product product;

    public Inventory(InventoryStatus inventoryStatus, Product product) {
        if (inventoryStatus == null) {
            throw new IllegalArgumentException("Inventory status cannot be null");
        }

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        this.inventoryStatus = inventoryStatus;
        this.product = product;
        this.id = UUID.randomUUID();
    }

    public void increaseProductInventory(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        product.increaseStock(quantity);
        inventoryStatus = InventoryStatus.IN_STOCK;
    }

    public void decreaseProductInventory(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        product.reduceStock(quantity);

        if (product.getStock() == 0) {
            inventoryStatus = InventoryStatus.OUT_OF_STOCK;
        }
    }

    public UUID getId() {
        return id;
    }

    public InventoryStatus getInventoryStatus() {
        return inventoryStatus;
    }

    public Product getProduct() {
        return product;
    }
}
