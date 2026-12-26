# Phase 4 — Improve the development workflow

## Objective

Keep the AI-assisted workflow proportionate to the CV site and reduce repeated work identified in the first two pull requests.

## Retrospective

| Observation | Evidence | Improvement |
| --- | --- | --- |
| Updating the build log in a separate commit caused another full CI run. | [Initial favicon verification](https://github.com/tech-optimist/cv-site/actions/runs/51961572206) and [verification after the log update](https://github.com/tech-optimist/cv-site/actions/runs/51961807200). | Record live verification and deployment outcomes in the PR, then incorporate final outcomes into the build log during the next planned change. |
| The temporary local Gradle cache failed, and using the installed JDK 21 with the existing dependency cache succeeded. | [Favicon PR retrospective](https://github.com/tech-optimist/cv-site/pull/9). | Select the installed JDK 21, reuse the configured Gradle cache and use the agreed PR CI for browser checks. |
| GitHub Actions repeatedly downloaded Gradle and its dependencies. One run failed with Maven Central HTTP 429. | [First verification attempt](https://github.com/tech-optimist/cv-site/actions/runs/51957593477/attempts/1) and [final favicon verification](https://github.com/tech-optimist/cv-site/actions/runs/51961807200). | Enable Gradle dependency and wrapper caching in verification and publishing. Update the Java setup action to v5, addressing its deprecation warning. |

## Implementation plan

1. Update repository guidance to reflect the evidence-recording and local verification conventions.
2. Finalize the favicon phase in the build log and update the roadmap for ongoing development.
3. Configure `actions/setup-java@v5` with its built-in Gradle cache in both workflows. See the [setup-java documentation](https://github.com/actions/setup-java/tree/v5#caching-gradle-dependencies).
4. Verify the PR workflow succeeds on a cold cache, then rerun it to confirm that the cache is restored and the same tests pass.
5. After owner review and merge, verify the publishing workflow and record its result in the PR.

## Acceptance criteria

- Repository guidance defines when and where to record verification evidence and how to select the local build environment.
- The build log incorporates the completed favicon deployment and the retrospective findings.
- GitHub Actions builds the site and passes both smoke tests with Gradle caching enabled. A subsequent run demonstrates cache reuse.
- GitHub Pages publication succeeds after merging the workflow changes.
- The roadmap identifies the ongoing development cycle and the next owner-selected feature as the next planning task.
