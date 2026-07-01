# ADR 0004 — A small hand-written JSON reader/writer

- **Status:** accepted
- **Date:** 2026-07-01

## Context

The CLI and exporters need to read a scenarios file and write results. That is the only JSON need.

## Decision

Implement a minimal, strict reader/writer (`MiniJson`) covering objects, arrays, strings, numbers,
booleans and null, behind a domain mapping (`CostJson`). Reject malformed input with `JsonException`.

## Consequences

- Keeps the library dependency-free (ADR 0002).
- The parser is small and fully tested (valid, malformed, escapes, edge cases).
- It is intentionally not a general-purpose JSON library; if requirements grow, swap the implementation
  behind `CostJson` without changing callers.
