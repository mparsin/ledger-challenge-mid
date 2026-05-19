package com.qad.ledger;

/**
 * Refund a previous spend. refersToEventId points at the SpendEvent's eventId.
 */
public class RefundEvent extends Event {
    public final Money amount;
    public final String refersToEventId;
    public RefundEvent(String eventId, long enterpriseId, Money amount, String refersToEventId) {
        super(eventId, enterpriseId);
        this.amount = amount;
        this.refersToEventId = refersToEventId;
    }
}
