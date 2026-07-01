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
 * A simple, deterministic estimate of how many tokens an item costs, depending on whether it belongs to
 * the <em>baseline</em> (e.g. a whole source file the consumer would otherwise read) or to the
 * <em>curated</em> subset (e.g. a compact profile), plus a fixed per-request overhead.
 *
 * <p>The default weights are <strong>illustrative</strong> and intended to be calibrated to your own
 * tokenizer and content. They are deliberately round, generic numbers — not derived from any specific
 * system's tuning. Build a custom model with {@link #builder()}.
 */
public final class TokenModel {

    private final int tokensPerBaselineItem;
    private final int tokensPerCuratedItem;
    private final int baseOverheadTokens;

    private TokenModel(Builder builder) {
        if (builder.tokensPerBaselineItem <= 0) {
            throw new InvalidSelectionException("tokensPerBaselineItem must be > 0");
        }
        if (builder.tokensPerCuratedItem <= 0) {
            throw new InvalidSelectionException("tokensPerCuratedItem must be > 0");
        }
        if (builder.baseOverheadTokens < 0) {
            throw new InvalidSelectionException("baseOverheadTokens must be >= 0");
        }
        this.tokensPerBaselineItem = builder.tokensPerBaselineItem;
        this.tokensPerCuratedItem = builder.tokensPerCuratedItem;
        this.baseOverheadTokens = builder.baseOverheadTokens;
    }

    /** Illustrative defaults (calibrate to your own content/tokenizer). */
    public static TokenModel defaults() {
        return builder().build();
    }

    public static Builder builder() {
        return new Builder();
    }

    public int tokensPerBaselineItem() {
        return tokensPerBaselineItem;
    }

    public int tokensPerCuratedItem() {
        return tokensPerCuratedItem;
    }

    public int baseOverheadTokens() {
        return baseOverheadTokens;
    }

    /** Fluent builder with illustrative, configurable defaults. */
    public static final class Builder {
        private int tokensPerBaselineItem = 750;
        private int tokensPerCuratedItem = 150;
        private int baseOverheadTokens = 200;

        public Builder tokensPerBaselineItem(int value) {
            this.tokensPerBaselineItem = value;
            return this;
        }

        public Builder tokensPerCuratedItem(int value) {
            this.tokensPerCuratedItem = value;
            return this;
        }

        public Builder baseOverheadTokens(int value) {
            this.baseOverheadTokens = value;
            return this;
        }

        public TokenModel build() {
            return new TokenModel(this);
        }
    }
}
