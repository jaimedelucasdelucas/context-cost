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
package io.github.jaimedelucas.contextcost.json;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MiniJsonTest {

    @Test
    void parsesPrimitives() {
        assertThat(MiniJson.parse("42")).isEqualTo(42.0);
        assertThat(MiniJson.parse("-3.5")).isEqualTo(-3.5);
        assertThat(MiniJson.parse("\"hi\"")).isEqualTo("hi");
        assertThat(MiniJson.parse("true")).isEqualTo(true);
        assertThat(MiniJson.parse("false")).isEqualTo(false);
        assertThat(MiniJson.parse("null")).isNull();
    }

    @Test
    @SuppressWarnings("unchecked")
    void parsesObjectsAndArrays() {
        Object parsed = MiniJson.parse("{ \"a\": 1, \"b\": [true, \"x\"] }");
        Map<String, Object> map = (Map<String, Object>) parsed;
        assertThat(map.get("a")).isEqualTo(1.0);
        assertThat((List<Object>) map.get("b")).containsExactly(true, "x");
    }

    @Test
    void parsesStringEscapes() {
        assertThat(MiniJson.parse("\"line\\nbreak\\t\\u0041\"")).isEqualTo("line\nbreak\tA");
    }

    @Test
    void roundTripsThroughWrite() {
        Map<String, Object> object = new LinkedHashMap<>();
        object.put("name", "feature lookup");
        object.put("baseline", 60);
        object.put("curated", 6);
        String json = MiniJson.write(object);
        assertThat(json).isEqualTo("{\"name\":\"feature lookup\",\"baseline\":60,\"curated\":6}");
        assertThat(MiniJson.parse(json)).isEqualTo(new LinkedHashMap<>(Map.of(
                "name", "feature lookup", "baseline", 60.0, "curated", 6.0)));
    }

    @Test
    void writesIntegralDoublesWithoutDecimalPoint() {
        assertThat(MiniJson.write(43_900.0)).isEqualTo("43900");
        assertThat(MiniJson.write(3.5)).isEqualTo("3.5");
    }

    @Test
    void rejectsTrailingContent() {
        assertThatThrownBy(() -> MiniJson.parse("{} junk")).isInstanceOf(JsonException.class)
                .hasMessageContaining("trailing");
    }

    @Test
    void rejectsUnterminatedString() {
        assertThatThrownBy(() -> MiniJson.parse("\"oops")).isInstanceOf(JsonException.class);
    }

    @Test
    void rejectsMalformedStructure() {
        assertThatThrownBy(() -> MiniJson.parse("{\"a\" 1}")).isInstanceOf(JsonException.class);
        assertThatThrownBy(() -> MiniJson.parse("[1,]")).isInstanceOf(JsonException.class);
        assertThatThrownBy(() -> MiniJson.parse("nul")).isInstanceOf(JsonException.class);
    }

    @Test
    void rejectsNullInput() {
        assertThatThrownBy(() -> MiniJson.parse(null)).isInstanceOf(JsonException.class);
    }
}
