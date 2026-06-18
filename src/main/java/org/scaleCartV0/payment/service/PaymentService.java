package org.scaleCartV0.payment.service;

import org.scaleCartV0.payment.domain.Payment;
import org.scaleCartV0.payment.factory.PaymentStrategyFactory;
import org.scaleCartV0.payment.stratergy.PaymentStrategy;

public class PaymentService {

    /* Bad Approach
    inside many places.this spreads decision-making everywhere
    if(method == UPI)
    strategy = new UpiPaymentStrategy();

    if(method == CARD)
    strategy = new CardPaymentStrategy();
    So we will create a factory to dynamically assign which strategy to use
     */

    private final PaymentStrategyFactory paymentStrategyFactory;
    public PaymentService(PaymentStrategyFactory factory) {
        this.paymentStrategyFactory = factory;
    }

    public void processPayment(Payment payment){
        //payment method will initialize the right payment gateway class implementation
        PaymentStrategy paymentStrategy = paymentStrategyFactory.getStrategy(payment.getPaymentMethod());
        boolean success = paymentStrategy.pay(payment.getAmount());
        if(success){
            payment.markSuccess();
        }else {
            payment.markFailed();
        }
    }
}
