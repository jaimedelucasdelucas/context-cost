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
package io.github.jaimedelucas.contextcost.cli;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

class ContextCostCliTest {

    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private final ByteArrayOutputStream err = new ByteArrayOutputStream();

    private int run(String... args) {
        return ContextCostCli.run(args,
                new PrintStream(out, true, StandardCharsets.UTF_8),
                new PrintStream(err, true, StandardCharsets.UTF_8));
    }

    private Path writeScenarios(Path dir, String content) throws Exception {
        Path file = dir.resolve("scenarios.json");
        Files.writeString(file, content);
        return file;
    }

    @Test
    void printsATableForValidScenarios(@TempDir Path dir) throws Exception {
        Path file = writeScenarios(dir,
                "[{\"name\":\"a\",\"baseline\":60,\"curated\":6},{\"name\":\"b\",\"baseline\":40,\"curated\":5}]");

        int code = run(file.toString());

        assertThat(code).isZero();
        assertThat(out.toString(StandardCharsets.UTF_8))
                .contains("scenario").contains("a").contains("b").contains("TOTAL");
    }

    @Test
    void printsJsonWithFlag(@TempDir Path dir) throws Exception {
        Path file = writeScenarios(dir, "[{\"name\":\"a\",\"baseline\":60,\"curated\":6}]");

        int code = run(file.toString(), "--json");

        assertThat(code).isZero();
        assertThat(out.toString(StandardCharsets.UTF_8))
                .contains("\"scenario\":\"a\"").contains("\"averageReductionPercent\"");
    }

    @Test
    void returnsTwoOnMissingFile(@TempDir Path dir) {
        int code = run(dir.resolve("does-not-exist.json").toString());
        assertThat(code).isEqualTo(2);
        assertThat(err.toString(StandardCharsets.UTF_8)).contains("cannot read file");
    }

    @Test
    void returnsTwoOnBadUsage() {
        assertThat(run()).isEqualTo(2);
        assertThat(err.toString(StandardCharsets.UTF_8)).contains("usage");
    }

    @Test
    void returnsOneOnInvalidData(@TempDir Path dir) throws Exception {
        Path file = writeScenarios(dir, "[{\"name\":\"a\",\"baseline\":60}]"); // missing 'curated'
        int code = run(file.toString());
        assertThat(code).isEqualTo(1);
        assertThat(err.toString(StandardCharsets.UTF_8)).contains("error");
    }
}
