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
package examples;

import io.github.jaimedelucas.contextcost.ContextCostEstimate;
import io.github.jaimedelucas.contextcost.ContextCostEstimator;
import io.github.jaimedelucas.contextcost.ContextCostReport;
import io.github.jaimedelucas.contextcost.Selection;
import io.github.jaimedelucas.contextcost.TokenModel;

import java.util.List;

/**
 * A runnable illustration of the library. Compile against the built jar, e.g.:
 *
 * <pre>{@code
 *   mvn -q package
 *   javac -cp target/context-cost-0.1.0.jar examples/QuickStart.java -d target/examples
 *   java  -cp target/context-cost-0.1.0.jar;target/examples examples.QuickStart   (use : on Linux/macOS)
 * }</pre>
 */
public final class QuickStart {

    public static void main(String[] args) {
        // 1. Default estimate: 60 files an agent would read vs 6 curated profiles.
        ContextCostEstimator estimator = ContextCostEstimator.withDefaults();
        ContextCostEstimate e = estimator.estimate(
                Selection.of("repository exploration", 60),
                Selection.of("curated context package", 6));
        System.out.printf("reduction=%d%%  saved=%d tokens  avoided=%d items%n",
                e.reductionPercent(), e.tokensSaved(), e.itemsAvoided());

        // 2. Calibrated model.
        ContextCostEstimator calibrated = new ContextCostEstimator(TokenModel.builder()
                .tokensPerBaselineItem(900).tokensPerCuratedItem(120).baseOverheadTokens(250).build());
        ContextCostEstimate e2 = calibrated.estimate(
                Selection.of("baseline", 40), Selection.of("curated", 5));

        // 3. Aggregate a small suite.
        ContextCostReport report = ContextCostReport.of(List.of(e, e2));
        System.out.printf("suite: %d samples, avg reduction=%d%%, total saved=%d tokens%n",
                report.sampleCount(), report.averageReductionPercent(), report.totalTokensSaved());
    }

    private QuickStart() {
    }
}
