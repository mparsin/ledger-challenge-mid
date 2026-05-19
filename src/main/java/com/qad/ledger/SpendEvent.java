package com.qad.ledger;

public class SpendEvent extends Event {
    public final Money amount;
    public SpendEvent(String eventId, long enterpriseId, Money amount) {
        super(eventId, enterpriseId);
        this.amount = amount;
    }
}
