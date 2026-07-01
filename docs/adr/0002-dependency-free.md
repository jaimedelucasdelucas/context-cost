# ADR 0002 — Dependency-free runtime

- **Status:** accepted
- **Date:** 2026-07-01

## Context

The library is small and meant to drop into any build without dragging a dependency tree.

## Decision

No runtime dependencies. JUnit and AssertJ are `test`-scoped only. JSON support is a small hand-written
reader/writer (`MiniJson`) instead of a JSON library (see ADR 0004).

## Consequences

- Trivial to adopt; no version conflicts, no supply-chain surface.
- We own a little parsing code (covered by tests).
- If JSON needs grow substantially, revisit and adopt a library behind the existing `CostJson` boundary.
