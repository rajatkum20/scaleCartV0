package org.scaleCartV0.order.domain;

import org.scaleCartV0.shared.valueObjects.Money;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Order {
    UUID id;
    private final List<OrderItem> orderItems;
    //Money totalPrice; we will compute money instead of storing it
    OrderStatus status;
    LocalDateTime createdAt;

    public Order(OrderStatus status, List<OrderItem> orderItems, LocalDateTime createdAt) {
        this.status = status;
        this.id = UUID.randomUUID();
        this.orderItems = orderItems;
        this.createdAt = createdAt;
    }

    public void markPaid() {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException("Only created orders can be paid");
        }
        this.status = OrderStatus.PAID;
    }
    public void deliver() {
        if (status != OrderStatus.SHIPPED) {
            throw new IllegalStateException("Only shipped orders can be delivered");
        }

        this.status = OrderStatus.DELIVERED;
    }
    public void cancel() {

        if (status == OrderStatus.SHIPPED || status == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Order cannot be cancelled");
        }
        this.status = OrderStatus.CANCELLED;
    }
    public void ship() {
        if (status != OrderStatus.PAID) {
            throw new IllegalStateException("Only paid orders can be shipped");
        }
        this.status = OrderStatus.SHIPPED;
    }

    public Money calculateTotal(){
        Money total = new Money(new BigDecimal("0"),"INR");
        for(OrderItem orderItem : orderItems){
           total = total.add(orderItem.getTotalPrice());
        }
        return  total;
    }
}
