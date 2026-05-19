package com.qad.ledger;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/** Append-only audit. Every balance change MUST produce one record. */
public class AuditLog {
    public record Entry(String eventId, long enterpriseId, String kind,
                        Money amount, Instant at) {}
    private final List<Entry> entries = new ArrayList<>();
    public void record(String eventId, long enterpriseId, String kind, Money amount) {
        entries.add(new Entry(eventId, enterpriseId, kind, amount, Instant.now()));
    }
    public List<Entry> all() { return entries; }
}
