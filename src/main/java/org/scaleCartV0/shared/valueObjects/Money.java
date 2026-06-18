package org.scaleCartV0.shared.valueObjects;

import java.math.BigDecimal;

public class Money {
    // Value objects should usually be immutable.
    private final BigDecimal amount;
    private final String currency;

    public Money(BigDecimal amount, String currency) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");

        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");

        }

        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Currency cannot be empty");

        }
        this.amount = amount;
        this.currency = currency;
    }

    public Money multiply(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }

        return new Money(
                amount.multiply(BigDecimal.valueOf(quantity)),
                currency
        );
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public Money add(Money other) {
        if (other == null) {
            throw new IllegalArgumentException(
                    "Money cannot be null");
        }
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException(
                    "Currencies must match");
        }
        return new Money(
                amount.add(other.amount),
                currency
        );
    }

    public Money subtract(Money other){
        if (other == null) {
            throw new IllegalArgumentException(
                    "Money cannot be null");
        }
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException(
                    "Currencies must match");
        }
        return  new Money(amount.subtract(other.amount),currency);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public String toString() {
        return amount + " " + currency;
    }
}
