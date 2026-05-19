package com.qad.ledger;

/** Base for all events off the queue. eventId is unique per logical event. */
public abstract class Event {
    public final String eventId;
    public final long enterpriseId;
    protected Event(String eventId, long enterpriseId) {
        this.eventId = eventId; this.enterpriseId = enterpriseId;
    }
}
