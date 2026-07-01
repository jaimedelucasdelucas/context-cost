# Usage scenarios

Concrete ways `context-cost` is useful. All inputs below are illustrative.

## 1. A CI budget gate

Fail the build if a change makes a curated context noticeably larger (a regression in curation quality).

```java
ContextCostEstimate e = ContextCostEstimator.withDefaults()
        .estimate(Selection.of("baseline", baselineCount), Selection.of("curated", curatedCount));
if (e.reductionPercent() < 80) {
    throw new IllegalStateException("context reduction dropped to " + e.reductionPercent() + "%");
}
```

## 2. Benchmarking a curation strategy

Run a suite of scenarios and track the aggregate over time.

```java
ContextCostReport report = ScenarioRunner.withDefaults().report(scenarios);
System.out.println("avg reduction: " + report.averageReductionPercent() + "%");
```

## 3. Feeding a dashboard

Export results/report as JSON for a dashboard or a spreadsheet.

```java
String json = CostJson.writeResults(results);   // array of per-scenario rows
String summary = CostJson.writeReport(report);   // aggregate object
```

## 4. From the command line

```bash
context-cost examples/scenarios.json          # table
context-cost examples/scenarios.json --json    # machine-readable
```

## What this is not

It does not choose *which* items to curate, call any model, or read your repository. It prices a curation
you provide. See [`limitations.md`](limitations.md).
