package org.scaleCartV0.payment.stratergy;

import org.scaleCartV0.shared.valueObjects.Money;

public class WalletPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean pay(Money amount) {
        System.out.println("Paid using Wallet " + amount);
        return true;    }
}
