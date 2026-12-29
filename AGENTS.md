# Repository guidance

## Project

This repository contains personal CV site. Kotlin (JDK 21) generates static HTML, with CSS and vanilla JavaScript for presentation and interactions. Gradle assembles the site for GitHub Pages.

## Repository map

- `src/main/kotlin/Resume.kt`: résumé data, including experience, skills and contact information.
- `src/main/kotlin/Site.kt`: HTML generator, page structure, content and optional analytics integration.
- `site/styles.css`: responsive layout, styling and animations.
- `site/site.js`: browser interactions and animation behavior.
- `site/`: static assets, including the downloadable CV, certificate images and skill icons.
- `build.gradle.kts`: build configuration and site generation tasks.
- `.github/workflows/pages.yml`: GitHub Pages publishing workflow.

## Development workflow

- Establish the expected behavior and acceptance criteria before implementing a feature. Clarify material ambiguities with the project owner.
- Inspect the relevant source files before editing. Follow existing conventions and keep changes focused on the requested goal.
- Use feature branches and pull requests for changes intended for publication. Summarize the changes, acceptance criteria, verification results and any unresolved issues in the PR.
- Review the diff and check for regressions before handing off a change. Merging into `main` triggers the publishing workflow.

## Implementation guidelines

- Preserve the static-site architecture and existing Kotlin, CSS and vanilla JavaScript stack. Introduce new dependencies when justified by the task.
- Edit the source files and regenerate the HTML. Generated files under `build/` are ignored by Git.
- Keep résumé claims accurate and based on information supplied by the owner. Check related site content and the downloadable CV when updating professional details.
- Preserve semantic HTML, keyboard accessibility, responsive layouts and reduced-motion support when changing the interface.
- Keep analytics optional. `UMAMI_WEBSITE_ID` and `UMAMI_SCRIPT_URL` must both be set to enable Umami, and the script URL must use HTTPS.

## Verification

Generate the site with JDK 21 and the Gradle wrapper:

```sh
./gradlew --no-daemon generateSite
```

Select an installed JDK 21 and reuse the configured Gradle dependency cache. If the local environment blocks a check, record the limitation and use the pull-request workflow for verification.

The assembled site is available at `build/site/index.html`. To inspect it locally, serve the generated directory:

```sh
python3 -m http.server 8765 --bind 127.0.0.1 --directory build/site
```

Open `http://127.0.0.1:8765/` in a browser.

Run automated smoke checks with Node.js 22+, npm and Python 3 after generating the site:

```sh
npm ci
npx playwright install chromium
npm test
```

The tests start a local server on port 8766 and run in Chromium at desktop and mobile viewport sizes. On Linux, install browser system dependencies with `npx playwright install --with-deps chromium`. The pull-request verification workflow runs the same build and smoke checks and is the primary environment for automated browser verification.

- For code and asset changes, verify that site generation succeeds.
- For interface changes, check the affected behavior on desktop and mobile viewport sizes, including keyboard interaction or reduced motion where relevant. Check for browser console errors.
- For content and asset changes, verify the rendered content and affected links or downloads.
- Run `git diff --check` before completing changes. Report which checks ran, their results and any limitations.

## Continuous improvement

After completing a task, identify any recurring difficulties with repository context, tools or verification. Propose focused improvements to the project instructions or development workflow based on observed problems.

Use `PLANS.md` for the roadmap and `harness/build/` for active phase plans. Keep plans proportionate to the task. Record material decisions, completed work and available verification evidence in `harness/build-log.md` as part of the planned changes. Record subsequent CI results, review findings and deployment evidence in the PR. Incorporate final outcomes and PR links into the build log during the next planned change.

Read only the latest relevant build-log entries. Search earlier entries when historical context is needed.
