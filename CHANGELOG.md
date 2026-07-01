# Changelog

All notable changes to this project are documented here. The format is based on
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added
- `Scenario`, `ScenarioResult`, `ScenarioRunner` — run and aggregate a suite of named measurement cases.
- `json.MiniJson` — a small, strict, dependency-free JSON reader/writer.
- `json.CostJson` — read scenarios from JSON; write results/reports as JSON.
- `cli.ContextCostCli` — a minimal command-line front end (table or `--json`), with a testable `run`.
- Package-level documentation (`package-info.java`) for all three packages.
- Architecture decision records (`docs/adr/`), usage scenarios, a richer example and a sample
  `scenarios.json`.
- Test suite expanded to 44 tests (JSON round-trips, malformed input, CLI exit codes, more edge cases).

## [0.1.0] - 2026-06-30

### Added
- `Selection` — immutable labelled item set with validation.
- `TokenModel` — configurable, deterministic per-item token weights with illustrative defaults and a
  fluent builder.
- `ContextCostEstimate` — immutable result: baseline/curated tokens, tokens saved, reduction percent,
  items avoided.
- `ContextCostEstimator` — pure estimator over a `TokenModel`, with `withDefaults()`.
- `ContextCostReport` — aggregate over many estimates (mean reduction, totals).
- `InvalidSelectionException` — meaningful unchecked exception for invalid inputs.
- JUnit 5 test suite (unit, edge and negative cases) and GitHub Actions CI.
- Apache-2.0 license, NOTICE, AUTHORS, documentation and examples.

[Unreleased]: https://github.com/jaimedelucas/context-cost/compare/v0.1.0...HEAD
[0.1.0]: https://github.com/jaimedelucas/context-cost/releases/tag/v0.1.0
