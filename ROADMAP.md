# Roadmap

`context-cost` is intentionally small. The roadmap reflects that — depth and rigour, not feature creep.

## Done (unreleased)
- ✅ A minimal CLI (`context-cost <scenarios.json> [--json]`) for quick estimates in scripts.
- ✅ JSON import/export of scenarios, results and reports (dependency-free).
- ✅ Scenario suites and aggregate reporting.

## 0.2.0 (candidate)
- A `CharacterTokenModel` strategy (estimate tokens from average characters-per-item) behind a small
  `TokenModel` interface.
- CSV export alongside JSON.

## 0.3.0 (candidate)
- Property-based tests (jqwik) asserting invariants (reduction in `[0,100]`, monotonicity).

## Explicitly out of scope (and why)
- **Item selection** — deciding *which* items to curate. That is a different, harder problem and, in the
  system that inspired this library, proprietary. This library measures; it does not select.
- **Model-specific tokenizers** — `context-cost` estimates with a deterministic model; exact
  tokenization is delegated to the caller's calibration.

## Versioning
Semantic Versioning. `0.x` while the API settles; `1.0.0` once `TokenModel` and the result types are
stable.
