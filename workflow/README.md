# Workflow rule library

Repository: [aivars11232/LCL](https://github.com/aivars11232/LCL).

This directory catalogs eight workflow libraries. Rule selection was updated
in place to `1.2.0` using the supplied revision. The catalog contains 51
entries, including 50 `kind.term` definitions and one `kind.constant`. The
libraries retain their **planned, not adopted** status. See [ADOPTION.md](ADOPTION.md)
for the original import and its approval.

## Finding a rule

- [INDEX.md](INDEX.md) accounts for every entry, its proposed evidence and its
  relationship to the existing Ivory workflow.
- [Rule discovery and indexing](INDEX.md#rule-discovery-and-indexing) links to
  the entries for finding authorized rule sources, recording triggers, and
  verifying that the index is current.
- [ADOPTION.md](ADOPTION.md) explains adoption, conflicting requirements and
  the decisions recorded for this import.
- [SHA256SUMS.txt](SHA256SUMS.txt) pins the current eight library files.

The order below places selection first, then the proposed always-on sets,
then the triggered sets. It is a catalog order, not an instruction to load all
sets into every agent session.

| Order | Category and source | Entries | Proposed applicability after adoption |
| --- | --- | ---: | --- |
| 1 | [Rule selection](rule_selection.lcl) | 19 | Discovers and indexes authorized sources, matches written triggers, and verifies selection as the task changes. |
| 2 | [Security](security.lcl) | 6 | Always on, alongside the project's core rules. |
| 3 | [AI process](ai_process.lcl) | 3 | Always on, alongside the project's core rules. |
| 4 | [Fixes](fixes.lcl) | 5 | Fixes a bug, a failing check or a reported issue. |
| 5 | [Testing](testing.lcl) | 5 | Adds or changes code, tests, the check command or CI. |
| 6 | [Readability](readability.lcl) | 6 | Adds or changes code, interfaces, folder structure or project terms. |
| 7 | [Release and maintenance](release.lcl) | 5 | Is a release step, or changes packaging, versions, the changelog, licences or install, update and uninstall steps. |
| 8 | [Community and privacy](community.lcl) | 2 | Touches public project files, issues or labels, or anything that collects or sends user data. |
| | **Total** | **51** | |

The project's core rules are existing project-owned instructions. The
[selection procedure](rule_selection.lcl) calls for checking written
triggers throughout the task and reading the complete current source of
each selected set before its requirements apply to an action.

## LCL representation and limits

All eight files declare LCL Core `0.1.0` and `KIND: kind.library`. The selector's
specification version is `1.2.0` and the testing library's is `1.1.0`. The other
specification versions are `1.0.0`.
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
    VERSION: "1.2.0"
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

In an adopting project, make the authorized source metadata available for
discovery. Check the index against current sources, then read the complete
source for each matching set before the work it governs. Repeat the trigger
check as the task changes. See [staged loading](rule_selection.lcl#L76),
[index refresh](rule_selection.lcl#L100), and
[late activation](rule_selection.lcl#L112). LCL imports resolve library
definitions. The agent follows the selection procedure under the project's
adoption and authorization.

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
