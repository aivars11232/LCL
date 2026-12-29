# Read this before using the `LCL_Core_0_1_Final_VALIDATION` files

**These are historical records. Their `PASS` does not validate the current LCL
release.** They describe an early package that is no longer in this repository.

This note covers three files beside it, which are kept exactly as they were:

| File | What it is |
|---|---|
| `LCL_Core_0_1_Final_VALIDATION.json` | Validation report for the early package, as data |
| `LCL_Core_0_1_Final_VALIDATION(1).txt` | The same result as a short text report |
| `LCL_Core_0_1_Final_SHA256.txt` | Checksums of the two archives in that report |

## Purpose and origin

The report recorded checks on two archives, `LCL_Core_0_1_Final.zip` and
`LCL_Core_0_1_Final.tar.gz`: file counts, source hygiene, reference counts, and
the contents of the ZIP after extraction. The JSON says it was generated on
2026-08-30 at 18:55:31 UTC. All three files have been here since the first
commit, `f0062f5`, on 2026-08-31.

The files do not say which tool or person produced them. The two archives are
not in this repository, so the result cannot be repeated.

## Which version it applies to

It applies only to those two archives, a candidate build of LCL Core 0.1.0. The
current package is also called 0.1.0, but its contents are different:

| | Archives in this report | Current `canonical/LCL_Core_0.1.0/` |
|---|---:|---:|
| Package files | 126 | 176 |
| Manifest records | 124 | 173 |
| Block types | 45 | 41 |
| Error codes | 95 | 77 |
| Valid examples | 9 | 13 |
| Invalid examples | 19 | 21 |
| Generated | 2026-08-30 | 2026-09-05 |

The `LCL_Core_0_1_Final/` folder is different again. It has 152 files, so this
report does not validate that folder either.

## Why `PASS` does not carry over

A validation result holds only for the exact files that were checked. These
checks ran on other files, six days before the current package was generated.
They say nothing about the `lcl` program either; its source was first added to
this repository on 2026-09-05.

## Where to look instead

- **Current language package:** `canonical/LCL_Core_0.1.0/`, with its own
  [validation report](canonical/LCL_Core_0.1.0/VALIDATION_REPORT.txt) and the
  [final release gate](reports/completion/2026-09-05/COMPLETION_REPORT.md).
- **Full lineage:**
  [source and provenance](canonical/LCL_Core_0.1.0/00_RELEASE/00_CANONICAL_SOURCE_AND_PROVENANCE.txt),
  section 3.

To check the current package yourself, from the repository root:

```sh
( cd canonical/LCL_Core_0.1.0 && sha256sum --quiet --strict -c SHA256SUMS.txt ) && echo OK
lcl spec --spec canonical/LCL_Core_0.1.0
```

The first command prints `OK`. The second needs LCL installed and should report
`authority authoritative` with this identity:

```text
00d648b162939d06c44838481a67c39bc12c64bdd6d105035c24150148fe67ed
```
