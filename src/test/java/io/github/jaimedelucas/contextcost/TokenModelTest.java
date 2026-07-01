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

class TokenModelTest {

    @Test
    void exposesIllustrativeDefaults() {
        TokenModel m = TokenModel.defaults();
        assertThat(m.tokensPerBaselineItem()).isPositive();
        assertThat(m.tokensPerCuratedItem()).isPositive();
        assertThat(m.baseOverheadTokens()).isNotNegative();
    }

    @Test
    void buildsCustomModel() {
        TokenModel m = TokenModel.builder()
                .tokensPerBaselineItem(1000)
                .tokensPerCuratedItem(100)
                .baseOverheadTokens(0)
                .build();
        assertThat(m.tokensPerBaselineItem()).isEqualTo(1000);
        assertThat(m.tokensPerCuratedItem()).isEqualTo(100);
        assertThat(m.baseOverheadTokens()).isZero();
    }

    @Test
    void rejectsNonPositiveBaselineWeight() {
        assertThatThrownBy(() -> TokenModel.builder().tokensPerBaselineItem(0).build())
                .isInstanceOf(InvalidSelectionException.class)
                .hasMessageContaining("tokensPerBaselineItem");
    }

    @Test
    void rejectsNonPositiveCuratedWeight() {
        assertThatThrownBy(() -> TokenModel.builder().tokensPerCuratedItem(-5).build())
                .isInstanceOf(InvalidSelectionException.class)
                .hasMessageContaining("tokensPerCuratedItem");
    }

    @Test
    void rejectsNegativeOverhead() {
        assertThatThrownBy(() -> TokenModel.builder().baseOverheadTokens(-1).build())
                .isInstanceOf(InvalidSelectionException.class)
                .hasMessageContaining("baseOverheadTokens");
    }
}
