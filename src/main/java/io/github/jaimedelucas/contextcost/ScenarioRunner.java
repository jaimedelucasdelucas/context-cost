/*
 * Copyright 2026 Jaime de Lucas
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * This file is part of a public portfolio component inspired by the Romeo project.
 * The full Romeo platform remains private and is not included in this repository.
 */
package io.github.jaimedelucas.contextcost;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Runs a suite of {@link Scenario}s through a {@link ContextCostEstimator} and aggregates the results.
 * A thin orchestration layer: it adds no measurement logic of its own, it simply applies the estimator
 * to each scenario and (optionally) builds a {@link ContextCostReport}.
 */
public final class ScenarioRunner {

    private final ContextCostEstimator estimator;

    public ScenarioRunner(ContextCostEstimator estimator) {
        this.estimator = Objects.requireNonNull(estimator, "estimator must not be null");
    }

    /** A runner backed by an estimator with the illustrative default token model. */
    public static ScenarioRunner withDefaults() {
        return new ScenarioRunner(ContextCostEstimator.withDefaults());
    }

    /** Runs a single scenario. */
    public ScenarioResult run(Scenario scenario) {
        Objects.requireNonNull(scenario, "scenario must not be null");
        return new ScenarioResult(scenario.name(),
                estimator.estimate(scenario.baseline(), scenario.curated()));
    }

    /** Runs every scenario, preserving order. The returned list is unmodifiable. */
    public List<ScenarioResult> runAll(List<Scenario> scenarios) {
        Objects.requireNonNull(scenarios, "scenarios must not be null");
        List<ScenarioResult> results = new ArrayList<>(scenarios.size());
        for (Scenario scenario : scenarios) {
            results.add(run(scenario));
        }
        return List.copyOf(results);
    }

    /**
     * Runs every scenario and aggregates the estimates into a report.
     *
     * @throws InvalidSelectionException if {@code scenarios} is empty
     */
    public ContextCostReport report(List<Scenario> scenarios) {
        List<ContextCostEstimate> estimates = runAll(scenarios).stream()
                .map(ScenarioResult::estimate)
                .toList();
        return ContextCostReport.of(estimates);
    }
}
