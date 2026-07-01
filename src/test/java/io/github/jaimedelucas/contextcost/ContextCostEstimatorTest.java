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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

class ContextCostEstimatorTest {

    private final ContextCostEstimator estimator = ContextCostEstimator.withDefaults();

    @Test
    void estimatesReductionForACuratedSubset() {
        // defaults: 750 baseline / 150 curated / 200 overhead
        ContextCostEstimate e = estimator.estimate(
                Selection.of("repository exploration", 60),
                Selection.of("curated context package", 6));

        assertThat(e.baselineTokens()).isEqualTo(45_000); // 60 * 750
        assertThat(e.curatedTokens()).isEqualTo(1_100);   // 6 * 150 + 200
        assertThat(e.tokensSaved()).isEqualTo(43_900);
        assertThat(e.reductionPercent()).isEqualTo(98);   // round(43900 / 45000)
        assertThat(e.itemsAvoided()).isEqualTo(54);
        assertThat(e.isReduction()).isTrue();
    }

    @Test
    void honoursACustomTokenModel() {
        ContextCostEstimator custom = new ContextCostEstimator(TokenModel.builder()
                .tokensPerBaselineItem(1000).tokensPerCuratedItem(100).baseOverheadTokens(0).build());

        ContextCostEstimate e = custom.estimate(Selection.of("base", 10), Selection.of("curated", 2));

        assertThat(e.baselineTokens()).isEqualTo(10_000);
        assertThat(e.curatedTokens()).isEqualTo(200);
        assertThat(e.reductionPercent()).isEqualTo(98);
        assertThat(e.itemsAvoided()).isEqualTo(8);
    }

    @Test
    void reportsNoReductionWhenCuratedCostsMore() {
        ContextCostEstimate e = estimator.estimate(Selection.of("base", 2), Selection.of("curated", 10));

        assertThat(e.tokensSaved()).isZero();
        assertThat(e.reductionPercent()).isZero();
        assertThat(e.itemsAvoided()).isZero();
        assertThat(e.isReduction()).isFalse();
    }

    @Test
    void handlesEmptyBaselineWithoutDivisionByZero() {
        ContextCostEstimate e = estimator.estimate(Selection.of("empty", 0), Selection.of("curated", 0));
        assertThat(e.reductionPercent()).isZero();
        assertThat(e.tokensSaved()).isZero();
    }

    @Test
    void rejectsNullSelections() {
        assertThatNullPointerException().isThrownBy(
                () -> estimator.estimate(null, Selection.of("c", 1)));
        assertThatNullPointerException().isThrownBy(
                () -> estimator.estimate(Selection.of("b", 1), null));
    }
}
