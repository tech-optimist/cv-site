# Build log

Record completed work, material decisions, verification evidence and unresolved review findings in chronological order as part of planned changes. Use PR descriptions for evolving verification and deployment results, then incorporate final outcomes into the next planned log update.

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

**Status:** Complete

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
- The final [pull-request verification](https://github.com/tech-optimist/cv-site/actions/runs/51958142376) passed after the build-log update. PR #8 was merged, and the [GitHub Pages deployment](https://github.com/tech-optimist/cv-site/actions/runs/51958488458) succeeded. The homepage, CSS, JavaScript and CV PDF returned HTTP 200. Navigation targets were present and the three assets matched the repository.

## Phase 3 — Add the site favicon

**Status:** Complete

### Decisions and completed work

- The owner selected adding the supplied ICO favicon as the first feature for exercising the workflow.
- Created branch `add-favicon` and the [feature plan](build/phase-03-favicon.md).
- Copied the original 16×16, 32×32 and 48×48 ICO to `site/favicon.ico`. Added a relative favicon link to the HTML generator and extended the desktop and mobile smoke checks to verify the link and the served ICO header.

### Verification and review

- Local site generation with JDK 21 passed using the installed Gradle dependency cache in offline mode. The initial temporary-cache attempts failed because dependencies and workspace metadata were missing.
- The generated HTML contains the favicon link. The generated ICO, source asset and supplied file are byte-identical.
- Playwright discovered both viewport projects. The browser checks will run in GitHub Actions as agreed in Phase 2.
- Reviewed the source and test diff and checked whitespace. The relative URL supports the existing static-site deployment structure.
- [Pull request #9](https://github.com/tech-optimist/cv-site/pull/9): the [GitHub Actions run](https://github.com/tech-optimist/cv-site/actions/runs/51961572206) passed site generation and both Playwright smoke tests, including favicon verification (2 passed).
- The [final pull-request verification](https://github.com/tech-optimist/cv-site/actions/runs/51961807200) passed. The owner reviewed and merged the change, and the [GitHub Pages deployment](https://github.com/tech-optimist/cv-site/actions/runs/51962257687) succeeded. The published homepage and favicon returned HTTP 200, and the published ICO matched the supplied file byte-for-byte.

## Phase 4 — Improve the development workflow

**Status:** Complete

### Decisions and completed work

- Reviewed the CI evidence and the retrospective from PR #9. The [Phase 4 plan](build/phase-04-workflow-improvements.md) records the findings and verification criteria.
- Updated `AGENTS.md` to capture live CI and deployment evidence in PR descriptions and consolidate final results into the build log during the next planned change. Documented the local JDK and Gradle cache convention and the role of CI for browser testing.
- Enabled Gradle caching in both verification and publishing with `actions/setup-java@v5` while retaining JDK 21.
- Updated the roadmap to continue the development cycle with an owner-selected feature after this phase.

### Verification

- [Pull request #10](https://github.com/tech-optimist/cv-site/pull/10): the [cold-cache CI run](https://github.com/tech-optimist/cv-site/actions/runs/51963012942/attempts/1) generated the site in 34 seconds, passed both smoke tests and saved both Gradle caches. The [warm-cache CI run](https://github.com/tech-optimist/cv-site/actions/runs/51963012942/attempts/2) restored both caches, generated the site in 13 seconds and passed both smoke tests.
- PR #10 was merged. The [GitHub Pages deployment](https://github.com/tech-optimist/cv-site/actions/runs/51963565233) succeeded, saved the Gradle caches on `main` and verified HTTP 200 for the production homepage and assets, which matched the repository.

## Update the downloadable CV — 2026-12-26

### Decisions and completed work

- Replaced `site/Andrey_Stalitsyn_CV_QA_2026.pdf` with the owner-supplied PDF (406,910 bytes). The existing Download CV link uses this filename.

### Verification

- Acceptance criteria: the generated site serves the supplied PDF through the existing download link, and the desktop and mobile smoke checks pass.
- `./gradlew --no-daemon --offline generateSite` passed using the installed JDK 21 and existing Gradle cache. The generated PDF matches the supplied file byte-for-byte, and the generated HTML links to it.
- `npm test` with Node.js 22 and the cached Chromium browser passed both desktop and mobile smoke checks, including HTTP 200 and the PDF header at the download URL.
- [Pull request #11](https://github.com/tech-optimist/cv-site/pull/11) passed [verification](https://github.com/tech-optimist/cv-site/actions/runs/51969404467) and was merged. The [GitHub Pages deployment](https://github.com/tech-optimist/cv-site/actions/runs/51969570406) succeeded.

## Add Playwright to Skills — 2026-12-28

### Decisions and completed work

- Added Playwright as skill 13 of 25, between MS SQL Server and Mocks, to place it in the middle of the responsive cloud.
- Rasterized the Devicon 2.18.0 Playwright logo as a transparent 72 × 72 PNG to match the existing skill assets and updated the artwork notice.

### Verification

- Site generation passed with JDK 21 and the existing Gradle cache in offline mode.
- `npm ci`, Chromium installation and `npm test` passed with Node.js 22 (2 smoke tests passed). Both viewport projects served the Playwright icon with HTTP 200.
- Checked screenshots and the rendered skill list at desktop and mobile viewport sizes. Playwright was the middle entry, the icon decoded at its original dimensions, reduced motion was respected and no browser console errors occurred.
- `git diff --check` passed. The change uses the existing skill tag renderer and CSS.
- [Pull request #12](https://github.com/tech-optimist/cv-site/pull/12) passed [verification](https://github.com/tech-optimist/cv-site/actions/runs/52305289804) and was merged. The [GitHub Pages deployment](https://github.com/tech-optimist/cv-site/actions/runs/52306218858) succeeded. The published homepage includes Playwright as the 13th skill, and the published icon matches the repository byte-for-byte.

## Update the downloadable CV — 2026-12-28

### Decisions and completed work

- Replaced `site/Andrey_Stalitsyn_CV_QA_2026.pdf` with the owner's updated PDF (407,340 bytes). The existing Download CV link uses this filename.

### Verification

- Site generation passed with JDK 21 and the existing Gradle cache in offline mode. The generated HTML links to the PDF, which matches the supplied file byte-for-byte.
- `npm ci` and `npm test` with Node.js 22 and cached Chromium passed (2 smoke tests). Actual Download CV clicks at desktop and mobile viewport sizes produced downloads identical to the supplied PDF.
- `git diff --check` passed.
- [Pull request #13](https://github.com/tech-optimist/cv-site/pull/13) passed [verification](https://github.com/tech-optimist/cv-site/actions/runs/52415542895) and was merged. The [GitHub Pages deployment](https://github.com/tech-optimist/cv-site/actions/runs/52415859776) succeeded. The published homepage and PDF returned HTTP 200, and the published PDF matched the supplied file byte-for-byte.

## Limit build-log context — 2026-12-28

- Added guidance to `AGENTS.md` to read only the latest relevant log entries and search earlier entries when historical context is needed.
- Consolidated the previous CV update's CI and deployment results into the log. Verified the documentation diff and whitespace.
