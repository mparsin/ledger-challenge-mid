package com.qad.ledger;

import java.util.HashMap;
import java.util.Map;

/**
 * Processes events off the queue. SpendEvent is fully implemented.
 *
 * Add RefundEvent handling in handle(...).
 */
public class LedgerService {

    private final Map<Long, Balance> balances = new HashMap<>();
    private final EventStore eventStore = new EventStore();
    private final AuditLog auditLog = new AuditLog();

    public LedgerService seed(long enterpriseId, Money opening) {
        balances.put(enterpriseId, new Balance(enterpriseId, opening));
        return this;
    }

    public Balance balanceOf(long id) { return balances.get(id); }
    public AuditLog audit() { return auditLog; }

    /** Entry point. The dispatcher hands every event here. */
    public void handle(Event e) {
        if (e instanceof SpendEvent s) {
            handleSpend(s);
        } else if (e instanceof RefundEvent r) {
            // TODO(candidate): implement refund handling.
            throw new UnsupportedOperationException("RefundEvent not handled yet");
        } else {
            throw new IllegalArgumentException("unknown event: " + e.getClass());
        }
    }

    private void handleSpend(SpendEvent s) {
        if (!eventStore.markIfNew(s.eventId)) {
            return; // already applied — at-least-once dedup
        }
        Balance b = balances.get(s.enterpriseId);
        if (b == null) throw new IllegalStateException("no such enterprise");
        if (b.coins().gte(s.amount)) {
            b.setCoins(b.coins().minus(s.amount));
            auditLog.record(s.eventId, s.enterpriseId, "SPEND", s.amount);
        }
        // (silently does nothing if insufficient — note for discussion)
    }
}
