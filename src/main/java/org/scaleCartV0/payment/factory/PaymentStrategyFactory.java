package org.scaleCartV0.payment.factory;

import org.scaleCartV0.payment.domain.PaymentMethod;
import org.scaleCartV0.payment.stratergy.CardPaymentStrategy;
import org.scaleCartV0.payment.stratergy.PaymentStrategy;
import org.scaleCartV0.payment.stratergy.UPIPaymentStrategy;
import org.scaleCartV0.payment.stratergy.WalletPaymentStrategy;
/*
Strategy Pattern : Behavior changes at runtime.

Factory Pattern : Object creation centralized.

Dependency Inversion :PaymentService depends on: Payment Strategy
 */
public class PaymentStrategyFactory {
    public PaymentStrategy getStrategy(PaymentMethod method) {

        switch (method) {
            case UPI:
                return new UPIPaymentStrategy();
            case CARD:
                return new CardPaymentStrategy();
            case WALLET:
                return new WalletPaymentStrategy();
            default:
                throw new IllegalArgumentException(
                        "Unsupported payment method");
        }
    }
}
