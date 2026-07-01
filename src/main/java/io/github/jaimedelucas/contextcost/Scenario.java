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
 * A named measurement case: a {@code baseline} selection compared against a {@code curated} one. A list
 * of scenarios is the natural input to a {@link ScenarioRunner}, so a whole suite can be estimated and
 * aggregated at once.
 *
 * @param name     a non-blank, human-readable scenario name
 * @param baseline the full set an item consumer would otherwise process
 * @param curated  the curated subset offered instead
 */
public record Scenario(String name, Selection baseline, Selection curated) {

    public Scenario {
        if (name == null || name.isBlank()) {
            throw new InvalidSelectionException("scenario name must not be blank");
        }
        Objects.requireNonNull(baseline, "baseline must not be null");
        Objects.requireNonNull(curated, "curated must not be null");
    }

    /**
     * Convenience factory that derives the two selections from item counts, labelling each after the
     * scenario.
     */
    public static Scenario of(String name, int baselineItems, int curatedItems) {
        if (name == null || name.isBlank()) {
            throw new InvalidSelectionException("scenario name must not be blank");
        }
        return new Scenario(name,
                Selection.of(name + " (baseline)", baselineItems),
                Selection.of(name + " (curated)", curatedItems));
    }
}
