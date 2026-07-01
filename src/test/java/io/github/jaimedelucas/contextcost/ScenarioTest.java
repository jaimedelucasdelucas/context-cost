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

class ScenarioTest {

    @Test
    void buildsBaselineAndCuratedSelectionsFromCounts() {
        Scenario s = Scenario.of("feature lookup", 60, 6);
        assertThat(s.name()).isEqualTo("feature lookup");
        assertThat(s.baseline().itemCount()).isEqualTo(60);
        assertThat(s.curated().itemCount()).isEqualTo(6);
        assertThat(s.baseline().label()).contains("feature lookup");
    }

    @Test
    void rejectsBlankName() {
        assertThatThrownBy(() -> Scenario.of(" ", 1, 1))
                .isInstanceOf(InvalidSelectionException.class)
                .hasMessageContaining("name");
    }

    @Test
    void rejectsNullSelectionsInCanonicalConstructor() {
        assertThatThrownBy(() -> new Scenario("x", null, Selection.of("c", 1)))
                .isInstanceOf(NullPointerException.class);
    }
}
