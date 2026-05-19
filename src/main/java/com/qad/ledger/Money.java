package com.qad.ledger;

import java.math.BigDecimal;

/** Coin amount. Always use BigDecimal for money. */
public final class Money {
    private final BigDecimal value;
    public Money(BigDecimal value) { this.value = value; }
    public BigDecimal value() { return value; }
    public Money plus(Money o) { return new Money(value.add(o.value)); }
    public Money minus(Money o) { return new Money(value.subtract(o.value)); }
    public boolean gte(Money o) { return value.compareTo(o.value) >= 0; }
    @Override public String toString() { return value.toPlainString(); }
}
