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

import io.github.jaimedelucas.contextcost.ContextCostEstimate;
import io.github.jaimedelucas.contextcost.ContextCostReport;
import io.github.jaimedelucas.contextcost.Scenario;
import io.github.jaimedelucas.contextcost.ScenarioResult;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Maps the library's value types to and from JSON, using {@link MiniJson}.
 *
 * <p>Scenarios are read from an array of flat objects:
 * <pre>{@code
 * [ { "name": "feature lookup", "baseline": 60, "curated": 6 }, ... ]
 * }</pre>
 * Results and reports are written as JSON for dashboards or downstream tooling.
 */
public final class CostJson {

    private CostJson() {
    }

    /**
     * Reads a list of {@link Scenario}s from a JSON array.
     *
     * @throws JsonException if the JSON is malformed or a scenario field is missing or of the wrong type
     */
    public static List<Scenario> readScenarios(String json) {
        Object root = MiniJson.parse(json);
        if (!(root instanceof List<?> array)) {
            throw new JsonException("expected a JSON array of scenarios");
        }
        List<Scenario> scenarios = new ArrayList<>(array.size());
        for (Object element : array) {
            if (!(element instanceof Map<?, ?> object)) {
                throw new JsonException("each scenario must be a JSON object");
            }
            scenarios.add(Scenario.of(
                    requireString(object, "name"),
                    requireInt(object, "baseline"),
                    requireInt(object, "curated")));
        }
        return List.copyOf(scenarios);
    }

    /** Serialises a report as a flat JSON object. */
    public static String writeReport(ContextCostReport report) {
        Map<String, Object> object = new LinkedHashMap<>();
        object.put("sampleCount", report.sampleCount());
        object.put("averageReductionPercent", report.averageReductionPercent());
        object.put("totalTokensSaved", report.totalTokensSaved());
        object.put("totalItemsAvoided", report.totalItemsAvoided());
        return MiniJson.write(object);
    }

    /** Serialises scenario results as a JSON array of flat objects. */
    public static String writeResults(List<ScenarioResult> results) {
        List<Object> array = new ArrayList<>(results.size());
        for (ScenarioResult result : results) {
            ContextCostEstimate e = result.estimate();
            Map<String, Object> object = new LinkedHashMap<>();
            object.put("scenario", result.scenario());
            object.put("baselineTokens", e.baselineTokens());
            object.put("curatedTokens", e.curatedTokens());
            object.put("tokensSaved", e.tokensSaved());
            object.put("reductionPercent", e.reductionPercent());
            object.put("itemsAvoided", e.itemsAvoided());
            array.add(object);
        }
        return MiniJson.write(array);
    }

    private static String requireString(Map<?, ?> object, String key) {
        Object value = object.get(key);
        if (!(value instanceof String s) || s.isBlank()) {
            throw new JsonException("field '" + key + "' must be a non-blank string");
        }
        return s;
    }

    private static int requireInt(Map<?, ?> object, String key) {
        Object value = object.get(key);
        if (!(value instanceof Number number)) {
            throw new JsonException("field '" + key + "' must be a number");
        }
        double d = number.doubleValue();
        if (d != Math.rint(d)) {
            throw new JsonException("field '" + key + "' must be an integer");
        }
        if (d < Integer.MIN_VALUE || d > Integer.MAX_VALUE) {
            throw new JsonException("field '" + key + "' is out of int range");
        }
        return (int) d;
    }
}
