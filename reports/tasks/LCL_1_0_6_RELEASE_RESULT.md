# LCL 1.0.6: bug scan, fixes and release

Date: 2026-12-29. Baseline: `main` at `9d011da`, LCL 1.0.5.
Release source: `bb0494c593a26b08eaed1f393112832bd0895cea`, tag `v1.0.6`.
Model: Claude Opus 5.6; the cloud test runs used Claude Sonnet 5.6.

The owner asked for a bug scan, and for a commit, a sync and a release once the
bugs were fixed.

## Bugs in LCL

| Bug | Severity | Cause | Fix | Test |
|---|---|---|---|---|
| `core.sort` ignored a direction written as text, sorted ascending and reported success. | Major | Every value except the identifier `descending` counted as ascending. The registered default was read as text, because the `ENUM` type was split at the `\|` between its members. | Any other value is `error.type.mismatch`. The default is read as the enum member. | `a_direction_outside_its_enum_is_a_type_mismatch` |
| A mistyped `--input` ID was skipped without a word. | Minor | The engine knew it, but only `inspect` showed it. | `run` and `validate` name it. The JSON input record has a new `declared` field. Exit codes are unchanged. | `an_input_no_declaration_matches_is_named_in_the_report` |
| All four programs panicked, exit code 101, when their output was closed early or could not be written. | Minor | `println!` panics on a failed write. | They share `lcl_spec::terminal`. A closed reader keeps the command's exit code; another write error is reported and is a failure. | `a_reader_that_goes_away_is_not_a_failure` in `lcl-cli`, `remote` and `update`; `output_that_cannot_be_written_is_an_environment_error` |

The sorting, input and `lcl` output tests failed on the old code and pass now.
The matching tests for `lcl-remote` and `lcl-update` were written with the fix
and were not run on the old code. `lcl-workspace` uses the same shared code and
has no test of its own for this.

## Faults in the tests

| Fault | Severity | Cause |
|---|---|---|
| 42 tests could not find the `lcl` program. | Major | Cargo 1.101 puts test programs in another folder. |
| The editor page test stopped early, so its later checks did not run. | Major | Its stand-in page had no `select.options`, which the page uses since 1.0.4. |
| The conformance checker expected the default sort direction as text. | Minor | It had the same mistake as the engine. `03_TYPES_AND_VALUES/05` makes an enum value one of its members. |
| Two product version tests were out of date. | Minor | The Android build reads its version from `impl/Cargo.toml` since 1.0.5; the other test compared with the fixed version 1.0.1. |
| A launcher test's clean-up could stop every program of the user. | Critical, tests only | `kill -TERM -GROUP` without `--` is misread by the `kill` of procps, as on Ubuntu. On Arch Linux the right group was named. |

`app.js` and `app.css` were put back in Prettier's format: spaces, line breaks
and trailing commas only.

## Tests

Run on Claude cloud machines, as the new rule TEST-05 asks.

| Commit | Run | Result |
|---|---|---|
| `bb0494c` | [engine and tools](https://claude.ai/code/session_01TEcnccNst3j7NGzXaSW7UP) | 2,041 passed, 0 failed (`impl` 1,974, `remote` 67). Clippy, rustfmt, Prettier, the manual's 97 examples and manifest, and the eight workflow files pass. |
| `4ee8be9` | [remote, update, release tool](https://claude.ai/code/session_01TEcnccQ6YtsSr8Juahknog) | 139 passed, 0 failed, in an Arch Linux container for `update` and the release tool. The next commit changes one `impl` test only. |
| `9d219f1` | [the same, with Android](https://claude.ai/code/session_01TEcncd29UbE9BzXgyrCSzQ) | Android: 147 unit tests passed, lint without errors, instrumented tests compiled. Nothing the Android app is built from changed afterwards. |

Earlier runs of the same day found the last three faults in the table above.

Run on the PC, before the rule was given: the baseline suite (1,927 passed, 43
failed), and the `lcl-stdlib`, `lcl-protocol`, `lcl-cli` and `lcl-workspace`
tests. A second full run was stopped when the rule was given.

## Workflow rule TEST-05

The owner asked for this rule. `testing.cloud_machine_for_tests` is in
[`workflow/testing.lcl`](../../workflow/testing.lcl), now 1.1.0, with its index
entry, catalog counts, checksum and decision D-006.

## Release

[LCL 1.0.6](https://github.com/aivars11232/LCL/releases/tag/v1.0.6), published
2026-12-29 09:48 UTC, latest stable, 9 assets. It was built and signed on the
owner's PC, limited to two processor cores and 3.5 GB of memory (peak 2.4 GB).

| Item | SHA-256 |
|---|---|
| `lcl-1.0.6-linux-x86_64.tar.gz` | `0b767ad0a9716273e11376054163a78360156b6c0cc2aa8ccd8a4c826690abfe` |
| `lcl-android-1.0.6-1000006.apk` | `b7873add4d4801c4db7d0a66ba82a92412e627b5f3a052a6474000b4597a6864` |

| Check | Result |
|---|---|
| Update signature | Key `lcl-update-1`; the installed 1.0.5 updater accepts it. |
| Android certificate | The same as in 1.0.5; version code 1000006. |
| Uploaded files | All 9 were downloaded and matched byte for byte before the draft became public. |
| Tag | Points to the release source commit. |
| Update offered | `lcl-update check` on the installed 1.0.5 answers `update_available`, 1.0.6. |
| Released `lcl` | Taken from the archive and run: the three bugs above are gone. |

## Rollback

`lcl-update` puts the previous installation back by itself when an update fails.
To go back by hand, download the 1.0.5 archive from its
[release page](https://github.com/aivars11232/LCL/releases/tag/v1.0.5) and run
its `install.sh`. Android does not install a lower version over a higher one:
remove the app first, then install the 1.0.5 APK. FIX-05 also asks to try this
once on a fresh copy. The automatic way is covered by the updater's tests; the
two manual ways were not tried.

## Not done

- No review by another vendor's model (AI-01) and no human review (READ-06).
- No beta stage before the release (REL-02): the project has no beta channel.
- No test on an emulator. After the release the owner installed 1.0.6 on their
  phone and reported that all works fine.
- No licence check (REL-03): no dependency was added or changed in this release.
- `SECURITY.md` (SEC-04) and a code of conduct (COM-01) are still missing.
- Known limits in the manual are unchanged, among them how a `FORBID` compares
  paths (chapters 12.3 and 14).
- Cost: the session's meter showed about 14 US dollars when the first cloud run
  was read. The cost of the cloud runs is not known.

## Workflow rules used

Source: `workflow/` at tag `v1.0.5`. Always on: `workflow.rule_selection` 1.2.0,
`workflow.security`, `workflow.ai_process`. Matched: `workflow.fixes`,
`workflow.testing`, `workflow.readability`, `workflow.release` and
`workflow.community`.
