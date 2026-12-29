# Workflow adoption and import decisions

## Repository and approved scope

| Field | Record |
| --- | --- |
| Repository | [aivars11232/LCL](https://github.com/aivars11232/LCL) |
| Confirmed local origin | `https://github.com/aivars11232/LCL.git` |
| Working root | `/mnt/F/LCL` |
| Baseline branch and commit | `main`, `ada0b5c9f367bee220f82001bbe2b840525c91d5` |
| Source folder | `/mnt/F/workflow_rules/` |
| Source preparation date | `2026-11-26`, as stated in the supplied libraries |
| Import approval date | `2026-12-04` |
| Approved destination | New files under this repository's `workflow/` directory only |
| Library policy status | All 42 entries remain planned, not adopted |

The owner approved the repository-only plan after supplying the GitHub link:
"now the plan is aprooved, but don't forget this last update with github link".
That approval covers cataloging, preservation, indexing, overlap/adoption
documentation and validation. It does not grant Git staging, commits, pushes
or remote changes. The link identifies this repository; it is not evidence
that the local checkout matches the current remote branch.

After the catalog import was completed, the owner separately authorized:
"Commit and sync and release updates for both android and pc". That later
delivery authorization permits committing and syncing this catalog and preparing
both platform releases. It does not change the catalog's policy-adoption status
or authorize replacing installed workflow Masters.

The import does not modify the source folder, the original Ivory pack, the
installed Master store at `/home/aivars/.config/lcl/masters/`, existing
projects, application code, canonical language packages or existing reports.
No revised Masters, installation changes or automatic policy loader are
included. The existing [Ivory installation report](../reports/tasks/IVORY_WORKFLOW_MASTERS_DEFAULT_RESULT.md)
remains historical evidence of a separate configuration task.

## What adoption requires

Adding a library to this repository makes its definitions available. It does
not establish that LCL or another project has adopted all of its obligations.
The sources explicitly require a project to adopt a rule in its own rules
and record the ruling in its decisions log.

At a future adoption checkpoint, record:

1. The project identity, work root, owner ruling and date.
2. The library's SPECIFICATION ID and version, its file SHA-256, and the full
   definition IDs being adopted. Short labels alone are insufficient.
3. Whether the rule-selection procedure is adopted, the core rule sources,
   the always-on sources and their approved reading order.
4. Every triggered set selected for the task and the written trigger that
   matched. Under the proposed selector, uncertainty means include the set
   and declare the uncertainty.
5. Any explicit exception or amendment, its exact scope and the existing
   rule it affects. Stop on an unresolved contradiction rather than silently
   choosing one instruction.
6. Each required check, its owner, command or manual method, evidence
   location and actual result. A policy text is not proof that its checks run.
7. Missing authority, tools, review capacity or measurements, and the
   resulting unresolved requirement. Record unavailable evidence as such.

If the proposed selector is adopted, the initial agent context contains it,
the project's core rules, security and AI process. The plan declares the
triggered sets; the owner approves that list with the plan; only then are
their sources supplied. Keep the approved selection through completion, or
record the owner's ruling for a change. Avoid handing over INDEX or the full
catalog at session start when doing so would preload every triggered set.

Maintaining and indexing these planned sources is distinct from running an
agent session governed by that future staged-loading procedure. The import
inspected all eight source files to account for every entry; it does not
claim to demonstrate compliance with `selection.staged_loading`.

## Relationships that need an explicit ruling on adoption

| Relationship | Required treatment |
| --- | --- |
| Staged loading versus existing Ivory reading order | `selection.staged_loading` supplies triggered sets after plan approval; `ivory-read-order/READ-01` and the existing template guidance require reading every required part before acting. An adopting project needs one approved manifest that preserves required core reads and identifies conditional sets and their checkpoint. Neither the old templates nor their read order are changed here. |
| Short-label collisions | Keep the source labels intact. Cite new entries by definition ID, for example `security.no_secrets_in_the_repository`; cite existing clauses with their Master ID, for example `ivory-security/SEC-01`. The same applies to the two different `READ-*` families. |
| Cross-vendor review versus the single-agent default | `ai_process.cross_vendor_review` requires a different reviewing vendor. It does not authorize delegation, an additional model call, disclosure of private code or expenditure. Obtain an authorized separate review or record the unresolved requirement. Implementer self-review does not satisfy it. |
| Model trailers and test-first history versus Git ownership | `ai_process.model_provenance` and `testing.tests_written_from_targets_first` describe commit evidence. They do not authorize a commit, history rewrite, hook or branch-policy change. Record model provenance in the task record while commits are unauthorized; the commit-trailer check remains unperformed. |
| Quota or credit tracking versus unavailable measurements | `ai_process.quota_and_credit_tracking` requires real per-step usage. Do not invent counts or treat an unavailable provider measurement as zero. Record the missing measurement and obtain a ruling if it blocks adopted acceptance. |
| Human review versus AI review | `readability.occasional_human_review` requires a human record before release. A cross-vendor AI review does not satisfy that separate requirement. |
| Automatic checks versus instructions to add checks | Secret scanning, dependency scanning, CI, lint enforcement, benchmarks and release checks need real project-specific integration and evidence. This catalog adds none of that machinery and asserts no project-wide compliance. |
| Requirements spanning categories | Preserve the supplied categories and triggers. `fixes.rollback_plan` concerns releases but remains in the fixes set; security and testing also contain release-related checks. Any additional selection trigger needs an explicit project ruling. |
| Core 0.1.0 libraries versus Core 0.3.0 Masters | Preserve these standalone library files. A future Master integration must use supported roles, consistent project metadata and native validation; changing a version header alone is not a conversion. See [the template manual](../users_manual/18_Starting_Files_From_Templates.md). |

`AUTHORITY: 700` on the selection library does not grant tool permissions or
automatically enforce its term text. The other libraries default to 500.
The engine's authority rules concern actual language declarations; adoption
and agent compliance still need the records described above. No `WHEN`
workaround or new runtime behavior is introduced by this import.

## Decisions for this import

| Decision | Recorded outcome |
| --- | --- |
| D-001: Repository identity | Use `https://github.com/aivars11232/LCL`, matching the checked local origin. Preserve the owner's GitHub clarification in the catalog documentation. |
| D-002: Import versus policy adoption | Import and categorize all eight libraries and all 42 entries. Keep the source status planned; no per-rule adoption or general mandatory-policy change is inferred from this task's approval. |
| D-003: Preserve source definitions | Copy the supplied bytes without renumbering, rewriting, moving individual definitions between categories or changing versions. Use qualified identifiers in the index. |
| D-004: Existing workflow | Document overlaps with the existing Ivory categories and clauses. Keep the installed templates, reading order, existing project copies and prior installation evidence unchanged. |
| D-005: Validation approach | Reuse the installed native CLI with this checkout's authoritative Core 0.1.0 package. Check source equality, index coverage, links, hashes and native imports. No application rebuild is needed for this library/documentation change. |

Later decision, `2026-12-29`:

| Decision | Recorded outcome |
| --- | --- |
| D-006: Tests on a cloud machine | The owner ruled: "Run the tests that can run on a Claude cloud machine there, not on my PC. Keep building and signing the release on my PC. Also add this as a rule to the LCL workflow rules". Added as `testing.cloud_machine_for_tests` (`TEST-05`) in `workflow.testing`, now version `1.1.0`. The owner applies it to this repository from this date. The other entries keep their status. |

The planning coverage included the project's existing core constraints, the
proposed security and AI-process concerns, readability for folder structure
and terminology, testing for LCL-source validation, and community for public
repository files. Fixes and release were not selected as task categories:
this import repairs no reported bug and changes no release, packaging,
version, licence or installation step. This is a scope record, not a claim
that every proposed downstream policy check has been satisfied.

## Validation evidence and limits

Fresh checks on `2026-12-04` used the installed native executable
`/home/aivars/.local/bin/lcl`, SHA-256
`15a3e9390870e0742fa09e87d2b0ba29e503caf9aa986c1cf4a3899763cfb820`.
No binary was rebuilt. The CLI was given this checkout's
`canonical/LCL_Core_0.1.0` explicitly; each native report identified it as
`authoritative`, with identity digest
`00d648b162939d06c44838481a67c39bc12c64bdd6d105035c24150148fe67ed`.

| Check | Method and observed result |
| --- | --- |
| Source preservation | All eight added `.lcl` files matched their supplied source bytes. Their hashes are pinned in [SHA256SUMS.txt](SHA256SUMS.txt). |
| Native library acceptance | For each file: `lcl validate --spec canonical/LCL_Core_0.1.0 --machine workflow/<file>.lcl`. All eight exited 0, reached `preflight`, returned `accepted` and had no diagnostics. |
| Documented import example | Extracted the README's complete LCL example into a task-owned temporary library beside the sources. Native `validate` with `--project workflow` accepted it: four units, three imports and the namespaced `selection.always_on` reference, exit 0. The temporary file was removed. |
| All-library import compatibility | A task-owned temporary library imported all eight sources with distinct namespaces and exact specification versions, and referenced the selection constant. Native `validate` with `--project workflow` accepted all nine units with no diagnostics, exit 0. The temporary file was removed. This probe checked import compatibility, not staged agent loading. |
| Complete index | Compared every source definition's ID, short label and line location with its index row: 42 of 42 matched, with no duplicate or missing rows. |
| Existing workflow pointers | Checked all 27 explicit Master/clause pairs in INDEX against the original Ivory Master texts; all existed. Comparison pointers do not install or activate those Masters. |
| Source checksum manifest | `sha256sum --strict --check SHA256SUMS.txt` in `workflow/` exited 0; all eight entries passed. |
| Documentation references | Checked all 73 local Markdown links, including all 42 definition line anchors, plus table structure, final newlines and trailing whitespace. All passed. Every documentation file names the confirmed GitHub repository. |
| Scope and preservation | Git status listed exactly the 12 new `workflow/` files. Tracked-file diff, staged diff and `git diff --check` all exited 0. Before/after content digests matched for the source folder (8 files), installed Master store (23 files) and original Ivory pack (51 files). |

Both task-owned validation libraries were removed after their checks. The final
directory contains only the eight source libraries, README, INDEX, this record
and the checksum file. No background job or build was started, and no generated
test, cache or binary output is part of the change.

Native acceptance reaches language preflight; it does not execute these
natural-language policies or demonstrate scanner, CI, review, accessibility,
benchmark, platform, physical-device or release compliance. Those checks
were not run by this content-only task. No cross-vendor or human review was
performed, and provider quota/credit measurements were unavailable. No
commit-trailer evidence is claimed because no commit was authorized.
