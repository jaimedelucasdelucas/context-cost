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

import io.github.jaimedelucas.contextcost.ContextCostReport;
import io.github.jaimedelucas.contextcost.InvalidSelectionException;
import io.github.jaimedelucas.contextcost.Scenario;
import io.github.jaimedelucas.contextcost.ScenarioResult;
import io.github.jaimedelucas.contextcost.ScenarioRunner;
import io.github.jaimedelucas.contextcost.json.CostJson;
import io.github.jaimedelucas.contextcost.json.JsonException;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * A minimal command-line front end: read a JSON file of scenarios, estimate each with the default token
 * model, and print a table (or {@code --json}).
 *
 * <pre>{@code
 *   context-cost <scenarios.json> [--json]
 * }</pre>
 *
 * <p>The {@link #run(String[], PrintStream, PrintStream)} method returns an exit code and takes its
 * output streams as parameters, so it can be exercised directly in tests without spawning a process.
 */
public final class ContextCostCli {

    private ContextCostCli() {
    }

    public static void main(String[] args) {
        System.exit(run(args, System.out, System.err));
    }

    /**
     * Runs the CLI.
     *
     * @return {@code 0} on success, {@code 1} on invalid input data, {@code 2} on usage/IO errors
     */
    public static int run(String[] args, PrintStream out, PrintStream err) {
        List<String> positional = new ArrayList<>();
        boolean asJson = false;
        for (String arg : args) {
            if ("--json".equals(arg)) {
                asJson = true;
            } else {
                positional.add(arg);
            }
        }
        if (positional.size() != 1) {
            err.println("usage: context-cost <scenarios.json> [--json]");
            return 2;
        }

        Path path = Path.of(positional.get(0));
        String content;
        try {
            content = Files.readString(path);
        } catch (IOException e) {
            err.println("cannot read file '" + path + "': " + e.getMessage());
            return 2;
        }

        try {
            List<Scenario> scenarios = CostJson.readScenarios(content);
            ScenarioRunner runner = ScenarioRunner.withDefaults();
            List<ScenarioResult> results = runner.runAll(scenarios);
            ContextCostReport report = runner.report(scenarios);
            if (asJson) {
                out.println(CostJson.writeResults(results));
                out.println(CostJson.writeReport(report));
            } else {
                printTable(results, report, out);
            }
            return 0;
        } catch (JsonException | InvalidSelectionException e) {
            err.println("error: " + e.getMessage());
            return 1;
        }
    }

    private static void printTable(List<ScenarioResult> results, ContextCostReport report, PrintStream out) {
        out.printf("%-28s %12s %10s%n", "scenario", "saved(tok)", "reduction");
        out.println("-".repeat(52));
        for (ScenarioResult r : results) {
            out.printf("%-28s %12d %9d%%%n",
                    truncate(r.scenario()), r.estimate().tokensSaved(), r.estimate().reductionPercent());
        }
        out.println("-".repeat(52));
        out.printf("%-28s %12d %9d%%  (%d scenarios)%n",
                "TOTAL / AVG", report.totalTokensSaved(), report.averageReductionPercent(),
                report.sampleCount());
    }

    private static String truncate(String s) {
        return s.length() <= 28 ? s : s.substring(0, 27) + "…";
    }
}
