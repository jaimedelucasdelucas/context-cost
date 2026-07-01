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

class ContextCostReportTest {

    @Test
    void aggregatesEstimatesIntoMeansAndTotals() {
        ContextCostReport report = ContextCostReport.of(List.of(
                new ContextCostEstimate(45_000, 1_100, 43_900, 98, 54),
                new ContextCostEstimate(10_000, 200, 9_800, 90, 8)));

        assertThat(report.sampleCount()).isEqualTo(2);
        assertThat(report.averageReductionPercent()).isEqualTo(94); // round((98 + 90) / 2)
        assertThat(report.totalTokensSaved()).isEqualTo(53_700);
        assertThat(report.totalItemsAvoided()).isEqualTo(62);
    }

    @Test
    void rejectsEmptySample() {
        assertThatThrownBy(() -> ContextCostReport.of(List.of()))
                .isInstanceOf(InvalidSelectionException.class)
                .hasMessageContaining("at least one estimate");
    }

    @Test
    void rejectsNullSample() {
        assertThatThrownBy(() -> ContextCostReport.of(null))
                .isInstanceOf(InvalidSelectionException.class);
    }
}
