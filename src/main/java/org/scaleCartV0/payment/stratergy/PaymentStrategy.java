package org.scaleCartV0.payment.stratergy;

import org.scaleCartV0.shared.valueObjects.Money;

public interface PaymentStrategy {
     boolean pay(Money amount);
}
