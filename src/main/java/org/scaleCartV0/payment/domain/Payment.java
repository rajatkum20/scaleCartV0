package org.scaleCartV0.payment.domain;

import org.scaleCartV0.order.domain.Order;
import org.scaleCartV0.shared.valueObjects.Money;

import java.util.UUID;

public class Payment {
    private final UUID id;
    private final Order order;
    private final Money amount;
    private PaymentStatus paymentStatus;
    private final PaymentMethod paymentMethod;

    public Payment(Order order, Money amount, PaymentMethod paymentMethod) {
        this.id = UUID.randomUUID();
        this.order = order;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }
    public void markSuccess(){
        paymentStatus = PaymentStatus.SUCCESS;
    }
    public void markFailed(){
        paymentStatus = PaymentStatus.FAILED;
    }
    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public Order getOrder() {
        return order;
    }

    public UUID getId() {
        return id;
    }

    public Money getAmount() {
        return amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
}
