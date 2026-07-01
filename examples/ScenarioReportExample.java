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
package examples;

import io.github.jaimedelucas.contextcost.ContextCostReport;
import io.github.jaimedelucas.contextcost.Scenario;
import io.github.jaimedelucas.contextcost.ScenarioResult;
import io.github.jaimedelucas.contextcost.ScenarioRunner;
import io.github.jaimedelucas.contextcost.json.CostJson;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Reads a JSON file of (synthetic) scenarios, estimates each, and prints the per-scenario results plus an
 * aggregate report as JSON. Mirrors what the bundled CLI does, in a few lines of library calls.
 *
 * <pre>{@code
 *   mvn -q package
 *   javac -cp target/context-cost-0.1.0.jar examples/ScenarioReportExample.java -d target/examples
 *   java  -cp target/context-cost-0.1.0.jar;target/examples examples.ScenarioReportExample examples/scenarios.json
 * }</pre>
 */
public final class ScenarioReportExample {

    public static void main(String[] args) throws Exception {
        Path path = Path.of(args.length > 0 ? args[0] : "examples/scenarios.json");
        List<Scenario> scenarios = CostJson.readScenarios(Files.readString(path));

        ScenarioRunner runner = ScenarioRunner.withDefaults();
        List<ScenarioResult> results = runner.runAll(scenarios);
        ContextCostReport report = runner.report(scenarios);

        System.out.println(CostJson.writeResults(results));
        System.out.println(CostJson.writeReport(report));
    }

    private ScenarioReportExample() {
    }
}
