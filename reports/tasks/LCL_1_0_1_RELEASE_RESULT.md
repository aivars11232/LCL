# LCL 1.0.1: workflow catalog and PC/Android release

Date: 2026-12-05, Europe/Amsterdam.
Repository: [aivars11232/LCL](https://github.com/aivars11232/LCL).

The owner authorized committing and syncing the completed repository-only
workflow import and publishing updates for both PC and Android. The later
resource instructions require conservative use of the 14 GiB machine.

## Published result

[LCL 1.0.1](https://github.com/aivars11232/LCL/releases/tag/v1.0.1) is the
published latest stable release, with 11 assets. It is neither a draft nor a
prerelease. Every uploaded asset was downloaded and matched byte for byte
before publication. The release tag points to the exact source commit below.

| Item | Identity |
| --- | --- |
| Workflow import commit | `261cd87ef6976597972b72725237b3effa6c6ea1` |
| Release source commit and tag | `97fcdb6eaa5b1601312245b909ac7935954a8537`, `v1.0.1` |
| PC artifact | `lcl-1.0.1-linux-x86_64.tar.gz` |
| PC SHA-256 | `472acd18d2acd01deb3ba68b60a116a8b6adc60fae79352626f8254b4dfb2cc8` |
| Android artifact | `lcl-android-1.0.1-1000001.apk` |
| Android SHA-256 | `849ea06a1ef35ccdf54250368bf641da09f7bd7e7b4114e1d7093785a16459b8` |
| Android application/version | `io.lcl.workspace`, versionName `1.0.1`, versionCode `1000001` |
| Android certificate SHA-256 | `f61bed841a0eb678e0ace3bb3cc479c931419035f8ffcada66742ff4917d1cc9`, unchanged from authenticated 1.0.0 |
| Update signing identity | Existing production key `lcl-update-1`; trust configuration unchanged |
| Separate workflow archive | `lcl-workflow-1.0.1.tar.gz`, 12 files matching the committed workflow tree |
| Workflow archive SHA-256 | `2b1136f2132491363ab27ca634c44fe9884ea276e4d4092a32c3b61d33485c82` |

The workflow archive and its checksum are additional release assets beside
the nine normal combined-update artifacts. The aggregate `SHA256SUMS` covers
every other asset. The signed update manifest continues to name the PC and
Android artifacts through the existing update format.

## Change scope

The [workflow catalog](../../workflow/README.md) contains all 42 supplied
entries in eight categories, an exact source index, adoption/conflict guidance
and source checksums. The supplied bytes, identifiers, versions and
planned/not-adopted status are preserved. The confirmed GitHub identity is
recorded throughout the documentation.

This is repository content and a downloadable catalog, not an installed app
feature or automatic policy enforcement. Saved New Project Masters, existing
project copies and the original source folder were not modified. Before/after
content hashes matched for the eight supplied files, the 23 files in the
installed Master store and the 51-file original Ivory pack.

Release preparation changed only the three product Cargo manifests, their
local-package lockfile versions, the Android default version and the existing
Android version-display test's expected strings and code. Third-party lockfile
entries, dependency declarations, application behavior, canonical packages,
trust anchors and signing identities were preserved. The version-display
assertions remain explicit; they were not replaced with self-comparisons.

## Fresh verification

| Check | Result |
| --- | --- |
| Workflow integrity/index | Eight byte-identical sources and source checksums; all 42 index entries and 73 local documentation links checked. |
| Native library acceptance | All eight libraries accepted by native Core 0.1.0 validation; the README import example and combined eight-library import probe also accepted. |
| Released CLI smoke | Extracted the actual 1.0.1 CLI from the final PC archive; it reported 1.0.1 and accepted all eight workflow libraries. |
| Locked dependency metadata | All three Cargo workspaces resolved offline with the intended 1.0.1 local versions; third-party entries unchanged. |
| Android JVM tests | 142 passed, zero failures/errors/skips. |
| Android lint/debug test compilation | Lint: zero errors, one warning. Instrumentation APK compiled, including the updated version-display test. |
| PC native release builder | Built from its verified clean source snapshot; package authority, binary product versions, language bundle, archives, checksums and provenance passed. |
| PC resume integrity | Before reuse, both completed PC archives passed their checksums and all 1,678 source-inventory entries matched the current clean source bytes and executable modes. Inventory SHA-256: `4bbce9947f1f8e2c83bb4b4da8cacb82eac788af3a298395a6f564b51544386f`. |
| Signed Android release | Required release lint and signed assembly passed; exact application ID, version/code and predecessor certificate checked by the native release pipeline. |
| Update manifest | Authenticated latest stable predecessor 1.0.0, required version/code advancement and source ancestry, then signed and verified the new manifest with the existing production trust anchor. |
| Old-client compatibility | The installed 1.0.0 production updater independently accepted the signed 1.0.1 manifest. |
| Uploaded assets | All 11 assets downloaded and matched byte for byte before the draft became public. |
| Live published update | Installed PC updater returned `update_available`, installed `1.0.0`, available `1.0.1`, configured `true`, no error. |

The live check did not install the PC update. No physical phone was connected
or modified. Instrumented tests were compiled, not executed; no emulator or
GPU workload was started. No fresh physical-device or visual acceptance is
claimed. Native library acceptance does not prove compliance with the
natural-language policies. Broad engine/MSRV/UI/E2E suites were not rerun for
this catalog and product-version change.

## Resource controls and checkpoint reuse

The first release job was stopped after the owner's resource concern; only
its identified process tree was signalled. The subsequent bounded job completed
the PC payload but was interrupted before Android assembly completed while the
session was unavailable. The incomplete APK remained 1.0.0 and was not published.

On resume, the complete PC payload and verifier cache were reused after fresh
integrity checks. A task-local copy of the existing combined-release script
binds the same repository root and substitutes the verified completed PC
candidate and cached verifier. The exact diff is retained. It preserves all
clean-source, authenticated-predecessor, version-advance, signing, APK identity,
checksum and atomic publication gates. Android uses visible progress logging,
one worker and in-process Kotlin compilation. No repository release script was
changed and no required gate was skipped.

Linux systemd/cgroup limits were verified directly: memory maximum 2 GiB,
no build swap, half of one CPU core, low CPU/I/O priority and one compile
worker. The Gradle heap was 1 GiB. The guard stops the job below 3 GiB of
available system memory, above 128 MiB of additional system swap use, or near
the build's hard memory ceiling.

Fresh pressure counters identified repeated reclaim at the initial 1 GiB soft
threshold. Raising only that threshold to 1.5 GiB reduced the observed stall
rate from about 49% to 0.08%, without restarting the process or raising its
hard limits or Java heap.

The completed resumed job exited 0 with no guard stop. Its measured cgroup
peak was 1,345,241,088 bytes (about 1.25 GiB). Available system memory stayed
at or above 6,949,224,448 bytes (about 6.47 GiB). System swap usage was
333,987,840 bytes before and after the job; the build itself had zero swap
allowance. This complete resource record applies to the resumed job; no
complete final resource summary is claimed for the interrupted attempt.

## Cleanup, retained evidence and Git closure

Removed only the task-owned cached-verifier/PC staging directory and extracted
CLI smoke directory, totaling 187,326,464 allocated bytes (about 179 MiB), and
the stale task PID file. The PC source archive, its checksum, source inventory
and provenance were retained before staging removal. User caches and other
applications were not cleaned or stopped. Both release resource scopes are
inactive; no task-owned build or emulator remains running.

Signed assets, downloaded upload-verification copies, source provenance,
resource records, the resume-script diff and command logs are retained under
`/mnt/F/.lcl-release-20261204-1.0.1/`. Key records are in `evidence/`, including
`resumed-build-resource-summary.json`, `resume-pc-verification.json`,
`final-artifact-verification.json`, `published-release.json`,
`live-installed-updater-check.json`, `preserved-state.json` and `cleanup.json`.

The workflow and release-source commits were pushed to `origin/main`. The
published tag was fetched locally and resolves to the same exact release
source. This report is a separate documentation-only closure; final branch
parity and clean-tree evidence is recorded after its commit in
`evidence/git-delivery-final.json`. It does not change the tagged artifacts.
