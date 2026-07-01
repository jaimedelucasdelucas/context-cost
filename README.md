# context-cost

[![CI](https://github.com/jaimedelucas/context-cost/actions/workflows/ci.yml/badge.svg)](https://github.com/jaimedelucas/context-cost/actions/workflows/ci.yml)
[![License: Apache 2.0](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](LICENSE)
[![Java 17](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.org/projects/jdk/17/)
[![Version](https://img.shields.io/badge/version-0.1.0-informational.svg)](CHANGELOG.md)

A small, dependency-free Java library that estimates the **cost reduction of sending a curated subset
instead of a full corpus** — for example, giving an AI agent a handful of curated entries instead of
letting it read an entire repository.

> This repository is a public, safe component inspired by Romeo. It is designed to demonstrate
> engineering quality without exposing the proprietary Romeo platform.

## Why this exists

When you replace a large input (e.g. "read these 60 files") with a curated one (e.g. "here are the 6
relevant profiles"), you save input cost. Teams *claim* such savings constantly; far fewer **measure**
them with a fixed, honest model. `context-cost` is the measurement: a tiny, deterministic calculator you
can drop into a benchmark, a CI check, or a report.

## What problem does it solve?

It turns a vague claim ("curation saves tokens") into a reproducible number: given a baseline selection,
a curated selection, and a token model, it returns tokens saved, percentage reduction, and items
avoided — and aggregates many such measurements into a report.

## Relationship to Romeo

[Romeo](https://www.linkedin.com/in/jaimedelucas) is a private platform that serves AI coding agents
curated *Context Packages* instead of raw source, and benchmarks how much exploration that avoids.
`context-cost` is a **clean-room, generic re-implementation of one idea from that work**: the cost
arithmetic. It is independent and self-contained.

### What is intentionally **not** included

To protect Romeo's competitive advantage, this repository contains **none** of the following:

- the relevance ranking / context-selection logic (how items are *chosen*),
- the source scanner or knowledge model,
- the benchmark corpus or any tuned constants,
- prompt engineering, the private roadmap, or commercial strategy.

The token weights here are **illustrative defaults** you are meant to calibrate — not Romeo's.

## Install / run

Requires Java 17 and Maven.

```bash
mvn test          # compile + run the test suite
mvn install       # build and install the jar locally
```

## Example usage

```java
import io.github.jaimedelucas.contextcost.*;

ContextCostEstimator estimator = ContextCostEstimator.withDefaults();

ContextCostEstimate e = estimator.estimate(
        Selection.of("repository exploration", 60),   // baseline: 60 files an agent would read
        Selection.of("curated context package", 6));  // curated: 6 profiles it receives instead

e.reductionPercent(); // 98
e.tokensSaved();      // 43_900
e.itemsAvoided();     // 54
```

Calibrate the token model to your own content and tokenizer:

```java
TokenModel model = TokenModel.builder()
        .tokensPerBaselineItem(900)
        .tokensPerCuratedItem(120)
        .baseOverheadTokens(250)
        .build();
ContextCostEstimator estimator = new ContextCostEstimator(model);
```

Aggregate a suite of measurements:

```java
ContextCostReport report = ContextCostReport.of(List.of(e1, e2, e3));
report.averageReductionPercent();
```

Run a suite of named scenarios:

```java
List<Scenario> scenarios = List.of(
        Scenario.of("feature lookup", 58, 6),
        Scenario.of("impact analysis", 72, 8));
ContextCostReport report = ScenarioRunner.withDefaults().report(scenarios);
```

See [`examples/`](examples/) for runnable snippets and a sample [`scenarios.json`](examples/scenarios.json).

## Command line & JSON

Estimate a JSON file of scenarios from the shell (the bundled CLI):

```bash
context-cost examples/scenarios.json          # human-readable table
context-cost examples/scenarios.json --json    # machine-readable JSON
```

Read scenarios and write results/reports as JSON in code via `CostJson` (backed by a small,
dependency-free reader/writer):

```java
List<Scenario> scenarios = CostJson.readScenarios(json);
String resultsJson = CostJson.writeResults(results);
String reportJson  = CostJson.writeReport(report);
```

## Architecture

Five small, immutable types and one pure service. See [`docs/architecture.md`](docs/architecture.md).

```
Selection (baseline) ─┐
                      ├─▶ ContextCostEstimator(TokenModel) ─▶ ContextCostEstimate ─▶ ContextCostReport
Selection (curated)  ─┘
```

## Testing

`mvn test` runs the JUnit 5 suite (unit, edge and negative cases). CI runs it on every push via GitHub
Actions ([`.github/workflows/ci.yml`](.github/workflows/ci.yml)).

## Documentation

- [`docs/architecture.md`](docs/architecture.md) — components and data flow
- [`docs/design-decisions.md`](docs/design-decisions.md) — why it is shaped this way
- [`docs/usage-scenarios.md`](docs/usage-scenarios.md) — CI gate, benchmarking, dashboards, CLI
- [`docs/adr/`](docs/adr/) — architecture decision records
- [`docs/limitations.md`](docs/limitations.md) — what it does and does not claim

## Roadmap

See [`ROADMAP.md`](ROADMAP.md).

## License

[Apache License 2.0](LICENSE). See [`NOTICE`](NOTICE).

## Author

**Jaime de Lucas**
LinkedIn: https://www.linkedin.com/in/jaimedelucas
Email: jaimedelucas@gmail.com
