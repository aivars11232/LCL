# Workflow rule library

Repository: [aivars11232/LCL](https://github.com/aivars11232/LCL).

This directory catalogs the eight workflow libraries supplied in
`/mnt/F/workflow_rules/`. The `.lcl` files are byte-for-byte copies: their
wording, identifiers, versions and **planned, not adopted** status are preserved.
They contain 42 entries: 41 `kind.term` definitions and one `kind.constant`.

The approved change adds this catalog to the repository. It does not adopt
every entry as mandatory LCL development policy or update the installed
application's New Project templates. The approval and scope are recorded in
[ADOPTION.md](ADOPTION.md).

## Finding a rule

- [INDEX.md](INDEX.md) accounts for every entry, its proposed evidence and its
  relationship to the existing Ivory workflow.
- [ADOPTION.md](ADOPTION.md) explains adoption, conflicting requirements and
  the decisions recorded for this import.
- [SHA256SUMS.txt](SHA256SUMS.txt) pins the eight supplied library files.

The order below places selection first, then the proposed always-on sets,
then the triggered sets. It is a catalog order, not an instruction to load all
sets into every agent session.

| Order | Category and source | Entries | Proposed applicability after adoption |
| --- | --- | ---: | --- |
| 1 | [Rule selection](rule_selection.lcl) | 11 | Selects sets, declares them in the plan and governs loading after approval. |
| 2 | [Security](security.lcl) | 6 | Always on, alongside the project's core rules. |
| 3 | [AI process](ai_process.lcl) | 3 | Always on, alongside the project's core rules. |
| 4 | [Fixes](fixes.lcl) | 5 | Fixes a bug, a failing check or a reported issue. |
| 5 | [Testing](testing.lcl) | 4 | Adds or changes code, tests, the check command or CI. |
| 6 | [Readability](readability.lcl) | 6 | Adds or changes code, interfaces, folder structure or project terms. |
| 7 | [Release and maintenance](release.lcl) | 5 | Is a release step, or changes packaging, versions, the changelog, licences or install, update and uninstall steps. |
| 8 | [Community and privacy](community.lcl) | 2 | Touches public project files, issues or labels, or anything that collects or sends user data. |
| | **Total** | **42** | |

The project's core rules are existing project-owned instructions; they are
not a ninth supplied library. The source of the selection procedure is
[rule_selection.lcl](rule_selection.lcl), version `1.1.0`. Under that proposal,
uncertain triggers apply and are declared in the plan; dropping a selected
set requires an owner ruling in the project's decisions log.

## LCL representation and limits

All eight files declare LCL Core `0.1.0` and `KIND: kind.library`. The selector's
specification version is `1.1.0`; the other specification versions are `1.0.0`.
These versions must be kept distinct from the LCL application version and from
Core `0.3.0` workflow Masters.

`kind.term` preserves a requirement as named text. The one constant,
`selection.always_on`, holds the proposed list of always-on sets. Neither
representation creates a secret scanner, CI job, review, permission grant or
automatic compliance check. Native validation establishes language acceptance,
not whether a project follows the policy.

The selector declares `AUTHORITY: 700`; the other libraries use the default
500. Import authority is capped by the importing document and the IMPORT.
Those language rules do not make a term's natural-language instructions
execute. See [rules and authority](../users_manual/12_Rules_Authority_and_Conflicts.md)
and [imports](../users_manual/14_Projects_and_Imports.md). The selector also
explicitly warns against relying on the current tool's rule-clause `WHEN`
handling for its triggers.

## Importing adopted sets

Use LCL's existing `IMPORT` and namespace mechanism. For a library placed
beside these files, this complete example imports only the selector and the
two proposed always-on libraries and references their selection constant:

```lcl
LCL:
    VERSION: "0.1.0"

SPECIFICATION:
    ID: workflow.start
    NAME: "Adopted workflow entry points"
    VERSION: "1.0.0"
    KIND: kind.library
    AUTHORITY: 700

IMPORT:
    ID: import.selection
    SOURCE: PATH("rule_selection.lcl")
    NAMESPACE: selection_policy
    VERSION: "1.1.0"
    AUTHORITY: 700

IMPORT:
    ID: import.security
    SOURCE: PATH("security.lcl")
    NAMESPACE: security_policy
    VERSION: "1.0.0"

IMPORT:
    ID: import.ai_process
    SOURCE: PATH("ai_process.lcl")
    NAMESPACE: ai_policy
    VERSION: "1.0.0"

DEFINE:
    ID: workflow.always_on
    KIND: kind.constant
    TYPE: LIST[STRING]
    VALUE: REF(selection_policy.selection.always_on)
```

A term's reference has the import namespace followed by its definition ID,
for example `REF(security_policy.security.least_privilege)`. The library's
SPECIFICATION ID is not an extra namespace prefix. An import makes the
definition available; project adoption still needs its own recorded ruling.

After the owner approves a task's selected sets, supply those sources to the
agent as the adopted procedure requires. Agent context loading and the LCL
engine's native import loading are separate operations. In a session governed
by staged loading, do not attach the full catalog or INDEX as initial context;
it exposes the triggered sets before the approval checkpoint.

These standalone libraries are not `kind.part.rules` Masters. Integrating
them into the Core `0.3.0` Ivory project would need role-compatible templates
and an approved reading manifest, as explained in [ADOPTION.md](ADOPTION.md).

## Verifying the library

From the repository root, use the existing native CLI, one library at a time:

```sh
for library in workflow/*.lcl; do
    lcl validate --spec canonical/LCL_Core_0.1.0 "$library" || exit
done
```

From `workflow/`, verify the supplied bytes with:

```sh
sha256sum --check SHA256SUMS.txt
```

The validation record and its limits are in [ADOPTION.md](ADOPTION.md).
