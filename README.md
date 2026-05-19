# Ledger Challenge

A small service that processes coin events for enterprise accounts off an upstream queue.

## What works today
- `SpendEvent` is handled end to end: it deducts coins and writes an audit record.
- `EventStore` provides deduplication so the same event is not applied twice
  (the upstream queue can deliver the same event more than once).
- There is a basic test that exercises a single spend.

## Your task
Add support for a new `RefundEvent` that credits coins back to an enterprise.
Wire it into the existing dispatcher (`LedgerService.handle`) and add whatever
tests you think prove it works.

## Run
Run `main()` in `LedgerServiceTest` (no Maven/JUnit needed — plain Java).
