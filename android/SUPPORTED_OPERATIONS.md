# What LCL for Android can do

Every operation below is carried out by the PC; the phone asks over
`lcl.remote/1` and shows the answer. "Remote operation" is the protocol
operation the app sends (see [../remote/README.md](../remote/README.md)), and
"PC route" is the LCL Workspace route the PC runs for it, in process — the same
code the desktop workspace uses.

✅ supported (implemented; what is tested, and on what, is in
[README.md](README.md#testing)) · ⏳ not in the app yet · — not applicable

## Connection and trust

| Operation | App | Remote operation | Notes |
|---|---|---|---|
| Pair with a PC by QR code (the attempt belongs to the app, not the Pair screen: opening the Manual tab, or the screen being recreated, does not cancel it; Cancel or Back does) | ✅ | `hello` intent `pair`, `pairing_version` 2 → `pairing_pending` … `paired` | The app's own scanner (**Pair a PC → Scan QR code**), or pairing text (`LCLPAIR\|v=2&…`, not a link) pasted on that screen. Each only fills the form in; nothing is asked until Pair is pressed. Scanning does not trust the phone: after Pair, the phone shows a verification code and waits; the PC lists the request with the same code, and the phone is trusted only once the person approves that request on the PC (`lcl-remote approve`, or Settings → Android devices). Denied, expired or cancelled: the attempt's key is deleted and nothing is saved. By design, no pairing code is taken from another app — the camera app, a browser, a message. Older `lclpair://` links are refused. |
| Pair a PC again | ✅ | as pairing, then `hello` intent `connect` with the old key and `unpair` | A new key, approved on the PC like any pairing. The replaced key then connects as itself and asks the PC to revoke it (or the PC refuses it as revoked or unknown); only then is it deleted. If the PC cannot confirm that, the new pairing works, the Pair screen and the PC's card say the PC may still trust the earlier key, and the phone keeps that key and tries again on every connection. |
| Reconnect without a QR code | ✅ | `hello` intent `connect` | On every app start, after network loss or change, after a PC restart. |
| Several paired PCs | ✅ | — | One active connection at a time; switch on the PCs screen. |
| Disconnect | ✅ | (closes the socket) | Pairing kept. |
| Forget PC | ✅ | `unpair` when connected | Deletes this phone's key and record for the PC; the PC is asked to revoke the device. An earlier key the PC may still trust (see Pair a PC again) asks once more for itself, then is deleted too. |
| Revoke device | — | `revoked` event | Done on the PC; the phone shows *Not trusted*. |
| Keep-alive | ✅ | `ping` | Every 20 s. |
| PC identity and versions | ✅ | `about` | Shown in About. |
| A QR code for a paired PC id with another fingerprint (A13) | ✅ | — | Refused on the phone before any key is made or any address is asked: the existing pairing, its key and its connection stay as they are. Changing a PC's identity needs Forget first. |

## Projects and documents

| Operation | App | Remote operation | PC route |
|---|---|---|---|
| List shared projects | ✅ | `projects` | the service's project list, read from `remote.json` on every request |
| Switch project | ✅ | — | |
| Project explorer, one folder at a time: every folder (empty or not) and the `.lcl` / `.lcl.txt` documents of the folder unfolded, as the PC lists them; a folder is read when it is unfolded, never the whole project | ✅ | `children` | `GET /api/tree?parent=` |
| A folder the PC's bound cut short (more than 4096 entries) | ✅ | `children` (`truncated`) | the note under that folder alone |
| Refresh: the root and the unfolded folders read again | ✅ | `children` | as above; folded folders are read when unfolded |
| PC's default file ending | ✅ | `settings` | `GET /api/settings` |
| Open a document | ✅ | `open` | `GET /api/document` |
| Close a document | ✅ | `close` | — (stops change notifications) |
| Save over the revision it came from | ✅ | `save` with `base` | `Workspace::save_expecting`: compare and atomic rename in one critical section of the PC service; see **Save** in [README.md](README.md) for the exact boundary |
| Conflict: use the PC's version | ✅ | `open` | `GET /api/document` |
| Conflict: keep mine | ✅ | then `save` | as Save |
| Reload | ✅ | `open` | `GET /api/document` |
| Changes made on the PC | ✅ | `document_changed` event | the service watches open documents |
| New document (`test` → `test.lcl`, explicit endings kept) | ✅ | `create` | `POST /api/document` |
| New document of a role (Task, Description, Rules, Context, Data, Output, Checks, Definitions; Guided or Minimal) | ✅ | `roles`, `scaffold`, then `create` with `role`, `mode` and `scaffold_digest` | `GET /api/roles`; `GET /api/scaffold` shows the PC's exact starting text for that name; `POST /api/document` with `role` writes it only while it is still exactly the text shown (409 if a template or default changed, 428 without a preview). |
| Saved PC templates for New document | ✅ | `roles` lists compatible templates, `scaffold` and `create` carry the selected `master` | LCL 1.0.2 or newer on the PC. Older PCs still offer their default starting text. |
| New project on PC | ✅ | `project_plan` then `project_create` with `plan_digest` | creates a fresh child folder within an existing PC share. The PC computes the preview and refuses stale previews and existing folders. |
| A file's role in the tree | ✅ | `children` (`kind`) | the `SPECIFICATION KIND` the PC's engine reads in the file, never guessed from the name |
| Project readiness (per file: ready, invalid, missing, omitted, duplicate) | ✅ | `project` | `GET /api/project/status`: the engine's `validate` report for the entry on disk. Run is refused by the PC until the project is admitted. |
| A new file's exact starting text, without creating it | — (protocol) | `scaffold` | `GET /api/scaffold` |
| Delete a document | ⏳ | `delete` with `digest` | `DELETE /api/document` — in the protocol, not yet in the app's UI |
| New folder (empty, under a folder that exists) | ✅ | `mkdir` | `POST /api/tree/folder` |
| Rename, move | ⏳ | — | not in the protocol yet |
| The whole project in one answer (apps of LCL 0.5.0 and earlier) | compatibility | `tree` | kept on the PC for older apps; a current app asks `children`, and falls back to `tree` only on a PC that does not know `children` |
| Open a `.lcl` / `.lcl.txt` file from another app | ✅ | `check` / `inspect` | read-only view, judged on the PC; strict UTF-8, at most 4 MB — anything else is refused and nothing is sent |
| Projects on this phone: create with optional bundled content, add an editable bundled file, and delete files and folders | ✅ | — (the app's private storage) | Confirmed deletion stays on the phone. Check, Validate, Inspect and Run use the PC engine. |
| Sync a phone project (or one of its documents) to a PC project's folder, on request | ✅ | `open` to check each destination, then `mkdir`, `create` or `save` with `base` | the existing routes; a conflict is the person's choice; a document is synced only when the PC's digest matches the bytes sent |
| Remove a phone project after a confirmed sync | ✅ | — | only when every document is on the PC as it is now, and only when asked |

## Editing

| Feature | App | Notes |
|---|---|---|
| Visible text, independent of highlighting | ✅ | Text is never hidden or delayed by analysis. |
| Line numbers | ✅ | From 1, updated on every edit, scroll-aligned, can be hidden. |
| Selection, copy, cut, paste | ✅ | The platform text field's own. |
| Undo, redo | ✅ | Typing runs merged into one step. |
| Cursor line and column | ✅ | |
| Horizontal scrolling, no wrapping | ✅ | |
| Monospace font, font size | ✅ | Font size 11–24 sp, in Settings. |
| Indentation with spaces only | ✅ | Indent button and hardware Tab insert four spaces. |
| Highlighting from the PC's lexer | ✅ | Remote operation `tokens` → `POST /api/tokens`, applied only to the exact revision it describes. |
| Dirty / saved state | ✅ | In the tab and above the editor. |
| Find and replace | ⏳ | |
| Go to definition, references | ⏳ | |

## Analysis

| Operation | App | Remote operation | PC route |
|---|---|---|---|
| Check | ✅ | `check` | `POST /api/check` |
| Validate | ✅ | `validate` | `POST /api/validate` |
| Inspect (structure: imports, declarations, execution plan) | ✅ | `inspect` | `POST /api/inspect` |
| Diagnostics in the text and in a list, jump to position | ✅ | from the reports above | |
| Analysis while typing | ✅ | `tokens`, `inspect` | after a 0.4 s pause, for the text on screen |

## Running

| Operation | App | Remote operation | PC route |
|---|---|---|---|
| Run the document on screen | ✅ | `run` | `POST /api/run` |
| Host grants for the run: read, write, programs, hosts, inputs | ✅ | `run` `grants`, `inputs` | as the workspace's run dialog |
| Pause before every effect | ✅ (always on) | `run` | forced by the PC for every remote run; a `break_effects` field is ignored |
| Pause before every operation | ⏳ | `run` `break_operations` | in the protocol, not in the app |
| Effect approval: Allow / Deny / Stop run | ✅ | `answer` | `POST /api/answer`, only from the device that started the run |
| Run events, final status, outputs | ✅ | `run` events | the run's event log |
| Follow a run again after a reconnect | ✅ | `follow` with `from` | the run's event log, from the first event missed; only the device that started the run |
| Breakpoints and stepping (desktop debugger) | ⏳ | — | |

## This device

| Feature | App |
|---|---|
| Theme System / Dark / Light | ✅ |
| Font size | ✅ |
| Line numbers on / off | ✅ |
| About: app, protocol, PC, fingerprints, this device's key protection (StrongBox, TEE or software, as Android reports it), PC service and engine protocol, LCL Core 0.1 and 0.2 identities, Android version and ABIs | ✅ |

## Never available to a device

These are not operations the PC offers, whatever a device sends:

- running a shell command or any program outside an LCL run the PC permits;
- reading or writing a path outside the shared projects, except through a run
  whose document authorizes it and whose host grants and effect approvals
  allow it;
- changing the PC's settings, its shared projects, its trusted devices (other
  than revoking itself) or its identity;
- following, approving, denying or cancelling a run another device started;
- a run whose effects happen without a pause the device answered;
- anything before the device has proved it holds a paired key.

## Users Manual

| Feature | App | Notes |
|---|---|---|
| Manual tab (Workspace · Manual) | ✅ | The Users Manual packaged in the app, read with the same viewer the desktop workspace uses: contents, search, back and forward. Works with no PC; read-only. |
| ? button on the home and file screens | ✅ | Switches to the Manual tab. Open files, unsaved text and the connection are kept. |
| Same manual as the desktop | ✅ | The app packages `users_manual/*.md` and `MANIFEST.json` at build time; its version and digest are shown on the tab and tested against the manifest. |
