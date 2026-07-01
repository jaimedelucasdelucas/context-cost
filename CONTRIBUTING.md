# Contributing to context-cost

Thanks for your interest. This is a small, focused library; contributions are welcome when they keep it
small and focused.

## Ground rules

- Keep the scope tight: `context-cost` measures cost reduction. It does **not** decide *what* to curate
  (that selection logic is intentionally out of scope).
- No new runtime dependencies. The library is dependency-free by design.
- Every change ships with tests. Unit tests for logic, negative tests for validation.
- Java 17, standard formatting, clear names, small methods.

## Workflow

1. Open an issue describing the change (bug report or feature request templates provided).
2. Fork and create a branch: `git checkout -b feature/short-description`.
3. `mvn test` must pass locally.
4. Open a pull request using the PR template. CI must be green.

## Commit messages

Imperative mood, one logical change per commit (e.g. `Add overhead validation to TokenModel`).

## Code of conduct

By participating you agree to the [Code of Conduct](CODE_OF_CONDUCT.md).
