# ADR 0001 — Immutable record value types

- **Status:** accepted
- **Date:** 2026-07-01

## Context

The library passes small data objects around (selections, estimates, results, reports). They need value
equality, safe sharing, and self-validation.

## Decision

Model them as Java `record`s (`Selection`, `ContextCostEstimate`, `ScenarioResult`, `ContextCostReport`,
`Scenario`), with validation in the compact constructor where needed. Use a `final` class with a builder
only where defaults and fluent construction add value (`TokenModel`).

## Consequences

- Free, correct `equals`/`hashCode`/`toString`; immutable and thread-safe by construction.
- Validation lives next to the data it guards.
- Records cannot extend classes — acceptable here, as these are pure data.
