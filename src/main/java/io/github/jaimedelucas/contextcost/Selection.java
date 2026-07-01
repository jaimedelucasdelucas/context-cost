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
 * An immutable description of a set of items considered for a task: a human-readable {@code label} and
 * the number of items it contains. A {@code Selection} carries no cost itself — cost is derived by a
 * {@link TokenModel} — so the same selection can be priced under different assumptions.
 *
 * @param label     a non-blank description, e.g. "repository exploration" or "curated context package"
 * @param itemCount the number of items, never negative
 */
public record Selection(String label, int itemCount) {

    public Selection {
        if (label == null || label.isBlank()) {
            throw new InvalidSelectionException("label must not be blank");
        }
        if (itemCount < 0) {
            throw new InvalidSelectionException("itemCount must be >= 0, but was " + itemCount);
        }
    }

    /** Factory mirroring the record canonical constructor, for fluent call sites. */
    public static Selection of(String label, int itemCount) {
        return new Selection(label, itemCount);
    }
}
