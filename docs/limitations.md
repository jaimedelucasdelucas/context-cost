# Limitations

Stated plainly, because honest limits are part of the engineering.

- **It estimates; it does not tokenize.** `TokenModel` is a deterministic approximation. Absolute token
  figures depend on your content and your model's tokenizer. The trustworthy signals are the *relative*
  reduction and the *trend*, after you calibrate the weights.
- **It does not select.** `context-cost` measures the cost of a curation you already have. Deciding
  *which* items to include is out of scope — a different, harder problem.
- **Per-item, not per-byte.** The model prices items uniformly (baseline vs curated). If your items vary
  wildly in size, calibrate the weights to your average, or wait for the planned character-based model.
- **No persistence or transport.** It is a pure library: inputs in, value objects out. Reporting,
  storage and dashboards are the caller's concern (and on the roadmap as optional exporters).
- **Defaults are illustrative.** The built-in weights are generic placeholders to make the first run
  meaningful, not calibrated constants for any specific system.

## What is intentionally not included (and why)

To protect the private project that inspired this library, it contains none of: ranking / selection
logic, a source scanner, a knowledge model, a benchmark corpus, tuned constants, or prompt engineering.
This repository is the *measurement*, published on its own.
