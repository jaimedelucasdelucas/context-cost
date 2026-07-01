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

/**
 * Estimates the cost reduction of sending a curated subset instead of a full corpus.
 *
 * <h2>Core types</h2>
 * <ul>
 *   <li>{@link io.github.jaimedelucas.contextcost.Selection} — an immutable labelled item set.</li>
 *   <li>{@link io.github.jaimedelucas.contextcost.TokenModel} — configurable per-item token weights.</li>
 *   <li>{@link io.github.jaimedelucas.contextcost.ContextCostEstimator} — the pure estimator.</li>
 *   <li>{@link io.github.jaimedelucas.contextcost.ContextCostEstimate} — the immutable result.</li>
 *   <li>{@link io.github.jaimedelucas.contextcost.Scenario} /
 *       {@link io.github.jaimedelucas.contextcost.ScenarioRunner} — run and aggregate a suite.</li>
 *   <li>{@link io.github.jaimedelucas.contextcost.ContextCostReport} — aggregate metrics.</li>
 * </ul>
 *
 * <h2>Scope</h2>
 * This library <em>measures</em> a curation you already have. It does <strong>not</strong> decide which
 * items to curate — that selection logic is intentionally out of scope.
 */
package io.github.jaimedelucas.contextcost;
