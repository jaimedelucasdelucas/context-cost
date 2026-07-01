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

/**
 * The immutable result of comparing a baseline against a curated selection under a {@link TokenModel}.
 *
 * @param baselineTokens   estimated tokens to send the whole baseline
 * @param curatedTokens    estimated tokens to send the curated subset (including the fixed overhead)
 * @param tokensSaved      {@code baselineTokens - curatedTokens}, never negative
 * @param reductionPercent {@code tokensSaved / baselineTokens} as a whole percent in {@code [0, 100]}
 * @param itemsAvoided     items in the baseline not present in the curated subset, never negative
 */
public record ContextCostEstimate(
        long baselineTokens,
        long curatedTokens,
        long tokensSaved,
        int reductionPercent,
        int itemsAvoided) {

    /** True when the curated selection is estimated to cost less than the baseline. */
    public boolean isReduction() {
        return tokensSaved > 0;
    }
}
