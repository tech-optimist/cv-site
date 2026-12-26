# Build log

Record completed work, material decisions, verification evidence and unresolved review findings in chronological order. Update the log as work progresses and reference the relevant phase plan or pull request when available.

## Phase 1 — Establish the AI-SDLC foundation

**Status:** Complete

### Decisions and completed work

- Created branch `ai-sdlc` for the workflow changes.
- The owner reviewed and accepted the initial `AGENTS.md` and `PLANS.md`.
- Adapted the workflow to support AI coding agents generally. Keep goals in the roadmap and phase plans, with task-specific prompts in the working conversation.
- Prepared the [Phase 2 plan](build/phase-02-repeatable-verification.md) and established this log for verification evidence and review findings.
- The owner approved the Phase 2 plan.

### Verification

- Inspected the repository structure, build configuration, publishing workflow and recent Git history to establish the existing development process.
- Confirmed the current branch is `ai-sdlc`.

## Phase 2 — Establish repeatable verification

**Status:** Pull-request verification passed; deployment verification pending

### Decisions and completed work

- Added a dedicated pull-request workflow that builds the site using JDK 21 and runs Playwright smoke checks using Node.js 22 and Chromium.
- Added a locked npm dependency set, desktop and mobile Chromium projects, and smoke checks for page loading, styles and scripts, navigation targets, the CV PDF and experience expansion and collapse.
- Documented local commands in `AGENTS.md` and ignored generated npm and test artifacts.
- Scoped the Gradle output ignore rule to `/build/` so phase plans under `harness/build/` are tracked.
- The owner agreed to use GitHub Actions as the primary automated browser verification environment. Local browser checks remain available for debugging.

### Verification

- `./gradlew --no-daemon generateSite`: passed after selecting an installed JDK 21. The initial terminal default was Java 8, and the default Gradle cache required filesystem permission.
- `npm ci` with Node.js 22: passed.
- `npx playwright test --list`: discovered two tests, one per viewport project.
- `npm test`: Chromium could not launch locally because the macOS sandbox denied Mach-port access. Neither test reached its assertions.
- `git diff --check`: passed for tracked changes before staging.
- [Pull request #8](https://github.com/tech-optimist/cv-site/pull/8): the [first CI attempt](https://github.com/tech-optimist/cv-site/actions/runs/51957593477/attempts/1) failed during dependency resolution with Maven Central HTTP 429. The [second attempt](https://github.com/tech-optimist/cv-site/actions/runs/51957593477/attempts/2) passed site generation and both Playwright tests (desktop and mobile, 2 passed).

### Outstanding work

- Confirm the existing publishing workflow on the next deployment.
