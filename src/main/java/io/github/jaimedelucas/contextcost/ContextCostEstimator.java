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

import java.util.Objects;

/**
 * Estimates the cost reduction of sending a curated subset instead of a full baseline, under a fixed
 * {@link TokenModel}. Pure and deterministic: the same inputs always produce the same estimate, so
 * results are reproducible and easy to test.
 *
 * <p>This is a generic measurement utility. It does <strong>not</strong> decide <em>which</em> items to
 * curate — that selection logic is out of scope (and, in the system that inspired this library, private).
 *
 * <pre>{@code
 * ContextCostEstimator estimator = ContextCostEstimator.withDefaults();
 * ContextCostEstimate e = estimator.estimate(
 *         Selection.of("repository exploration", 60),
 *         Selection.of("curated context package", 6));
 * e.reductionPercent(); // e.g. 96
 * }</pre>
 */
public final class ContextCostEstimator {

    private final TokenModel model;

    public ContextCostEstimator(TokenModel model) {
        this.model = Objects.requireNonNull(model, "model must not be null");
    }

    /** An estimator using the illustrative default {@link TokenModel}. */
    public static ContextCostEstimator withDefaults() {
        return new ContextCostEstimator(TokenModel.defaults());
    }

    /**
     * Estimates the cost of {@code curated} relative to {@code baseline}.
     *
     * @throws NullPointerException if either selection is {@code null}
     */
    public ContextCostEstimate estimate(Selection baseline, Selection curated) {
        Objects.requireNonNull(baseline, "baseline must not be null");
        Objects.requireNonNull(curated, "curated must not be null");

        long baselineTokens = (long) baseline.itemCount() * model.tokensPerBaselineItem();
        long curatedTokens = (long) curated.itemCount() * model.tokensPerCuratedItem()
                + model.baseOverheadTokens();

        long tokensSaved = Math.max(0, baselineTokens - curatedTokens);
        int reductionPercent = baselineTokens == 0
                ? 0
                : (int) Math.round(100.0 * tokensSaved / baselineTokens);
        int itemsAvoided = Math.max(0, baseline.itemCount() - curated.itemCount());

        return new ContextCostEstimate(baselineTokens, curatedTokens, tokensSaved,
                reductionPercent, itemsAvoided);
    }

    public TokenModel tokenModel() {
        return model;
    }
}
