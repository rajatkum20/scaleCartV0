package org.scaleCartV0.payment.stratergy;

import org.scaleCartV0.shared.valueObjects.Money;

public class CardPaymentStrategy implements PaymentStrategy {
    @Override
    public boolean pay(Money amount) {
        System.out.println("Paid using Card " + amount);
        return true;
    }
}
