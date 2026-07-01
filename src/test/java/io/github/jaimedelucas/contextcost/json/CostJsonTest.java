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
package io.github.jaimedelucas.contextcost.json;

import io.github.jaimedelucas.contextcost.ContextCostReport;
import io.github.jaimedelucas.contextcost.Scenario;
import io.github.jaimedelucas.contextcost.ScenarioRunner;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CostJsonTest {

    @Test
    void readsScenariosFromJsonArray() {
        List<Scenario> scenarios = CostJson.readScenarios(
                "[{\"name\":\"a\",\"baseline\":60,\"curated\":6},{\"name\":\"b\",\"baseline\":40,\"curated\":5}]");
        assertThat(scenarios).hasSize(2);
        assertThat(scenarios.get(0).name()).isEqualTo("a");
        assertThat(scenarios.get(1).baseline().itemCount()).isEqualTo(40);
    }

    @Test
    @SuppressWarnings("unchecked")
    void writesReportAsFlatJson() {
        ContextCostReport report = ScenarioRunner.withDefaults().report(List.of(Scenario.of("a", 60, 6)));
        String json = CostJson.writeReport(report);
        Map<String, Object> parsed = (Map<String, Object>) MiniJson.parse(json);
        assertThat(parsed).containsKeys("sampleCount", "averageReductionPercent",
                "totalTokensSaved", "totalItemsAvoided");
        assertThat(parsed.get("sampleCount")).isEqualTo(1.0);
    }

    @Test
    void writesResultsAsJsonArray() {
        var results = ScenarioRunner.withDefaults().runAll(List.of(Scenario.of("a", 60, 6)));
        String json = CostJson.writeResults(results);
        assertThat(MiniJson.parse(json)).isInstanceOf(List.class);
        assertThat(json).contains("\"scenario\":\"a\"").contains("\"reductionPercent\":98");
    }

    @Test
    void rejectsNonArrayRoot() {
        assertThatThrownBy(() -> CostJson.readScenarios("{}"))
                .isInstanceOf(JsonException.class).hasMessageContaining("array");
    }

    @Test
    void rejectsMissingOrWrongTypedFields() {
        assertThatThrownBy(() -> CostJson.readScenarios("[{\"name\":\"a\",\"baseline\":60}]"))
                .isInstanceOf(JsonException.class).hasMessageContaining("curated");
        assertThatThrownBy(() -> CostJson.readScenarios("[{\"name\":\"a\",\"baseline\":\"x\",\"curated\":1}]"))
                .isInstanceOf(JsonException.class).hasMessageContaining("baseline");
        assertThatThrownBy(() -> CostJson.readScenarios("[{\"name\":\"a\",\"baseline\":1.5,\"curated\":1}]"))
                .isInstanceOf(JsonException.class).hasMessageContaining("integer");
    }
}
