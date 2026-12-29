# Workflow rule index

Repository: [aivars11232/LCL](https://github.com/aivars11232/LCL).

All 51 entries below remain **planned, not adopted**. Evidence describes what
an adopting project would have to provide. Follow each link to the full rule
wording and its rationale. There are 50 terms and one list constant, `SEL-02`.

For rule discovery and indexing, start with [SEL-12 through SEL-15](#rule-discovery-and-indexing).
For triggers that become applicable during a task, see
[SEL-16 and SEL-17](#trigger-reevaluation-and-verification).

## Reading the overlap column

Ivory references name the existing Master ID and its short clause label, such
as `ivory-security/SEC-04`. They are comparison pointers, not imports or
automatic amendments. The [existing installation report](../reports/tasks/IVORY_WORKFLOW_MASTERS_DEFAULT_RESULT.md)
identifies that workflow and its Masters. This import leaves them unchanged.

Use the full definition ID when citing a new entry. In particular,
`readability.linter_as_well_as_formatter` (`READ-01` here) is distinct from
`ivory-read-order/READ-01`; `security.no_secrets_in_the_repository` (`SEC-01`
here) is distinct from `ivory-security/SEC-01`. Short labels alone are ambiguous.
See [adoption and conflicts](ADOPTION.md) before combining policies.

## 1. Rule selection (19 entries)

Source: [workflow.rule_selection](rule_selection.lcl), specification version
`1.2.0`, authority 700. `SEL-02` is a `LIST[STRING]` constant. The remaining
18 entries are terms covering applicability, indexing, loading and verification.

| Entry | Definition ID | Requirement and proposed evidence | Existing Ivory relationship |
| --- | --- | --- | --- |
| [SEL-01](rule_selection.lcl#L15) | `selection.master_rule` | Follow independently active rules, index authorized adopted sets, and apply every matching written trigger. Check the selection and source triggers. | Refines `ivory-task-001/TASK-02`. |
| [SEL-02](rule_selection.lcl#L21) | `selection.always_on` | Records project core rules, `workflow.security`, and `workflow.ai_process` as adopted by the project. Independently mandated rules remain active. | Records the existing default sets. |
| [SEL-03](rule_selection.lcl#L28) | `selection.trigger_fixes` | Fixes trigger: a bug, failing check or reported issue. | Relates to `ivory-usage/USE-05`; makes applicability explicit. |
| [SEL-04](rule_selection.lcl#L34) | `selection.trigger_testing` | Testing trigger: code, tests, check-command or CI additions or changes. | Relates to `ivory-checks/CHECK-02`. |
| [SEL-05](rule_selection.lcl#L40) | `selection.trigger_readability` | Readability trigger: code, interfaces, folder structure or project terms. | Relates to `ivory-code-hygiene/CLEAN-01` and `CLEAN-02`. |
| [SEL-06](rule_selection.lcl#L46) | `selection.trigger_release` | Release trigger: release work, packaging, versions, changelog, licences or installation lifecycle. | Adds a dedicated release selection category; existing Git authority still applies. |
| [SEL-07](rule_selection.lcl#L52) | `selection.trigger_community` | Community trigger: public project files, issues, labels or user-data collection or transmission. | Extends the public-input and data boundaries in `ivory-security/SEC-03` and `SEC-04`. |
| [SEL-08](rule_selection.lcl#L58) | `selection.declare_in_plan` | Record applicable sets, trigger matches or uncertainties, authorization scope, and in-scope additions. | Refines `ivory-task-001/TASK-02`. |
| [SEL-09](rule_selection.lcl#L64) | `selection.when_in_doubt` | Apply and record an uncertain match for a known trigger. Resolve missing, invalid, or conflicting declarations as metadata issues. | Makes uncertainty about trigger matches explicit. |
| [SEL-10](rule_selection.lcl#L70) | `selection.no_silent_drop` | Keep selected sets through acceptance. Removing a set requires a logged owner ruling within governing authority. | Relates to `ivory-authority/AUTH-03` and `AUTH-06`. |
| [SEL-11](rule_selection.lcl#L76) | `selection.staged_loading` | Follow the governing reading order for required sources, discover conditional metadata, and read each selected source before governed work. | Uses the governing reading order for required sources. |

### Rule discovery and indexing

| Entry | Definition ID | Requirement and proposed evidence |
| --- | --- | --- |
| [SEL-12](rule_selection.lcl#L82) | `selection.automatic_discovery` | Enumerate authorized rule libraries and manifests at session start and task boundaries. Record each source's role and adoption status. |
| [SEL-13](rule_selection.lcl#L88) | `selection.activation_metadata` | Keep the five existing trigger mappings. Use an unambiguous authoritative activation declaration for each additional adopted conditional library. |
| [SEL-14](rule_selection.lcl#L94) | `selection.build_rule_index` | Build or validate a lightweight index against the authorized inventory. Track each set's specification ID, source, version, authority, adoption status, activation, and verifiable source identity. |
| [SEL-15](rule_selection.lcl#L100) | `selection.index_refresh` | Check and refresh the index at task start, resume or handoff, before using an entry, and after changes to governing sources or authority. |

### Trigger reevaluation and verification

| Entry | Definition ID | Requirement and proposed evidence |
| --- | --- | --- |
| [SEL-16](rule_selection.lcl#L106) | `selection.trigger_reevaluation` | Recheck written triggers before meaningful work and when the task changes. Record the checkpoints and any additional matches. |
| [SEL-17](rule_selection.lcl#L112) | `selection.late_activation` | Record the new match, read the current source, and meet its requirements before the affected action. Recheck earlier affected work when needed. |
| [SEL-18](rule_selection.lcl#L118) | `selection.selection_verification` | Reconcile the final inventory, default and conditional selections, source reads, and actual verification evidence before acceptance. |
| [SEL-19](rule_selection.lcl#L124) | `selection.enforcement_boundary` | Record what agent tools actually checked and where the engine provides native enforcement. |

## 2. Security: 6 entries

Source: [workflow.security](security.lcl), specification version `1.0.0`.
Proposed always-on set after adoption.

| Entry | Definition ID | Requirement and proposed evidence | Existing Ivory relationship |
| --- | --- | --- | --- |
| [SEC-01](security.lcl#L14) | `security.no_secrets_in_the_repository` | Keep secrets out of Git; automatic scans in the check command and CI check every push. | Shares secret protection with `ivory-security/SEC-04`; adds automatic scanning. |
| [SEC-02](security.lcl#L20) | `security.dependency_scanning_and_updates` | Pin exact versions, scan vulnerabilities and schedule updates; automatic CI scan plus a recorded schedule date. | Extends provenance checks in `ivory-security/SEC-09`. |
| [SEC-03](security.lcl#L26) | `security.least_privilege` | Grant only needed file, D-Bus and network access; manually justify permissions in the architecture overview. | Shares least privilege with `ivory-security/SEC-02`; adds a permission inventory. |
| [SEC-04](security.lcl#L32) | `security.private_security_reporting` | Provide private vulnerability reporting; automatically check that root `SECURITY.md` exists. | Adds a reporting policy document. |
| [SEC-05](security.lcl#L38) | `security.limits_on_ai_sessions` | Write session limits, prohibit force-push and treat external text as untrusted; manual rules/session check. | Relates to `ivory-security/SEC-03`, `ivory-agents/AGENT-01` and `ivory-git-policy/GIT-05`; its force-push prohibition is explicit. |
| [SEC-06](security.lcl#L44) | `security.signed_releases` | Ship checksums or signatures; automatically produce the required checksum artifact. | Complements preservation of signature verification in `ivory-security/SEC-06`. |

## 3. AI process: 3 entries

Source: [workflow.ai_process](ai_process.lcl), specification version `1.0.0`.
Proposed always-on set after adoption.

| Entry | Definition ID | Requirement and proposed evidence | Existing Ivory relationship |
| --- | --- | --- | --- |
| [AI-01](ai_process.lcl#L14) | `ai_process.cross_vendor_review` | Use a reviewing vendor different from the authoring vendor; manually record both models and vendors. | Strengthens `ivory-checks/CHECK-08`; does not authorize a second agent or paid call. |
| [AI-02](ai_process.lcl#L20) | `ai_process.model_provenance` | Record the authoring model for each change; automatically check model trailers on authorized commits. | Extends handoff provenance in `ivory-handoff/HANDOFF-06`; Git writes remain owner-controlled. |
| [AI-03](ai_process.lcl#L26) | `ai_process.quota_and_credit_tracking` | Record per-step quota or credit use in the handoff; manual evidence. | Makes resource accounting in `ivory-resources/RES-01` concrete. |

## 4. Fixes: 5 entries

Source: [workflow.fixes](fixes.lcl), specification version `1.0.0`.
Trigger: `selection.trigger_fixes`.

| Entry | Definition ID | Requirement and proposed evidence | Existing Ivory relationship |
| --- | --- | --- | --- |
| [FIX-01](fixes.lcl#L14) | `fixes.regression_test_per_fix` | Reproduce first and keep a regression test; automatic before-fix failure and after-fix pass evidence accompanies the test change. | Strengthens `ivory-usage/USE-05` and `ivory-checks/CHECK-03`. |
| [FIX-02](fixes.lcl#L20) | `fixes.severity_levels` | Label every bug's severity; crash, data-loss and security bugs block release, cosmetic bugs do not. Manual bug-list check. | Adds explicit severity and release-blocking categories. |
| [FIX-03](fixes.lcl#L26) | `fixes.root_cause_note` | Record why the defect occurred in the fix message or bug entry; manual cause-line check. | Extends root-cause repair in `ivory-usage/USE-05`. |
| [FIX-04](fixes.lcl#L32) | `fixes.bug_report_template` | Require steps, expected result, actual result, screenshot or recording, and system information; manual completeness check. | Adds a fixed bug-report evidence format. |
| [FIX-05](fixes.lcl#L38) | `fixes.rollback_plan` | Write release rollback steps and try them once on a fresh copy; manually check the linked release record. | Adds release rollback evidence; it remains in the supplied fixes category. |

## 5. Testing: 5 entries

Source: [workflow.testing](testing.lcl), specification version `1.1.0`.
Trigger: `selection.trigger_testing`.

| Entry | Definition ID | Requirement and proposed evidence | Existing Ivory relationship |
| --- | --- | --- | --- |
| [TEST-01](testing.lcl#L14) | `testing.tests_written_from_targets_first` | Derive tests from numeric completion targets before code; manually verify test commits precede implementation commits. | Strengthens `ivory-checks/CHECK-01` and `CHECK-03`; needs authorized Git writes for its history requirement. |
| [TEST-02](testing.lcl#L20) | `testing.ci_on_every_push` | Run the single check command on every push and block merging on failure; automatic CI evidence. | Adds a CI requirement to `ivory-checks/CHECK-06`. |
| [TEST-03](testing.lcl#L26) | `testing.measured_performance_targets` | Automatically compare speed and memory benchmarks with the declared targets in the check command. | Adds measured performance acceptance; preserve `ivory-resources/RES-02` workload limits. |
| [TEST-04](testing.lcl#L32) | `testing.basic_accessibility_checks` | Check keyboard access, larger scaling and contrast; manual release checklist evidence. | Extends preservation in `ivory-rules/RULE-06` and honest UI evidence in `ivory-checks/CHECK-07`. |
| [TEST-05](testing.lcl#L38) | `testing.cloud_machine_for_tests` | Run tests on a Claude cloud machine where possible; build and sign releases on the owner's PC, and keep keys there. Manually record the cloud run, its commit and the reason for any test run on the PC. | Preserves `ivory-resources/RES-02` workload limits. |

## 6. Readability: 6 entries

Source: [workflow.readability](readability.lcl), specification version `1.0.0`.
Trigger: `selection.trigger_readability`. These `READ-*` labels are separate
from the existing reading-order clauses.

| Entry | Definition ID | Requirement and proposed evidence | Existing Ivory relationship |
| --- | --- | --- | --- |
| [READ-01](readability.lcl#L14) | `readability.linter_as_well_as_formatter` | Run a linter with the formatter and treat warnings as errors; automatic check-command evidence. | Strengthens scoped linting in `ivory-code-hygiene/CLEAN-08`. |
| [READ-02](readability.lcl#L20) | `readability.naming_rules_and_fixed_folder_structure` | Document naming conventions and fixed file locations; manually check the contributing guide. | Makes conventions in `ivory-rules/RULE-07` explicit. |
| [READ-03](readability.lcl#L26) | `readability.interface_documentation` | Document public inputs, outputs and errors; manual coverage, with linter support where available. | Refines `ivory-code-hygiene/CLEAN-02` and `CLEAN-03`. |
| [READ-04](readability.lcl#L32) | `readability.glossary_of_project_terms` | Maintain a glossary and add new terms with the same change; manual check. | Extends the `ivory-definitions` shared terminology category. |
| [READ-05](readability.lcl#L38) | `readability.dead_and_duplicated_code_checks` | Automatically check unused and duplicated code through the project check command. | Adds automation to cleanup and reuse in `ivory-code-hygiene/CLEAN-05` and `ivory-reusability`. |
| [READ-06](readability.lcl#L44) | `readability.occasional_human_review` | Record at least one human code review before each release; manual decisions-log evidence. | Adds a human review requirement beyond `ivory-checks/CHECK-08`. |

## 7. Release and maintenance: 5 entries

Source: [workflow.release](release.lcl), specification version `1.0.0`.
Trigger: `selection.trigger_release`.

| Entry | Definition ID | Requirement and proposed evidence | Existing Ivory relationship |
| --- | --- | --- | --- |
| [REL-01](release.lcl#L14) | `release.versions_and_changelog` | Version each release and require its changelog entry; automatic release-build refusal if absent. | Adds an explicit release metadata gate. |
| [REL-02](release.lcl#L20) | `release.beta_channel` | Send releases through beta first; manually record the beta version and duration for each full release. | Adds a beta-stage policy. |
| [REL-03](release.lcl#L26) | `release.licence_and_third_party_notices` | Check licences and third-party notices before release; automatic release-build evidence. | Extends dependency licence obligations in `ivory-security/SEC-09`. |
| [REL-04](release.lcl#L32) | `release.platform_update_plan` | Plan for platform changes such as Qt or KDE Plasma; manually record full-test results after major updates. | Extends supported-platform preservation in `ivory-rules/RULE-07`; no platform change is authorized by cataloging it. |
| [REL-05](release.lcl#L38) | `release.support_period` | State how long old versions receive fixes; manually check the project's README. | Adds a public maintenance commitment. |

## 8. Community and privacy: 2 entries

Source: [workflow.community](community.lcl), specification version `1.0.0`.
Trigger: `selection.trigger_community`.

| Entry | Definition ID | Requirement and proposed evidence | Existing Ivory relationship |
| --- | --- | --- | --- |
| [COM-01](community.lcl#L14) | `community.code_of_conduct_and_issue_labels` | Provide a code of conduct and fixed issue labels; automatically check their repository definitions. | Adds contributor-facing project files and label policy. |
| [COM-02](community.lcl#L20) | `community.privacy_note_for_crash_reports` | Any crash reporting is opt-in; manually check the exact-data privacy note before the first reporting build. | Extends sensitive-data handling in `ivory-security/SEC-04`; does not introduce telemetry. |

## Cross-category dependencies

`fixes.rollback_plan` (`FIX-05`) concerns releases, but its supplied set is
still `workflow.fixes`. Likewise `security.signed_releases` (`SEC-06`) and
`testing.basic_accessibility_checks` (`TEST-04`) contain release-related
checks. They are indexed in their source categories without moving or copying
their definitions. An adopting project must record any additional trigger
that it wants for them; the import does not silently rewrite the selector.

Cross-vendor review, human review, test-first commit history and usage
accounting can require information or authority a particular session does not
have. Keep such requirements and missing evidence visible; see the
[adoption procedure](ADOPTION.md) for recording unresolved conditions.
