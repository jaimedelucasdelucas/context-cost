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
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SelectionTest {

    @Test
    void createsSelectionWithLabelAndCount() {
        Selection s = Selection.of("repository exploration", 60);
        assertThat(s.label()).isEqualTo("repository exploration");
        assertThat(s.itemCount()).isEqualTo(60);
    }

    @Test
    void allowsZeroItems() {
        assertThat(Selection.of("empty", 0).itemCount()).isZero();
    }

    @Test
    void rejectsBlankLabel() {
        assertThatThrownBy(() -> Selection.of("  ", 1))
                .isInstanceOf(InvalidSelectionException.class)
                .hasMessageContaining("label");
    }

    @Test
    void rejectsNegativeCount() {
        assertThatThrownBy(() -> Selection.of("x", -1))
                .isInstanceOf(InvalidSelectionException.class)
                .hasMessageContaining("itemCount");
    }
}
