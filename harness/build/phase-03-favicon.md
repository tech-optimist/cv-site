# Phase 3 — Add the site favicon

## Objective

Display the owner-provided favicon in browser tabs for the CV site, using the original ICO asset.

## Context

- [Repository guidance](../../AGENTS.md)
- [Project roadmap](../../PLANS.md)
- The owner supplied `favicon.ico` as the source asset.

## Implementation plan

1. Copy the supplied ICO to the static assets directory.
2. Declare the icon in the generated HTML head using a relative URL.
3. Extend the existing Playwright smoke check to verify the icon declaration and the served ICO.
4. Generate the site locally, review the diff and verify the pull request in GitHub Actions.
5. After owner review and merge, verify the published icon and record the deployment outcome.

## Acceptance criteria

- The generated HTML contains a favicon link pointing to `favicon.ico`.
- `build/site/favicon.ico` is identical to the supplied asset.
- The favicon URL returns a valid ICO from the served site.
- The desktop and mobile Playwright smoke checks pass in CI.
- After deployment, the published page references the favicon and the file is reachable.
