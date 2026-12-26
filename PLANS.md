# Project roadmap

## Purpose

Maintain and evolve a personal CV website while establishing a repeatable AI-assisted software development lifecycle. Use the existing site as a practical environment for learning and improving agent-assisted planning, implementation, verification and review.

The workflow is based on [Iterating Development Workflows with Codex](https://developers.openai.com/cookbook/examples/codex/iterating-development-workflows-with-codex). Repository-wide engineering guidance lives in `AGENTS.md`.

## Starting point

- The Kotlin generator produces a working static site with CSS, JavaScript and résumé assets.
- Gradle assembles the site, and GitHub Actions publishes it to GitHub Pages after changes reach `main`.
- The repository uses feature branches and pull requests.
- There is no dedicated pull-request verification workflow or automated site test suite yet.

## Roadmap

### Phase 1 — Establish the AI-SDLC foundation

Prepare the repository for structured work with AI coding agents.

- Establish repository instructions and this roadmap.
- Define goals and phase-level acceptance criteria in the roadmap and phase plans. Use task prompts to initiate work.
- Establish conventions for recording implementation context, verification results and review findings.

Acceptance criteria:

- The owner has reviewed the repository instructions and roadmap.
- The workflow documents describe how to take a task from planning through review and how to capture lessons from completed work.

### Phase 2 — Establish repeatable verification

Make the existing build and essential site behavior verifiable before merging changes.

- Run site generation on pull requests.
- Select a small set of automated smoke checks for the generated site and its essential interactions.
- Document how to run the checks locally and interpret their results.

Acceptance criteria:

- A pull request triggers site verification and reports its outcome.
- The selected checks can be reproduced locally.
- The existing GitHub Pages publishing workflow continues to work.

### Phase 3 — Exercise the workflow on a real feature

Select a site improvement with the owner and execute it through the complete workflow.

- Define the requirements, boundaries and acceptance criteria.
- Plan, implement, test and review the change with an AI coding agent.
- Record implementation decisions and verification evidence.
- Submit the feature for owner review and verify the published behavior after merge.

Acceptance criteria:

- The selected feature meets its agreed acceptance criteria.
- The pull request documents the checks performed and their outcomes.
- The workflow has been exercised from requirements through deployment.

### Phase 4 — Evaluate and improve the workflow

Use evidence from the completed feature to identify friction and improve the development process.

- Review planning, implementation, verification and review outcomes.
- Identify missing context, repeated failures or unnecessary steps.
- Apply focused improvements to instructions, tooling, checks or reusable skills where justified.

Acceptance criteria:

- Findings and proposed improvements are recorded with supporting examples.
- Agreed improvements have a clear verification method.
- The roadmap is updated to reflect the next agreed objective.

## Scope and decisions

- Retain the existing static site architecture and publishing process.
- The initial smoke checks were established in Phase 2, and the favicon feature exercised the lifecycle in Phase 3.
- Treat this roadmap as a living plan. Record actual progress and verification evidence separately as the workflow is established.

## Ongoing development

After Phase 4, select the next site improvement with the owner and apply the established requirements, planning, implementation, verification, review and deployment cycle. Use actual task outcomes to identify and prioritize further workflow improvements.
