package com.qad.ledger;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Dedup store. Tracks which event ids have already been applied so the same
 * delivered event is not applied twice. Deduplicates by eventId.
 */
public class EventStore {
    private final Set<String> applied = ConcurrentHashMap.newKeySet();

    /** @return true if this is the first time we've seen eventId. */
    public boolean markIfNew(String eventId) {
        return applied.add(eventId);
    }

    public boolean hasApplied(String eventId) {
        return applied.contains(eventId);
    }
}
