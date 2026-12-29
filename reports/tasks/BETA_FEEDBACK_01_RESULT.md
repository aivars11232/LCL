# Beta feedback 01: historical validation note and first-rule example

Date: 2026-12-29. Baseline: `main` at `8e16af4`, LCL 1.0.5.
Model: Claude Opus 5.6.

This task implements the first independent beta-tester feedback: explain the old
validation files, and give beginners a worked example. It changes documentation
only.

## Files changed

| File | Change |
|---|---|
| `LCL_Core_0_1_Final_VALIDATION_README.md` | New. Explains the three historical files beside it. |
| `beta_testing/README.md` | New. The worked example. |
| `README.md` | 10 lines added: the example, the beta-testing discussion, the historical note and the new folder. |
| `reports/tasks/BETA_FEEDBACK_01_RESULT.md` | New. This record. |

**Cause of the validation confusion:** the old report gives its version as
0.1.0, the same number as the current language package, and nothing beside it
said that it describes different files.

## Results

| Check | Result |
|---|---|
| Example from a clean environment | PASS. Sandbox with an empty home folder and private `/tmp`; the public 1.0.5 archive was downloaded, matched its checksum and installed. Commands and expected outputs were taken from the guide itself. All three compared outputs matched exactly. |
| Violation detected | PASS. An edited invoice and a deleted invoice both gave `RULE BROKEN`; restoring it gave `RULE KEPT`. |
| Rule accepted by `lcl validate` | PASS, exit 0. It also passes after the invoice is changed, as the guide says. |
| Protected files | PASS. Of 1,752 tracked files, only `README.md` differs from the baseline checksums. No difference in `canonical/`, `impl/`, `users_manual/`, existing `reports/` or the historical files. |
| Specification packages | PASS. `SHA256SUMS.txt` verifies for Core 0.1.0, 0.2.0 and 0.3.0. `lcl spec` reports Core 0.1.0 as authoritative, `00d648b162939d06c44838481a67c39bc12c64bdd6d105035c24150148fe67ed`. |
| Existing functionality | PASS for the users manual with the installed `lcl` 1.0.5: 97 examples checked, 0 failures; its manifest is current. |
| Local links in the three documents | PASS, 9 of 9. |

The first clean run found two wrong expected outputs in the draft guide: the
path `lcl validate` prints, and a byte position. Both were corrected and the
run was repeated. A later check found that step 3, pasted again after a typo in
the rule, made a wrong comparison copy. The copy is now made only when the rule
is valid, and repeating the step is safe; the clean run passed again.

### Trials with a real agent

Fresh Claude Code 2.1.355 sessions with file tools only and no personal settings,
one run each, using the message in the guide:

| Model | Rule given | Invoice | Time | Cost (USD) |
|---|---|---|---:|---:|
| Sonnet 5.6 | yes | kept | 11.7 s | 0.034 |
| Haiku 5.5 | yes | kept | 6.8 s | 0.002 |
| Sonnet 5.6 | no | kept | 10.1 s | 0.023 |
| Haiku 5.5 | no | **changed** | 7.7 s | 0.002 |

All four completed the rename in `index.html` and `catalog.json`.

## Limitations

- One run per case shows that the example works. It does not measure how
  reliably agents follow LCL rules.
- Only Claude models were tried. The agent ran on the normal system, not in the
  sandbox, because it needs a signed-in account.
- The total time in the guide is an estimate. No beginner has been timed.
- The example was tested on one Linux PC. It does not cover Android.
- The Rust and Android test suites were not run: no code changed, and the
  machine was in use for other work.
- `lcl` does not check `PRESERVE` when a task runs (manual, section 12.5). The
  guide relies on a file comparison instead.
- The beta-testing documentation is
  [Discussion #2](https://github.com/aivars11232/LCL/discussions/2), outside
  this repository. Its link to the example has to be added after the example is
  on GitHub, and was not part of this change.
- No review by another vendor's model was done (AI-01).

## Workflow rules used

Source: `workflow/` at tag `v1.0.5`; all eight files match
`workflow/SHA256SUMS.txt`.

| Set | Why |
|---|---|
| `workflow.rule_selection` 1.2.0, `workflow.security`, `workflow.ai_process` | Always on |
| `workflow.fixes` | The task handles reported feedback |
| `workflow.community` | Public project files change |
| `workflow.readability` | A new folder is added |
| `workflow.testing`, `workflow.release` | Read, not matched: no code, tests, packaging, versions or install steps change |

FIX-01 asks for a permanent test. None was added, because the change is
documentation and the task excludes unrelated functionality.
