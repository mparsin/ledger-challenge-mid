package com.qad.ledger;

/**
 * An enterprise's coin balance. One row per enterprise.
 * NOTE: there is intentionally no concept of a pending/held amount here.
 */
public class Balance {
    private final long enterpriseId;
    private Money coins;
    public Balance(long enterpriseId, Money coins) {
        this.enterpriseId = enterpriseId; this.coins = coins;
    }
    public long enterpriseId() { return enterpriseId; }
    public Money coins() { return coins; }
    public void setCoins(Money c) { this.coins = c; }
}
