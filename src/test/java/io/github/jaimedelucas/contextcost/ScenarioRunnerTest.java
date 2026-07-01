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

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ScenarioRunnerTest {

    private final ScenarioRunner runner = ScenarioRunner.withDefaults();

    @Test
    void runsASingleScenario() {
        ScenarioResult r = runner.run(Scenario.of("lookup", 60, 6));
        assertThat(r.scenario()).isEqualTo("lookup");
        assertThat(r.estimate().reductionPercent()).isEqualTo(98);
    }

    @Test
    void runsAllScenariosPreservingOrder() {
        List<ScenarioResult> results = runner.runAll(List.of(
                Scenario.of("a", 60, 6),
                Scenario.of("b", 40, 5)));
        assertThat(results).extracting(ScenarioResult::scenario).containsExactly("a", "b");
    }

    @Test
    void returnedResultsAreUnmodifiable() {
        List<ScenarioResult> results = runner.runAll(List.of(Scenario.of("a", 10, 1)));
        assertThatThrownBy(() -> results.add(null)).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void aggregatesScenariosIntoAReport() {
        ContextCostReport report = runner.report(List.of(
                Scenario.of("a", 60, 6),
                Scenario.of("b", 40, 5)));
        assertThat(report.sampleCount()).isEqualTo(2);
        assertThat(report.averageReductionPercent()).isBetween(0, 100);
        assertThat(report.totalItemsAvoided()).isEqualTo(54 + 35);
    }

    @Test
    void rejectsEmptyScenarioListForReport() {
        assertThatThrownBy(() -> runner.report(List.of()))
                .isInstanceOf(InvalidSelectionException.class);
    }
}
