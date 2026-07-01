# Design decisions

Short rationale for the choices that shaped the API.

## Records for value types
`Selection`, `ContextCostEstimate` and `ContextCostReport` are records: they are pure data with value
semantics, so the language-provided equality, hashing and `toString` are exactly what we want, and the
compact constructor is a natural place for validation.

## A class (not a record) for `TokenModel`
`TokenModel` uses a `Builder` with sensible, *illustrative* defaults. A builder reads better than a
4-argument constructor at call sites and makes adding future strategies non-breaking. The defaults are
generic round numbers you are expected to calibrate — never values copied from another system.

## A pure estimator
`ContextCostEstimator` is a function object: construct it with a `TokenModel`, then call `estimate`.
Purity makes it reproducible and trivially testable, and keeps the door open for alternative token
models without touching call sites.

## Unchecked exception for invalid input
Invalid inputs (blank label, negative count, non-positive weights) are programming errors, so
`InvalidSelectionException` is unchecked. Messages name the offending field to make misuse obvious.

## `long` token counts
Token totals can exceed `int` range for large baselines, so counts are `long`. `reductionPercent` is an
`int` in `[0, 100]` because a whole percent is the right resolution for a headline figure.

## What was deliberately left out
Item selection, model-specific tokenization, persistence and configuration frameworks — see
[`limitations.md`](limitations.md) and [`ROADMAP.md`](../ROADMAP.md). Keeping the surface small is a
feature.
