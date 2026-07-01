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

import java.util.List;

/**
 * An aggregate over several {@link ContextCostEstimate}s — for example, one estimate per task across a
 * suite. Reports the mean reduction and the totals, so a set of measurements can be summarised without
 * exposing the individual inputs.
 *
 * @param sampleCount            number of estimates aggregated
 * @param averageReductionPercent mean {@link ContextCostEstimate#reductionPercent()} in {@code [0, 100]}
 * @param totalTokensSaved       sum of tokens saved across the sample
 * @param totalItemsAvoided      sum of items avoided across the sample
 */
public record ContextCostReport(
        int sampleCount,
        int averageReductionPercent,
        long totalTokensSaved,
        long totalItemsAvoided) {

    /**
     * Aggregates a non-empty list of estimates.
     *
     * @throws InvalidSelectionException if {@code estimates} is null or empty
     */
    public static ContextCostReport of(List<ContextCostEstimate> estimates) {
        if (estimates == null || estimates.isEmpty()) {
            throw new InvalidSelectionException("at least one estimate is required to build a report");
        }
        long reductionSum = 0;
        long tokensSaved = 0;
        long itemsAvoided = 0;
        for (ContextCostEstimate e : estimates) {
            reductionSum += e.reductionPercent();
            tokensSaved += e.tokensSaved();
            itemsAvoided += e.itemsAvoided();
        }
        int avgReduction = Math.round((float) reductionSum / estimates.size());
        return new ContextCostReport(estimates.size(), avgReduction, tokensSaved, itemsAvoided);
    }
}
