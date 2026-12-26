# Phase 2 — Establish repeatable verification

## Objective

Give changes a reproducible verification path before they reach `main`, using the existing static-site build.

## Context

- [Repository guidance](../../AGENTS.md)
- [Project roadmap](../../PLANS.md)
- [Gradle build](../../build.gradle.kts)
- [Publishing workflow](../../.github/workflows/pages.yml)

## Implementation plan

1. Establish a local baseline by running `./gradlew --no-daemon generateSite`.
2. Add a dedicated GitHub Actions workflow for pull requests using JDK 21 and the Gradle wrapper.
3. Add a minimal Playwright smoke suite against the generated site, running Chromium with desktop and mobile viewports.
4. Run the same smoke checks locally and in CI. Document the commands and prerequisites in `AGENTS.md`.
5. Review the changes and record the actual verification results in the build log.

## Acceptance criteria

- A pull request triggers the site build and smoke tests, and failures cause the verification job to fail.
- The generated home page loads successfully without uncaught JavaScript errors, and its local CSS and JavaScript are available.
- The main navigation targets exist and the CV download points to a reachable PDF.
- Expanding and collapsing the experience section works on desktop and mobile viewports.
- The checks can run locally against `build/site` without analytics configuration.
- The existing publishing workflow continues to use the generated site. Its next deployment will provide the production verification evidence.

## Boundaries

Keep the suite small and focused on existing behavior. Add the test tooling needed to execute the suite. Use local site assets and avoid requiring external services or analytics credentials in tests.

## Completion evidence

Record the local build and test outcomes, the pull-request check results once available, and any review findings or outstanding verification in `harness/build-log.md`.
