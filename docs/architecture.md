# Architecture

`context-cost` is deliberately tiny: five immutable value types and one pure service. There is no
framework, no I/O, and no global state — which is what makes it trivial to test and reason about.

## Components

```mermaid
flowchart LR
    B["Selection<br/>(baseline)"] --> E
    C["Selection<br/>(curated)"] --> E
    M["TokenModel<br/>(weights)"] --> E
    E["ContextCostEstimator<br/>estimate()"] --> R["ContextCostEstimate<br/>saved · reduction% · avoided"]
    R --> A["ContextCostReport<br/>aggregate(of)"]
```

| Type | Responsibility |
|------|----------------|
| `Selection` | An immutable labelled item set; validates its own invariants. |
| `TokenModel` | Deterministic per-item token weights + overhead; built via a fluent `Builder`. |
| `ContextCostEstimator` | A pure function: `(baseline, curated) → estimate`, under one `TokenModel`. |
| `ContextCostEstimate` | The immutable result (tokens, saved, reduction %, items avoided). |
| `ContextCostReport` | Aggregates many estimates into means and totals. |
| `InvalidSelectionException` | Signals invalid input (programming error). |

## Data flow

1. Build (or take the default) `TokenModel`.
2. Describe the `baseline` and `curated` selections.
3. `ContextCostEstimator.estimate(...)` returns a `ContextCostEstimate` (pure, deterministic).
4. Optionally aggregate a list of estimates into a `ContextCostReport`.

## Design properties

- **Immutability** — value types are records / final; results are safe to share.
- **Purity** — the estimator has no side effects; identical inputs give identical outputs.
- **Single responsibility** — measurement only; selection is out of scope (and the SRP boundary is the
  whole point).
- **Dependency-free** — no runtime dependencies; only JUnit/AssertJ in test scope.
