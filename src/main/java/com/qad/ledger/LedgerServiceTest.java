package com.qad.ledger;

import java.math.BigDecimal;

/**
 * Minimal harness (no JUnit dependency needed — run main()).
 * Only the happy-path spend is covered today. You add refund tests.
 */
public class LedgerServiceTest {
    static Money m(String v) { return new Money(new BigDecimal(v)); }

    public static void main(String[] args) {
        LedgerService svc = new LedgerService().seed(1L, m("100.00"));
        svc.handle(new SpendEvent("e1", 1L, m("30.00")));
        svc.handle(new SpendEvent("e1", 1L, m("30.00"))); // duplicate, must be ignored
        Balance b = svc.balanceOf(1L);
        boolean ok = b.coins().value().compareTo(new BigDecimal("70.00")) == 0;
        System.out.println("spend dedup test: " + (ok ? "PASS" : "FAIL got " + b.coins()));
        System.out.println("audit entries: " + svc.audit().all().size());
        // TODO(candidate): add tests for RefundEvent.
    }
}
