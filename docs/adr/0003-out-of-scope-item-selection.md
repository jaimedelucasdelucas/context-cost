# ADR 0003 — Item selection is out of scope

- **Status:** accepted
- **Date:** 2026-07-01

## Context

A natural question is "which items should I curate?" That is the high-value, hard part — and, in the
private project that inspired this library, it is proprietary.

## Decision

`context-cost` **measures** a curation you already have; it does **not** select. There is no ranking,
scoring, scanning, or model invocation in this repository, by design.

## Consequences

- A clean, defensible boundary: the library is useful on its own and reveals no selection strategy.
- Protects the intellectual property of the inspiring project.
- Keeps the API tiny and the responsibility single.
