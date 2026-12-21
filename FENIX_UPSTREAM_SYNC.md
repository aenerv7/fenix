# Synchronizing an official Firefox Android release

## Release model

DwarfRabbit uses official Firefox Android release tags as immutable baselines:

```text
FIREFOX-ANDROID_154_0_1_RELEASE  + Fenix QoL commits = fenix-154.0.1-r1
FIREFOX-ANDROID_155_0_RELEASE    + upstream delta + Fenix changes = fenix-155.0-r1
FIREFOX-ANDROID_155_0_1_RELEASE  + upstream delta + Fenix changes = fenix-155.0.1-r1
```

Daily development branches and prerelease build tags are not used as stable baselines. The canonical
current baseline is stored in `FENIX_UPSTREAM_RELEASE`.

The repository is intentionally usable as a shallow clone. Updating therefore fetches the exact old
and new release tags, applies the upstream tree delta to Fenix, and records a merge commit; it does
not require downloading the complete Firefox history.

## One-time remote layout

```powershell
git remote -v
```

Expected layout:

```text
origin    git@github.com:aenerv7/fenix.git
upstream  https://github.com/mozilla-firefox/firefox.git
```

The sync script adds `upstream` when it is absent and refuses to use an unrelated URL under that name.

## Prepare a release update

Start from a clean, tested `fenix` branch:

```powershell
git switch fenix
git status --short
.\tools\fenix\sync-official-release.ps1 -Version 155.0.1
```

The script performs these operations:

1. Validates the version and clean worktree.
2. Resolves `FIREFOX-ANDROID_155_0_1_RELEASE` from the official repository.
3. Creates `sync/firefox-android-155.0.1` from `fenix`.
4. Starts a merge with the new official tag and applies the upstream tree delta to Fenix.
5. Updates `FENIX_UPSTREAM_RELEASE` after the patch applies successfully.

It does not merge into `fenix`, create a release tag, push, or publish binaries.

## Resolve conflicts

If the Fenix patch cannot be applied cleanly, the merge remains open on the candidate branch. Resolve
each affected file, stage it, update the baseline marker, and commit the prepared merge:

```powershell
git status
git add <resolved-files>
git add FENIX_UPSTREAM_RELEASE
git commit -m "Update Fenix baseline to Firefox Android 155.0.1"
```

To abandon the candidate safely:

```powershell
git merge --abort
git switch fenix
git branch -D sync/firefox-android-155.0.1
```

After manually completing a conflicted sync, update `FENIX_UPSTREAM_RELEASE` to the new version.

## Validate the candidate

At minimum:

```powershell
.\tools\fenix\mach-local.ps1 gradle fenix:spotlessKotlinCheck
.\tools\fenix\mach-local.ps1 gradle fenix:testDebugUnitTest
.\tools\fenix\mach-local.ps1 gradle fenix:assembleDebug
.\tools\fenix\build-release-local.ps1 -UseUpstreamGecko -Abi arm64-v8a
```

Also install the debug APK and manually verify:

- tab-group link routing and context menus;
- group-only multi-select, remove, delete, and undo;
- toolbar/menu positioning with gesture and three-button navigation;
- light and dark themes;
- absence of password, personal-information, sync, and Android autofill entry points;
- simplified Chinese strings;
- package name, app name, and version display.

Run the full source-documentation gate with a new output directory after each baseline update. The
command, failure classification, and upstream dependency policy are documented in
[FENIX_DOCS_TOOLCHAIN.md](FENIX_DOCS_TOOLCHAIN.md). Keep documentation toolchain compatibility fixes
separate from Android product and release commits.

## Promote the candidate

Commit the updated baseline marker and any conflict resolutions, then merge the candidate into
`fenix`:

```powershell
git add FENIX_UPSTREAM_RELEASE
git commit -m "Update Fenix baseline to Firefox Android 155.0.1"
git switch fenix
git merge --ff-only sync/firefox-android-155.0.1
git tag -a fenix-155.0.1-r1 -m "Fenix 155.0.1-r1"
git push origin fenix fenix-155.0.1-r1
```

## Manual synchronization policy

Baseline updates are intentionally initiated, reviewed, validated, and promoted manually. There is
no scheduled GitHub Actions workflow that detects a new Firefox Android release or merges it into
`fenix`. The fork changes product behavior across enough upstream-owned Android code that a clean
textual patch application is not sufficient evidence of a correct update. Each baseline change must
also apply the activity-removal policy, reconcile upstream features that overlap Fenix behavior,
review branding and localization, and complete the validation checklist above.

Keep `tools/fenix/sync-official-release.ps1` as the mechanical preparation step. It fetches the exact
old and new official tags, creates a candidate branch, and applies the upstream tree delta. It must
not be treated as approval to merge: resolve conflicts file by file, review the complete candidate,
run the required validation, and promote it with the manual procedure above.

Keep the upstream release tag unchanged. Fenix tags identify the fork revision and must never be used
to impersonate an official Mozilla release.

## First upstream merge: Firefox Android 155.0

The Firefox Android 155.0 update was the first upstream synchronization performed after this fork's
initial Fenix baseline. The starting point was `fenix-154.0.1-r8`, with
`FIREFOX-ANDROID_154_0_1_RELEASE` recorded in `FENIX_UPSTREAM_RELEASE`.

The manually dispatched workflow run [33509955749](https://github.com/aenerv7/fenix/actions/runs/33509955749)
successfully found `FIREFOX-ANDROID_155_0_RELEASE`, but its synchronization job stopped on 27 merge
conflicts. The failed workflow left `fenix` unchanged, so the update was completed in a separate
candidate worktree on `sync/firefox-android-155.0`.

The manual procedure was:

1. Fetch the exact official 154.0.1 and 155.0 release tags and run
   `tools/fenix/sync-official-release.ps1 -Version 155.0`.
2. Apply the official tree delta to the candidate and resolve conflicts file by file. Existing Fenix
   behavior and local-only files were preserved when they did not conflict with the 155.0 APIs.
3. Reconnect local tab-group routing, scoped multi-select, Fenix branding, missing Simplified Chinese
   strings, IP protection entry points, and other documented QoL changes where the upstream layout
   had moved them.
4. Remove only obsolete code that had no production references after the API update, and update the
   affected tests and resource keys. Do not restore a local feature only because it existed in the
   previous baseline.
5. Apply the limited-time activity policy before preserving upstream-only additions. An activity
   tied to a finished event, campaign, tournament, experiment, or other fixed end date is removed at
   the product level unless it has been explicitly adopted as a permanent Fenix feature. Remove its
   state, actions, reducers, entry points, controller/interactor code, tests, localized strings, and
   dedicated artwork or other resources. Keep shared infrastructure and unrelated settings whose
   names merely overlap with the activity. In this merge, that policy removed the retired Sports/World
   Cup activity and its flags and artwork, while the unrelated search-optimization settings containing
   the word `sports` were retained.
6. Promote the tested candidate to `fenix`, create the annotated `fenix-155.0-r1` tag, and publish
   the arm64-v8a APK. The release follows the existing Fenix convention and publishes the APK only;
   the local `.idsig` remains available for verification and re-signing but is not a release asset.

The resulting source history is split into focused commits:

- `9c58145ed133`: Firefox Android 155.0 baseline and upstream tree delta;
- `15b02ce5be2e`: Kotlin formatting fixes;
- `d68c9c9c32dc`: compatibility conflict resolutions and removal of dead obsolete files;
- `747944944a84`: test compatibility fixes;
- `a8e6b79f2160`: retired Sports/World Cup resource removal;
- `8800eb3358db`: README release metadata update.

Validation for this first merge included `fenix:ktlint`, `fenix:compileDebugKotlin`, a full Gecko
build, targeted tab-group/browser-use-case unit tests, and the repository release script. The release
script verified 99 Gecko locales including `zh-CN`, matching arm64-v8a native libraries, the package
ID `github.aenerv7.fenix`, and APK Signature Scheme v2/v3. The full Windows unit-test task still has
the documented JNA/native limitation; failures occur while loading `jnidispatch.dll` before affected
test bodies run, so they are not treated as a 155.0 product regression without a Windows-native test
artifact.

The published result is [Fenix 155.0-r1](https://github.com/aenerv7/fenix/releases/tag/fenix-155.0-r1).
Its release notes record the exact source tag and APK SHA-256. Future upstream updates should reuse
this sequence, review each conflict against the current Fenix behavior, and run the limited-time
activity policy before assuming that every upstream file from the previous release should be kept.

## Firefox Android 155.0.1 synchronization

The 155.0.1 update was prepared from the official `FIREFOX-ANDROID_155_0_1_RELEASE` tag in the
candidate worktree `sync/firefox-android-155.0.1`. The upstream delta was merged into the Fenix
155.0-r14 tree and all localization conflicts were resolved in favor of the existing Fenix product
policy, branding, and Simplified Chinese resources. The candidate merge is recorded in commit
`d6a29c7d19da`.

The update preserves the Fenix tab-group behavior that always opens the group sheet fully expanded,
the retired Sports/World Cup removal, privacy and autofill reductions, and Fenix branding. The
release uses the pinned official 155.0.1 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation is prohibited because no Fenix-authored
Gecko or native source changed.

The retained release target is `fenix-155.0.1-r8`, with only the arm64-v8a APK published. The exact official
arm64-v8a versionCode is `2016182530`; the release checklist also verifies all 99 Gecko locales,
native library hashes, application ID, signature schemes, and the final APK checksum.

## Firefox Android 156.0 synchronization

The 156.0 update was prepared from the official `FIREFOX-ANDROID_156_0_RELEASE` tag on the candidate
branch `sync/firefox-android-156.0`. The upstream delta spans about 16.7k files. Conflicts were
resolved file by file in favor of the existing Fenix product policy, branding, and Simplified Chinese
resources; no locale or branding decision was taken from upstream.

The update preserves Fenix branding (`github.aenerv7.fenix`), the tab-group behavior, the IP
Protection entry point, and the removal of password, autofill, sync, and Play Store rating entry
points. The release uses the pinned official 156.0 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation is prohibited because no Fenix-authored
Gecko or native source changed. The exact official arm64-v8a versionCode is `2016183650`.

The 156.0 baseline replaces ktlint with Spotless/ktfmt, so `fenix:ktlint` and `fenix:ktlintFormat` no
longer exist. Use `fenix:spotlessKotlinCheck` to verify formatting and `fenix:spotlessApply` to fix
it. Upstream also made `PreferenceFileInformation.xmlResourceId` nullable for Compose-based settings
screens, renamed `Core.summarizationSettings` to `summarizationSettingsBinding` and added its
`aiFeatureBlockStorage` argument, and renamed the IP Protection pill state from `proxyActiveShown` to
`proxyActivation == ProxyActivation.TurningOn`.

### Silent no-op merge hazard

`tools/fenix/sync-official-release.ps1` applies the upstream delta with a single `git apply --3way`
call. `git apply` is atomic: if any one file fails, it discards the entire patch and leaves the tree
unchanged while the merge commit may still be created. A 156.0 candidate was once committed in that
state: the merge changed only `FENIX_UPSTREAM_RELEASE`, so the source tree stayed on 155.0.1 while
the release metadata declared 156.0 and pinned the 156.0 GeckoView binaries. That mismatch crashed
the app on startup and the release had to be withdrawn.

Files the fork deliberately deleted (autofill, password manager, review prompt, Play Store rating,
Firefox wordmark) are the usual cause: upstream still modifies them, so `git apply` reports
`does not exist in index` and aborts everything.

Always verify a synchronized candidate before committing it:

```powershell
git diff --name-only <fenix-parent> <candidate> | Measure-Object -Line
```

The count must be close to the size of the upstream delta (tens of thousands of files), never one or
two. Apply the delta with `git apply --reject` so failures are isolated into `.rej` files instead of
discarding the whole patch, resolve those files, and confirm that upstream-added files actually exist
in the working tree. Never treat a zero exit code, or a merge commit that merely exists, as evidence
that the delta landed.

A baseline update also advances `CLOBBER` (156.0 carries the 2026-09-09 merge day clobber), so the
existing object directories require a clobber acknowledgement before the next `mach build`. Generated
sources such as `CrashReport.kt` are produced into the object directory from
`toolkit/crashreporter/CrashAnnotations.yaml`; they are not checked in, and a stale copy fails the
Kotlin build with unresolved `Annotation` members until the object directory is regenerated.

## Firefox Android 156.0.1 synchronization

The 156.0.1 update was prepared from the official `FIREFOX-ANDROID_156_0_1_RELEASE` tag on the
candidate branch `sync/firefox-android-156.0.1`, starting from the 156.0 baseline. The upstream delta
spans 306 files and roughly 15k added lines. The candidate changes 309 files against its Fenix parent,
which matches the delta size plus the baseline marker and the two pin files.

All 43 conflicts were confined to the Fenix localization resources `values-*/strings.xml`. They were
resolved with one rule: where `ours` and `theirs` define the same string name, the Fenix line wins
(branding and established terminology); where upstream adds new strings, upstream is taken. Six locales
(fa, hi-rIN, hr, is, sl, sr) contained branding conflicts in which upstream writes Firefox and the fork
writes Fenix; the Fenix wording was kept everywhere. `values-zh-rCN` needed the most care: upstream
removed `customize_toggle_jump_back_in` and `ip_protection_menu_auth_required`, added five VPN location
strings, and restructured the privacy-report and recent-tabs comments. The local duplicate entries that
resulted were removed, and the new strings were translated, restoring zero missing entries against
`values/strings.xml`.

The release uses the pinned official 156.0.1 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation is prohibited because no Fenix-authored
Gecko or native source changed. The exact official arm64-v8a versionCode is `2016185922`.

### Stale staged GeckoView asset

A debug or test Gradle run replaces the object directory's staged GeckoView `omni.ja` with an
`en-US`-only copy. A subsequent `-UseUpstreamGecko` release build imports the correct native libraries
but the Gradle asset-merge tasks still report `UP-TO-DATE`, so the assembled APK keeps the
single-locale `omni.ja` and the release script fails with `has an invalid Gecko locale set`. The first
156.0.1 build attempt failed exactly this way.

Diagnose by reading `res/multilocale.txt` inside `assets/omni.ja` of the assembled APK; it contains
only `en-US` instead of the 99-locale list. Fix by deleting the stale copies under
`<objdir>\dist\geckoview\assets\omni.ja` and
`<objdir>\gradle\build\mobile\android\**\merge*Assets\omni.ja`, then rebuilding with
`-UseUpstreamGecko`. Never repair this by compiling Gecko locally.

## Firefox Android 157.0 synchronization

The 157.0 update was prepared from the official `FIREFOX-ANDROID_157_0_RELEASE` tag on the candidate
branch `sync/firefox-android-157.0`, starting from the 156.0.1 baseline. The upstream delta spans
15460 files and about 1.25M added lines.

The delta was applied with `git apply --reject`, and every rejected file was then reconciled with a
three-way merge against the fork's own revision of that file, using the 156.0.1 blob as the base.
30 files were rejected; 21 of them held 38 real conflicts, all inside `mobile/android/fenix`. Two
rejected paths are files the fork had deleted (the autofill service and the review prompt) that
upstream still modifies; the fork deletions stand. The candidate changes 15458 files against its
Fenix parent, which is the upstream delta minus those two paths.

Upstream changes the fork adopts, with the fork's product policy reapplied:

- `TabsUseCases.removeTab` and `removeTabs` renamed the `excludedTabIds` argument to
  `excludedFallbackTabIds`. The fork's `getExcludedNormalTabIds(closingTabIds)` keeps its extra
  argument and is renamed `getExcludedFallbackNormalTabIds` to match.
- `ExpandedTabGroupActions` gained `onUngroupTabGroupClick`, which the expanded group ignores like
  the other group-level actions. `onAddNewTabClick` stays non-nullable because the fork requires the
  add-tab action to remain visible, so upstream's `else null` branch is not taken.
- The efficiency test framework replaced `groups = listOf("...")` with `setOf(Group.…)` and the
  enumerated `all` list with `scrollTraversalOrder`. The fork keeps its removal of the
  page-summaries and Google Play rating selectors and of their navigation registrations.
- `MenuBanner` was reduced upstream to a wrapper around the components banner, which draws the
  Mozilla illustration. The fork keeps its own text-only banner.
- `GeckoProvider` keeps the fork's reduced API: no autofill or login storage, and no
  `applicationScope` argument on `createRuntime`.
- `TabLayoutTest` and `BrowserToolbarMiddlewareTest` are fork rewrites. Upstream's new tests for the
  tab-group onboarding callback, the homepage-as-new-tab back and forward actions, and the wide
  toolbar were re-added on top of the fork's tests.
- `values-*/strings.xml`: `browser_menu_change_wallpaper` became `browser_menu_customize_homepage`,
  `ip_protection_title` became `ip_protection_settings_title`, and
  `ip_protection_data_limit_reached_snackbar_action` became
  `ip_protection_open_settings_snackbar_action`. Branding conflicts keep the Fenix wording.

The delta adds no fixed-term activity, so the activity-removal policy had nothing to remove.
Branding improved: upstream deleted the `fox_alert_crash_dark` and `fox_alert_crash_light` fox
vectors used by the startup crash screen and replaced them with the non-fox `ic_kit_plug_error`,
`kit_plug_error`, and `kit_devices_sync*` illustrations.

`values-zh-rCN` has no missing entry against `values/strings.xml` and no duplicate name: the two new
strings were translated, and the two renamed entries reuse the established wording.

The release uses the pinned official 157.0 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation is prohibited because no Fenix-authored
Gecko or native source changed. The exact official arm64-v8a versionCode is `2016186458`.

### Stale generated crash-annotation sources

`CrashReport.kt` and `CrashReport.java` are generated into the object directory from
`CrashAnnotations.yaml` through `load.py` and `generate.py`. The copies left by an earlier baseline
no longer matched the annotations the Android Components sources use, and Gradle's up-to-date checks
had hidden the mismatch until the merge invalidated those tasks. `mach build faster` cannot repair
them on this host: `third_party/angle` generates `angle_commit.h` with `file_generate_wrapper.py`
and the wrapper passes `/third_party/angle/` as the working directory, which does not exist on
Windows (`NotADirectoryError`). Regenerate the two files directly with the mach build virtualenv
Python, passing forward-slash paths so that `generate.py` can derive the package name, and never by
compiling Gecko for a release.

## Firefox Android 157.0.1 synchronization

The 157.0.1 update was prepared from the official `FIREFOX-ANDROID_157_0_1_RELEASE` tag on the
candidate branch `sync/firefox-android-157.0.1`, starting from the 157.0 baseline. The upstream delta
spans 343 files (54 added, 1 deleted, 288 modified).

The delta applied with `git apply --3way` left conflicts in 9 `mobile/android/fenix`
`values-*/strings.xml` files (`values-el`, `values-en-rCA`, `values-es-rCL`, `values-hu`,
`values-lv`, `values-oc`, `values-tt`, `values-uk`, `values-zh-rCN`). Every hunk was resolved on the
fork side, and the genuinely new upstream translations whose name exists in the fork's
`values/strings.xml` were then appended. This keeps the fork's branding and its removed entries
while matching the fork's string set. The candidate changes 344 files against its Fenix parent (the
343 upstream changes plus `FENIX_UPSTREAM_RELEASE`).

`values-zh-rCN` remains complete: no missing entry against `values/strings.xml` and no duplicate
name. Upstream added translations only for existing strings in the other eight conflicted locales;
it added and removed no English string in this patch release.

The release uses the pinned official 157.0.1 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation is prohibited because no Fenix-authored
Gecko or native source changed. The exact official arm64-v8a versionCode is `2016188626`.

## Firefox Android 158.0 synchronization

The 158.0 update was prepared from the official `FIREFOX-ANDROID_158_0_RELEASE` tag
(`3c71aeacdb29`) on the candidate branch `sync/firefox-android-158.0`, starting from the 157.0 baseline
that this clone still had. The upstream delta spans 15042 files from 157.0; from the 157.0.1 baseline
that the remote branch reached in parallel it spans 14748 files.

### Integrating the parallel 157.0.1 baseline

The remote `fenix` branch gained its 157.0.1 synchronization (baseline commit, artifact pins,
documentation, documentation gate record) while this clone was still on 157.0, so those commits were
merged into the 158.0 branch instead of being replaced, and the release candidate is that merge:
14763 files change against its first parent, the 157.0.1 baseline.

The merge conflicted in 40 files. Version stamps and upstream files whose 157.0.1 change is contained
in 158.0 take the 158.0 side. The 15 fenix `values-*/strings.xml` conflicts resolve to content
identical to the 158.0 tree: every string name the 157.0.1 side carried was already present with the
same text. `mobile/android/fenix` and `mobile/android/android-components` are therefore unchanged
against the revision the release APK was built from, and the APK did not need a rebuild. The changelog,
sync, and documentation-toolchain documents keep both baseline sections.

### Three-way merge instead of a patch application

The delta was not applied with `git apply`. The upstream diff was fed to

```text
git merge-tree --write-tree --merge-base=FIREFOX-ANDROID_157_0_RELEASE HEAD FIREFOX-ANDROID_158_0_RELEASE
```

and the resulting tree became a merge commit whose second parent is the 158.0 tag. This removes the
silent no-op hazard documented for the 156.0 synchronization: every file the fork did not touch takes
upstream's new content, files the fork did touch receive the merge of both edits, and only files
where the two sides change the same lines carry conflict markers. For this delta that is 31 files
with 46 conflict blocks, all inside `mobile/android/fenix` plus the root `AGENTS.md`; the same delta
through `git apply --reject` rejects 70 files, because a patch cannot merge hunks that a real
three-way merge resolves.

The candidate changes 15040 files against its Fenix parent, which is the upstream delta from 157.0
minus the fork's rename/delete pair for the Mozilla wordmark.

### Upstream moves the fork adopts

- Tab-group storage moved out of the app into the android-components module
  `feature-tabgroups-storage`. The fork's imports become
  `mozilla.components.feature.tabgroups.storage.{data,database,repository,fakes}`, and
  `createTabGroupWithTabs` receives the tab ids inside `TabGroup(tabIds = …)`.
- `TabInteractionHandler` became `ItemInteractionHandler`, `TabItemInteractionState` became
  `ItemInteractionState`, and the tab item animations moved from `SharedTabItemUi.kt` into the new
  `tabstray/ui/tabitems/TabItemAnimations.kt`.
- `TabGroupMiddleware` moved to `org.mozilla.fenix.tabgroups.middleware`.
- `TabGroupAction.TabAddedToGroup` became `TabAddedToExistingTabGroup`; upstream's
  `TabAddedToNewTabGroup` is still an empty branch (bug 2069535).
- Upstream renamed `Wordmark.kt` to `WordmarkAndLogo.kt` and reworked it. The fork keeps its own
  rabbit wordmark and its deletion of the Mozilla one, so the upstream file stays deleted.
- `MenuAction.Navigate.EditBookmark` gained `guidToEdit`, and upstream's new menu provider classes
  are kept. The fork's removal of the passwords entry — the `MainMenu` library item, the
  `onPasswordsMenuClick` parameter, `MenuAction.Navigate.Passwords`, and its navigation and
  telemetry branches — is re-applied to the new structure.

### Fork behaviour reapplied

- `TabItemAnimations.kt` is new upstream code, so the fork's item animation policy had to be applied
  to it again: `defaultGridItemAnimation` and `defaultListItemAnimation` pass `fadeOutSpec = null`
  unconditionally, so a removed item leaves the layout instead of fading out detached from it.
- The expanded group keeps its group-scoped multi-select, its `selectionBanner`/`selectionMenu`
  overlays, the system Back handler that consumes Back while that toolbar is open, and the
  always-visible add-new-tab action.
- `TabStorageMiddleware` keeps the fork's storage actions for tabs removed from a group, tabs closed
  from a group, and undo that restores tabs into their group.
- The limited-time activity policy had nothing to remove: the delta adds no campaign, tournament, or
  other fixed-term activity.
- `values-zh-rCN` gained the 17 names that the 158.0 delta adds to `values/strings.xml`, translated
  with the terminology already used in that file; it has no missing name and no duplicate name.

### Release pins

The release uses the pinned official 158.0 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation is prohibited because no Fenix-authored
Gecko or native source changed. The exact official arm64-v8a versionCode is `2016189050`, and the
official APK SHA-256 is `4E57F3D92B5F77FEAB700D454E8EFB5030279855A2BAE7DB1A14521AC60DF466`.

### Three-way merge hazards

A merge tree is not self-validating either. `git merge-tree` resolves a file whenever the two sides
edit different regions, which hides the case where upstream rewrote the region the fork had customised
into a different shape. Four files lost fork code that way and had to be rebuilt by hand:

- `tabgroups/ExpandedTabGroup.kt`: upstream's version has no group selection toolbar, no BackHandler,
  no snackbar and no `FixedBottomPopupPositionProvider`.
- `tabstray/ui/TabManagementFragment.kt`: `RenderExpandedTabGroup` lost its selection mode,
  `onExitSelectMode`, `onBack`, `onItemLongClick`, `selectionBanner`, `selectionMenu` and
  `snackbarHostState`, and upstream's `if (homepageAsNewTabEnabled) … else null` would have hidden
  the add-new-tab action.
- `tabstray/ui/tabitems/SharedTabItemUi.kt`: the fork's animation tail duplicated what upstream moved
  into `TabItemAnimations.kt`.
- `tabstray/data/TabsTrayItem.kt`: `shouldFullyExpandOnFirstOpen` and its two count constants
  disappeared while four callers remained.

Two API divergences also need a decision rather than a merge:

- The fork replaced upstream's `BottomSheetSceneStrategy.bottomSheet(fullyExpandOnFirstOpen = …)` with
  its own `skipOpeningAnimation`, which starts the sheet in the expanded state instead of expanding it
  after a delay. Upstream's new callers in `tabgroups/flow/TabGroupFlowFragment.kt` and
  `tabstray/ui/TabManagementFragment.kt` are mapped onto the fork's parameter.
- Because the fork adds `SelectedTabsRemovedFromGroup`, `SelectedTabsClosedFromGroup` and
  `RestoreTabsToGroup` to `TabGroupAction`, upstream's new exhaustive `when` statements in
  `tabgroups/flow/TabGroupFlowReducer.kt` and `tabgroups/flow/TabGroupFlowTelemetryMiddleware.kt`
  list them as no-ops.

`BackgroundServicesTest.kt` is reverted to the fork's revision: the automotive tests upstream adds
there cover the password and credit-card sync engines the fork removes, and they construct
`BackgroundServices` with storage arguments the fork's constructor does not take.

Named arguments the fork adds at a call site are the quietest loss of all: they leave no dangling
reference, so the file compiles and the behaviour simply reverts. Rebuilding
`tabstray/ui/TabManagementFragment.kt` from upstream dropped `skipPartiallyExpanded = true` and
`modalBottomSheetProperties = ModalBottomSheetProperties(shouldDismissOnBackPress = false)` from the
expanded-group sheet entry, which put the group sheet back into the partially expanded state that the
fork removes. When a merge resolution rewrites a file from upstream, diff the fork's call sites in that
file (`git diff HEAD^1 <candidate> -- <file>` plus the previous baseline) and check every named
argument the fork had added. Keep such a set of arguments in one named helper rather than repeating it
at each call site, and assert it in a unit test: the group sheet now goes through
`BottomSheetSceneStrategy.tabGroupSheet`, covered by `BottomSheetSceneStrategyTest`.

### Toolchain updates the baseline forces

`python/mozboot/mozboot/android.py` raises three pinned toolchain versions, and configure dies when the
installed tool reports a different one, so the local toolchain state had to be updated before the first
configure:

- `NDK_VERSION` `r29` → `r30`, installed as `.mozbuild/android-ndk-r30`;
- `CMDLINE_TOOLS_VERSION` `21.0` → `23.0`, installed as
  `.mozbuild/android-sdk-windows/cmdline-tools/23.0`;
- the Gradle JDK `17.0.18+8` → `17.0.20.1+1`, installed under `.mozbuild/jdk`.

`tools/fenix/mach-local.ps1` points `ANDROID_NDK_HOME`, the `PATH` command-line tools entry, and
`JAVA_HOME` at those directories.

The baseline also adds a `CbindgenHeader` for the new `dom/push/rust` crate, and its generation runs
`cargo metadata --frozen` with the object directory's `.cargo/config.toml`. That file is a preprocessed
copy of `.cargo/config.toml.in` and is only rewritten by the `misc` target, so an object directory left
over from an older baseline keeps the old git source pins and cargo fails with
`failed to load source for dependency` (or cbindgen reports `Unable to find dom_push`). Run
`mach build misc` once after a baseline update to regenerate it before `mach build faster`.

The baseline also changes the `build` command-site definition, so mach recreates
`.mozbuild/srcdirs/<srcdir>/_virtualenvs/build`. On Windows, Gradle runs `mach configure` through that
virtualenv's `python.exe`, and mach cannot delete the interpreter it is running under, so `:machConfigure`
fails with `PermissionError: [WinError 5] ... Scripts/python.exe`. Run one build-site command through
`tools/fenix/mach-local.ps1` (for example `configure`) so the virtualenv is rebuilt under MozillaBuild's
Python before Gradle is invoked again.

## Firefox Android 158.0.1 synchronization

The 158.0.1 update was prepared from the official `FIREFOX-ANDROID_158_0_1_RELEASE` tag
(`9378fbc58660`) on the candidate branch `sync/firefox-android-158.0.1`, starting from the 158.0-r2
tree. The upstream delta spans 395 files (8586 insertions, 7245 deletions) and is almost entirely
localization. The Fenix-side code changes are an Application Services bump to 158.0.1, the new
Merino manifest, and `initial_experiments.json`; no GeckoView, Gecko, C++, or Rust source changes.

The delta was applied with `git apply --3way`. Ten fenix `values-*/strings.xml` files conflicted
(`values-fa`, `values-fy-rNL`, `values-hy-rAM`, `values-kk`, `values-lv`, `values-pl`,
`values-pt-rBR`, `values-sk`, `values-uk`, `values-zh-rCN`). The delta changes no English string in
`values/strings.xml` or `values/arrays.xml`, so every conflict re-translates a name the fork already
carries and was resolved on the fork side.

The candidate changes 386 files against its Fenix parent: the 385 upstream files whose contents
differ, plus `FENIX_UPSTREAM_RELEASE`. The ten conflicted locale files resolve to the fork's existing
content, so they do not appear in that count. `values-zh-rCN` still has no missing entry against
`values/strings.xml` and no duplicate name.

The release uses the pinned official 158.0.1 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation is prohibited because no Fenix-authored
Gecko or native source changed. The exact official arm64-v8a versionCode is `2016191346`, and the
official APK SHA-256 is `A5F247C6729BBAE1F970AA7FEB58AB7CA55570241D4BF536A9B3DE602477CA11`.

## Firefox Android 158.0.2 synchronization

The 158.0.2 update was prepared from the official `FIREFOX-ANDROID_158_0_2_RELEASE` tag
(`08d23041955657e661eef22c8fdc967735300233`) on the candidate branch `sync/firefox-android-158.0.2`,
starting from the 158.0.1-r2 tree. The upstream delta spans seven files: the four version stamps
(`browser/config/version.txt`, `browser/config/version_display.txt`, `config/milestone.txt`,
`mobile/android/version.txt`) and the OneCRL startup fix in
`security/manager/ssl/RemoteSecuritySettings.sys.mjs`, which loads the bundled revocation list at
startup so the bundled eMudhra intermediate revocations are enforced before the first Remote Settings
sync, together with its xpcshell test `test_onecrl_loads_bundle.js` and its manifest entry.

The delta applied with `git apply --3way` without conflicts. No `mobile/android/fenix` file changed, so
no fork behaviour had to be reapplied and no localization work was needed; `values-zh-rCN` is untouched.
The candidate changes ten files against its Fenix parent: the seven upstream files plus
`FENIX_UPSTREAM_RELEASE`, `FENIX_UPSTREAM_VERSION_CODES.json`, and `FENIX_UPSTREAM_GECKOVIEW.json`.

The OneCRL fix is Gecko JavaScript, not C++, Rust, or Gecko locale source, so it ships through the
pinned official 158.0.2 arm64-v8a GeckoView package recorded in `FENIX_UPSTREAM_GECKOVIEW.json`; local
GeckoView compilation is prohibited because no Fenix-authored native source changed. The exact official
arm64-v8a versionCode is `2016191570`, and the official APK SHA-256 is
`46A588B9F33C261E8CDA9549426FC0118FDE517CB87087633C11000D3E8099D5`.

## Firefox Android 159.0 synchronization

The 159.0 update was prepared from the official `FIREFOX-ANDROID_159_0_RELEASE` tag
(`9a2dc53c369c`) on the candidate branch `sync/firefox-android-159.0`, starting from the 158.0.2-r1
tree. The upstream delta spans 10858 files (1576 added, 683 deleted, 8540 modified).

`git apply --3way` rejected the delta atomically, so the tree was built with

```text
git merge-tree --write-tree --merge-base=FIREFOX-ANDROID_158_0_2_RELEASE HEAD FIREFOX-ANDROID_159_0_RELEASE
```

and that tree (`0591d86`) became merge commit `b240a026`, whose second parent is the 159.0 tag. The
candidate changes 10858 files against its Fenix parent, the same count as the upstream delta. 29 files
conflicted: 19 carried conflict markers and 10 were delete/modify pairs for features the fork removes.

Upstream changes the fork adopts, with its product policy reapplied:

- Account settings sync controls were refactored to the `SyncEngineUiData` enum plus
  `AccountSettingsSwitchPreference`, and the screen gained a legacy layout
  (`account_settings_preferences_old_ui.xml`). The fork keeps only `HISTORY`, `BOOKMARKS`, and `TABS`;
  the passwords, credit-card, and address entries and the PIN-warning path are removed from both
  layouts and from the fragment, and `updateSyncedDataSectionDescription` only counts the remaining
  engines.
- The menu moved to per-item providers (`MenuItemProvidersFactory`, `FenixMenuItem`). The fork maps
  `FenixMenuItem.Passwords` to an `EmptyMenuItemProvider` and removed the provider and its tests, so the
  passwords entry cannot reappear through the new menu path.
- `gradlew.bat` gained upstream's `goto exitWithErrorLevel` handling; the fork's `GRADLE_USER_HOME`
  default is kept on the same command line.
- `tools/moz.build` lists both `rb/test/python.toml` and `moztreedocs/test/python.toml` because the
  merged tree carries both manifests.
- `values-kmr` and `values-skr` keep the fork's Fenix wording for the conflicting strings and take the
  upstream strings that the delta adds. `values-zh-rCN` is untouched because this delta adds no English
  string.

Fork behaviour reapplied:

- The review prompt (`ReviewPromptMiddleware`, `ShowReviewPromptBinding`,
  `CustomReviewPromptBottomSheetFragment`, `PlayStoreReviewPromptController` and their tests) and
  `OpenPasswordManagerIntentProcessor` stay deleted.
- `MenuBanner` keeps the fork's text-only banner instead of upstream's illustrated component banner.
  Upstream removed `browser_menu_default_banner_dismiss_promotion`, so that English string is restored
  locally; `values-zh-rCN` already carried its translation.
- `SupportUtils` keeps the fork's project URLs. Its test keeps those assertions and adds upstream's
  DNS-over-HTTPS local-provider assertion.
- The autofill service registration that upstream added to `FenixApplication` is removed again.

Release pins: the delta changes Gecko, so the baseline advances `CLOBBER` with the 2026-10-21 merge-day
clobber and a debug build needs a full local Gecko rebuild. The release itself still uses the pinned
official 159.0 arm64-v8a GeckoView package recorded in `FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView
compilation remains prohibited because no Fenix-authored native source changed. The exact official
arm64-v8a versionCode is `2016191882`, and the official APK SHA-256 is
`F78E11ABC85C59DD7AAB03DD8F926AC62DF99731CCF62EC6EC937C18B3E33AA9`.

## Firefox Android 159.0.1 synchronization

The 159.0.1 update was prepared from the official `FIREFOX-ANDROID_159_0_1_RELEASE` tag
(`6181e6b5f28a`) on the candidate branch `sync/firefox-android-159.0.1`, starting from the 159.0-r4
tree. The upstream delta spans 407 files (367 modified, 23 added, 16 deleted, one rename). Apart from
the version stamps it is localization, tzdata, WebAuthn related-origin, and `gfx`/`layout` fixes; no
Fenix-authored source is involved.

`git apply --3way` rejected the delta, so the tree came from `git merge-tree --write-tree` with the
159.0 tag as the merge base. 87 files conflicted: 85 `values-*/strings.xml` files and
`TabManagementFragment.kt` with its test.

The locale conflicts are re-translations of strings the fork already carries, and this delta adds no
English string, so every locale resolves to the fork's content. The candidate changes 325 files against
its Fenix parent: the 407 upstream files minus those 85 locales, which stay identical to the fork, plus
`FENIX_UPSTREAM_RELEASE`, `FENIX_UPSTREAM_VERSION_CODES.json`, and `FENIX_UPSTREAM_GECKOVIEW.json`.

`TabManagementFragment` upstream fix guards the bookmark snackbar against a detached fragment:

```kotlin
val viewLifecycleOwner = viewLifecycleOwnerLiveData.value ?: return
```

and posts the snackbar on that owner's lifecycle scope. Upstream also changed the parameter to
`parentFolderTitle: String?`; the fork keeps its `parentFolder: BookmarkNode?` API because its
controller still passes the node, and adds the guard and the owner scope. The test switches to
upstream's `assertNoUncaughtException` form and gains the synced-tab undo case.

The release uses the pinned official 159.0.1 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation remains prohibited because no
Fenix-authored native source changed. The exact official arm64-v8a versionCode is `2016193994`, and the
official APK SHA-256 is `E607E581C5E6ED6D69B8192D3E3AB6404610635277BB7DC5C0787289489375DB`.

## Firefox Android 160.0 synchronization

The 160.0 update was prepared from the official `FIREFOX-ANDROID_160_0_RELEASE` tag (`2887d9de1f69`)
on the candidate branch `sync/firefox-android-160.0`, starting from the 159.0.1-r2 tree. The upstream
delta spans 13018 files (809062 insertions, 507862 deletions). `git apply --3way` rejected it
atomically, so the tree came from `git merge-tree --write-tree` with the 159.0.1 tag as the merge
base, and the candidate changes 13013 files against its Fenix parent.

### Line endings, not content, caused most conflicts

`git merge-tree` reported 60 conflicted paths, but most of them are not real conflicts: the fork's
committed `mobile/android/fenix/app/src/main/res/values/strings.xml` and 42 locale files use CRLF,
while upstream's copies use LF. Git treats every line as changed on both sides, so a whitespace-insensitive
diff of the English file against 159.0.1 is 11 insertions and 51 deletions while the raw diff is 8444
changed lines.

Resolve those files by merging line-ending-normalized copies, not through the conflict-marked tree.
`.tmp/eolmerge.ps1` extracts each of the three sides, converts them to LF, runs `git merge-file`, and
reports the remaining conflicts; only 30 files still conflicted after normalization, of which five are
binary artwork. Convert each result back to the file's committed line-ending style before staging:
`.tmp/normalize-eol.ps1` compares every modified file with its `HEAD` blob and rewrites the worktree
side, because `Set-Content` and `WriteAllLines` silently convert a LF file to CRLF on Windows. A
staged diff that is much larger than `--ignore-cr-at-eol` reports means this step was skipped.

### Upstream moves the fork adopts

- The draggable tab UI moved from `org.mozilla.fenix.tabstray.browser.compose.interactable` into the
  android-components module `components/compose/draggable`, including `ItemInteractionHandler`,
  `ItemInteractionState`, `Elevation`, and the item animations (`DraggableItemAnimations.kt`). The
  fork's drag-offset fix therefore moves into `InteractableList.kt` and must be reapplied there:
  `resetImmediately`, `resetForItemChange`, the `draggedItemLayoutOffset` cache that
  `computeItemOffset` subtracts when the dragged item has left the layout, and the
  `resetState` guard that clears `previousKeyOfDraggedItem` when nothing is dragged. Upstream removed
  `ListInteractionState.itemSize`; the merged code uses `draggedItem.size` and `mode.source.size`.
- `TabGroupMiddleware` keeps the fork's `tabGroupLinkUseCases` and `isTabGroupingEnabled` parameters
  and gains upstream's `scope = applicationScope` argument at the `Core` call site.
- `TabItemAnimations.kt` loses `defaultGridItemAnimation` and `defaultListItemAnimation` because
  upstream moved them to `DraggableItemAnimations.kt`. The fork's animation policy has to be applied
  to the new file: both functions pass `fadeOutSpec = null` unconditionally so a removed item leaves
  the layout instead of fading out detached from it.
- The search widget moved to Glance (`widget/glance/*`, `SearchWidgets`, `SearchWidgetIntents`). The
  fork keeps its own `setIcon`, which draws `ic_launcher_rabbit_foreground` instead of the selected
  app icon, so the icon-picker imports do not come back.
- `ExpandedTabGroup` imports `ItemInteractionHandler` and `NoOpItemInteractionHandler` from the new
  android-components package and keeps the fork's snackbar import.

### Fork behaviour reapplied

- `FenixApplication` gains `queuePublishSearchBarWidgetPreviews` and never calls
  `queueUpdateAutofillServiceState`; the autofill service stays unregistered.
- `settings/logins/PasswordsMenuItemProvider.kt` and its test stay deleted; `FenixMenuItem.Passwords`
  still maps to an `EmptyMenuItemProvider`.
- The `beta` and `release` `AndroidManifest.xml` files the fork deletes stay deleted, including
  upstream's `tools:ignore="Deprecated"` addition.
- The four `fenix_search_widget.webp` widget images keep the fork's rabbit artwork.
- `SettingsPage.kt` keeps the fork's removal of the page-summaries, AI-controls, and Google Play
  rating navigation registrations.
- `IntentReceiverActivityTest` keeps upstream's pairing-link cases and drops the password-manager
  case, whose `passwordManagerIntentProcessor` no longer exists.
- `TabLayoutTest` imports `ItemInteractionHandler` from android-components and keeps
  `TabsTrayItem`, which its rewritten fixtures still use.

### Localization

`values/strings.xml` merged cleanly once line endings were normalized: it keeps the fork's five
additions (`about_fenix_revision`, `browser_menu_default_banner_dismiss_promotion`, the multiselect
"remove from group" label, and the two "open link in tab group" labels), its removal of the unused
app-icon variants, and upstream's new strings, including the Glance widget descriptions, the library
selection description, and the renamed `pdf_tools_sign_content_description_2`.

`values-zh-rCN` was not conflicted but gains no upstream translation for the 26 names this baseline
adds, so those were translated with the file's established terminology and inserted next to their
siblings: the Glance widget descriptions, the sync category and device-name labels, the sign-out
dialog, the Google Lens camera states, and `pdf_tools_sign_content_description_2`. The file has no
missing name against `values/strings.xml` and no duplicate name. The 14 conflicted locales resolve to
the fork's wording for names both sides translate, and take upstream's translation for the new names
it actually carries.

### Release pins and hazards

The delta advances `CLOBBER` to the 2026-11-04 merge-day clobber, so a debug build needs a full local
Gecko rebuild; the release uses the pinned official 160.0 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json` through `-UseUpstreamGecko`, and local GeckoView compilation remains
prohibited because no Fenix-authored Gecko, C++, Rust, or Gecko locale source changed. The exact
official arm64-v8a versionCode is `2016194410`, and the official APK SHA-256 is
`0D0C677A87633F9DD14B3DD1BCD7530874D59C7E2D042D1CD340F4FE215F692D`.

The baseline changes Gradle, AGP, and the mach site pins. `python/sites/mach.txt` still requests
`platformdirs==4.13.0` while the vendored copy is `4.14.5`, so the mach virtualenv logs
`No solution found when resolving dependencies` and continues without the optional pin; Gradle tasks
and `mach doc` still run.

## Firefox Android 160.0.1 synchronization

The 160.0.1 update was prepared from the official `FIREFOX-ANDROID_160_0_1_RELEASE` tag
(`58fed86b1b68`) on the candidate branch `sync/firefox-android-160.0.1`, starting from the 160.0-r6
tree. The upstream delta spans 560 files (552 modified, 8 added; 65467 insertions, 69313 deletions).
It is tzdata, `gfx`/`gl`, WebGL, APZ, selection and media fixes, the neqo HTTP/3 glue, remote-settings
dumps, version stamps, and locale re-translations; no Fenix-authored source is involved.

`git apply --3way` rejected the delta, and 114 paths conflicted: every
`mobile/android/fenix/app/src/main/res/values-*/strings.xml`, the same line-ending noise the 160.0
merge had. The delta adds no English string, so each conflicted locale resolves to the fork's content
and the candidate changes 449 files against its Fenix parent: the 560 upstream files minus the 114
locale files that stay at fork content, plus `FENIX_UPSTREAM_RELEASE`,
`FENIX_UPSTREAM_VERSION_CODES.json`, and `FENIX_UPSTREAM_GECKOVIEW.json`. `values-zh-rCN` is one of
them and keeps no missing and no duplicate name against `values/strings.xml`.

The upstream Fenix and android-components changes apply cleanly on top of the fork's behaviour:
`FenixApplication` gains only the worker initialization exception handler and keeps the search-bar
widget previews and the disabled autofill state; `GleanHelper` and `GleanMetricsService` register the
Nimbus targeting-context ping; `OnboardingScreen` guards the impression against a missing page;
`FilePicker`, `BrowserIcons`/`IconResourceComparator`, and `AppLinksUseCases` take the upstream fixes.

The release uses the pinned official 160.0.1 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation remains prohibited because no
Fenix-authored native source changed. The exact official arm64-v8a versionCode is `2016196674`, and
the official APK SHA-256 is `1C811BBDC8D7488B9340D379889CF04105525596D21A7C596B3A664D833858EA`.
No file under `docs/` changed, so the documentation gate keeps the baseline merge result.

## Firefox Android 161.0 synchronization

The 161.0 update was prepared from the official `FIREFOX-ANDROID_161_0_RELEASE` tag (`9c70d5d48c86`) on
the candidate branch `sync/firefox-android-161.0`, starting from the 160.0.1-r1 tree. The upstream delta
spans 10813 files (1929 added, 694 deleted, 8153 modified, 37 renamed; 650696 insertions, 259307
deletions). `git apply --3way` rejected it, so the tree came from `git merge-tree --write-tree` with the
160.0.1 tag as the merge base. 45 paths conflicted: 23 locale `values-*/strings.xml`, the English
`values/strings.xml`, and 21 `mobile/android/fenix` files, including three delete/modify pairs for
features the fork removes and one add/add artwork file.

### Conflicts

Line endings again produced most of them: the fork's `values/strings.xml` and its locale files are CRLF
while upstream's are LF, so every line differs on both sides. Each conflicted text file was merged from
line-ending-normalized copies with `git merge-file`; 20 locale files still conflicted, and every hunk was
a re-translation of a string the fork already carries, so they resolved to the fork. Locale files then
received upstream's translation for each name the English file gained, and `values-zh-rCN` received 27
hand-written translations because upstream carries none for them; it has no missing name against
`values/strings.xml` and no duplicate name.

### Upstream moves the fork adopts

- Tab data moved into the android-components module `feature-tabdata-coordinator`: `TabDataCoordinator`,
  `TabsSnapshot`, and the new `TabsSnapshotMapper` now build the tray models, and `TabStorageMiddleware`
  shrank to a thin delegator. The fork's `transformTabData` disappears with it because the upstream mapper
  implements the same ordering. The fork keeps a `tabGroupRepository` argument for its three extra actions
  (`SelectedTabsRemovedFromGroup`, `SelectedTabsClosedFromGroup`, `RestoreTabsToGroup`), which the
  coordinator does not expose.
- `TabsTrayReducer` calls upstream's `withStorageUpdate`; the fork's auto-open of a focused group is
  applied on top of the result.
- The homepage experimental header is gone upstream: `ExperimentalHomepageHeader`,
  `HeaderState.Experimental`, and the news-button animation went with it, and the home toolbar gains the
  Stories and private-mode actions. The fork's `NewTabShortcut` action and
  `AddNewTabFromToolbarShortcut` handler are kept.
- `MenuItemProvider` now emits `itemsFlow: StateFlow<List<MenuItem>>`, so the fork's
  `EmptyMenuItemProvider` returns an empty list, and `HistoryMenuItemProvider` takes the `MenuTarget`.
- Upstream deleted `LazyMonitored.kt`, so the fork's remaining `lazyMonitored` sites use `by lazy`.
- `TabsTrayTelemetryMiddleware` lists the fork-only `TabGroupTabLongClicked` action as a no-op.

### Fork behaviour reapplied

- The three extra tab-group actions keep their repository writes. `TabStorageMiddlewareTest` keeps the
  fork's tests for them plus its focused-group auto-open, last-ungrouped-tab, and noncontiguous-group
  index cases, ported to the new `TabDataCoordinator` fixtures.
- Password and autofill entry points stay removed: `FenixMenuItem.Passwords` maps to
  `EmptyMenuItemProvider`, `PasswordsMenuItemProvider` and its test stay deleted, the autofill service is
  not registered, and the review prompt stays out.
- `TabsTrayBanner` keeps the fork's three-dot multi-select menu and its
  `AboveToolbarMenuPositionProvider`; the beta and release `AndroidManifest.xml` files stay deleted.

### Limited-time activity policy

The delta adds the Wrexham A.F.C. homepage widget: the `homepage-wrexham-widget` Nimbus feature, 13 files
under `org.mozilla.fenix.home.sports`, 25 club badge drawables, the Wrexham wallpaper collection entry,
its two preference keys, and 25 `wrex_widget_*` strings. It is a fixed-term sponsorship campaign, so it is
removed at the product level: sources, artwork, settings, entry points, strings, Nimbus feature, and its
test cases. The unrelated awesomebar sports suggestions (`shouldShowSearchOptimizationSportCard`) are
retained.

### Release pins and hazards

The release uses the pinned official 161.0 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView packaging remains prohibited because no Fenix-authored
Gecko, C++, Rust, or Gecko locale source changed. The exact official arm64-v8a versionCode is `2016197106`,
and the official APK SHA-256 is
`47572915A37E1B45FA92AA8BF16DE57127F962EE014AADE02AF570ECE9EF6967`.

The delta advances `CLOBBER` to the 2026-11-18 merge-day clobber. `mach build faster` therefore reports the
missing `CLOBBER` acknowledgement and empties `dist/bin`, which leaves `:machStagePackage` without
`libxul.so` and `libmozglue.so`; one full local Gecko build (about 60 minutes here) is required before the
debug and unit-test tasks can run again. That build was completed for validation, and `fenix:assembleDebug`
and `fenix:testDebugUnitTest` then ran against it; the release APK does not use it.

## Firefox Android 161.0.1 synchronization

The 161.0.1 update was prepared from the official `FIREFOX-ANDROID_161_0_1_RELEASE` tag (`33d569888c77`)
on the candidate branch `sync/firefox-android-161.0.1`, starting from the 161.0-r2 tree. The upstream
delta spans 556 files (14 added, 542 modified; 21280 insertions, 34304 deletions). Apart from the version
stamps it is localization, translation updates for 14 new locale files, the Merino manifest, the
`initial_experiments.json` dump, CSP and zstd fixes, and CSS print tests.

`git apply --3way` rejected the delta, so the tree came from `git merge-tree --write-tree` with the 161.0
tag as the merge base. 85 paths conflicted and all of them are `values-*/strings.xml` locale files: the
fork's copies are CRLF while upstream's are LF, so every line differs on both sides. Each conflicted file
was merged from line-ending-normalized copies with `git merge-file`; 66 kept hunks, and every hunk is a
re-translation of a string the fork already carries. The delta changes no English string in
`values/strings.xml`, so all 85 resolve to the fork and no locale needs new translations.
`values-zh-rCN` still has no missing name against `values/strings.xml` and no duplicate name.

The Fenix-side code changes apply cleanly on top of the fork's behaviour: `AdjustMetricsService` records
attribution time with `accumulateSingleSample` instead of the Glean timing API, which crashed when the
listener ran before Glean initialization (bug 2090806), and `SummarizationFragment` captures the
`crashReporter` before the lazy view-model factory instead of reading it from inside the error callback.

The delta adds no campaign, tournament, or other fixed-term activity, so the activity-removal policy had
nothing to remove. `CLOBBER` is unchanged at the 2026-11-18 merge day and no file under `docs/` changed, so
the documentation gate keeps the 161.0 result.

The release uses the pinned official 161.0.1 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation remains prohibited because no Fenix-authored
Gecko, C++, Rust, or Gecko locale source changed. The exact official arm64-v8a versionCode is `2016199482`,
and the official APK SHA-256 is
`C4571CBB071D161E493932139821D09348962236023024EB796EA59B4EDC9C72`.

## Firefox Android 162.0 synchronization

The 162.0 update was prepared from the official `FIREFOX-ANDROID_162_0_RELEASE` tag (`28eab01ab96b`) on the
candidate branch `sync/firefox-android-162.0`, starting from the 161.0.1-r1 tree. The upstream delta spans
16248 files (4419 added, 1393 deleted, 10190 modified, 246 renamed; 580279 insertions, 417649 deletions).

`git apply --3way` rejected the delta, so the tree came from `git merge-tree --write-tree` with the 161.0.1
tag as the merge base. 116 paths conflicted: 72 locale `values-*/strings.xml`, the English
`values/strings.xml`, 12 delete/modify pairs for features the fork removes, and 31 files under
`mobile/android` and `python/`.

### Conflicts

Line endings again produced most of the locale conflicts: the fork's copies are CRLF and upstream's are
LF. Each conflicted strings file was merged from line-ending-normalized copies with `git merge-file`, and
the hunks that remained were re-translations of strings the fork carries, so they resolved to the fork.
The English file gained 39 of the 41 strings the delta adds; `contextmenu_open_in_tab_group` was restored
because the new `TabGroupContextMenuCandidate` refers to it. `values-zh-rCN` received 34 translations
upstream does not carry, and two duplicates introduced by the merge were collapsed.

The 12 delete/modify pairs are features the fork removes: the Wrexham widget files, `PasswordsMenuItemProvider`
and its test, `ShowPlayStoreReviewPromptTest`, and the beta and release `AndroidManifest.xml` files. All of
them stay deleted.

### Upstream moves the fork adopts

- The menu was rewritten: `MenuFragment`, `MenuScaffold`, `MenuBuilder`, the per-target menu configurations
  under `components/menu/configuration`, and `CustomizeMenuFragment` replace `MenuDialogFragment`,
  `MainMenu`, `CustomTabMenu`, `MenuBanner`, and `MenuNavigationMiddleware`, which upstream deleted. The
  default-browser banner is now a menu item provided by `DefaultBrowserMenuItemProvider`.
- `TabGroupContextMenuCandidate` extracts the "open in tab group" candidate from `BrowserFragment`, and
  `ContextMenuCandidate.defaultCandidates` takes `additionalTabCandidates`.
- `ExpandedTabGroupActions` moved to `ExpandedTabGroupActionsBuilder.kt`, and `shareTabGroup` became a
  fragment extension that owns the ColorOS thumbnail workaround.
- `InteractableList` was rewritten around a drop animation (`droppedItemOffset`, `dropProgress`,
  `onDraggedItemPositioned`) and keeps the fork's offset-cache behaviour inside `offsetFromLayout`.
- `BaseBrowserFragment` replaces the `onActivityResult` override with an `ActivityResultLauncher` for the
  PIN and WebAuthn prompts, and picture-in-picture moved into `PictureInPictureActivity` with
  `PictureInPictureMiddleware`.
- The build toolchain moved to Gradle 9.9.1 and JDK 25.0.5+8; `tools/fenix/mach-local.ps1` points at the new
  JDK and the repository-local `GRADLE_USER_HOME` lists it as a toolchain.

### Fork behaviour reapplied

- The list keeps `resetImmediately()` and `resetForItemChange()` on `ListInteractionState`, implemented on
  top of the new drop animation.
- The "open in tab group" candidate keeps the fork's dynamic label through `copy(labelProvider = ...)`, so
  it reads "Open in tab group" or "Open in new tab group" depending on the parent tab.
- `onAddNewTabClick` stays non-nullable in the new builder, so upstream's `else null` branch becomes `else {}`.
- The tray's share action uses the shared `shareTabGroup`, which already contains the fork's ColorOS
  thumbnail workaround, and the obsolete controller-based implementation is gone.
- `FenixMenuItem.Passwords` still maps to an `EmptyMenuItemProvider`, the autofill service stays
  unregistered, and the review prompt stays out.

### Limited-time activity policy

The Wrexham A.F.C. homepage widget is now integrated across the app: `SportsWidgetState` and
`SportsWidgetReducer`, `AppAction.SportsWidgetAction`, `AppState.sportsWidgetState`,
`Components.setupSportsWidgetState`, the `Sports` Merino fetcher wired in `FenixApplication`, the
`home/sports` UI, `Homepage` rendering, and two settings. It is a fixed-term sponsorship campaign, so it is
removed at the product level again: state, actions, reducer, fetcher, UI, settings, preference keys,
Nimbus feature, badge artwork, and the 25 `wrex_widget_*` strings. The unrelated awesomebar sports
suggestions are retained.

### Release pins and hazards

The release uses the pinned official 162.0 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView packaging remains prohibited because no Fenix-authored
Gecko, C++, Rust, or Gecko locale source changed. The exact official arm64-v8a versionCode is `2016200154`,
and the official APK SHA-256 is
`975C78FB3D2669750A83751BA5BD23C8D5A57B225E424980C5CEDCC2F1CC818E`.

The delta advances `CLOBBER` to the 2026-12-02 merge day, so one full local Gecko build is required before
`assembleDebug` and `testDebugUnitTest` can run. 83 files under `docs/` changed, so the documentation gate
is rerun into a new output directory.

## Firefox Android 162.0.1 synchronization

The 162.0.1 update was prepared from the official `FIREFOX-ANDROID_162_0_1_RELEASE` tag (`ce6adfe35a90`)
on the candidate branch `sync/firefox-android-162.0.1`, starting from the 162.0-r2 tree. The upstream delta
spans 525 files (17071 insertions, 9762 deletions). Apart from the version stamps, localization, and Remote
Settings/Merino manifest updates, the Android code changes cover the QWAC/Trust Panel certificate details
improvements (`CertificateDetails.kt`, `TrustPanelState.kt`, `Settings.kt`, `nimbus.fml.yaml`,
`preference_keys.xml`, `secret_settings_preferences.xml`), the `ListenMediaSessionService` media-button
guard, and `GeckoInputStream` / `WebExecutorSupport` fixes.

The tree came from `git merge-tree --write-tree` with the 162.0 tag as the merge base. 86 paths conflicted
and all of them are `values-*/strings.xml` locale files (CRLF vs LF line endings and re-translations). The
delta changes no English string in `values/strings.xml`, so all 86 conflicted locales resolve to the fork
and `values-zh-rCN` keeps zero missing and zero duplicate entries. The candidate changes 442 files against
its Fenix parent (the 525 upstream files minus the 86 locale files that stay at fork content, plus
`FENIX_UPSTREAM_RELEASE`, `FENIX_UPSTREAM_VERSION_CODES.json`, and `FENIX_UPSTREAM_GECKOVIEW.json`).

The 5 non-locale files modified by both the fork and upstream (`nimbus.fml.yaml`, `Settings.kt`,
`preference_keys.xml`, `secret_settings_preferences.xml`, `python/sites/mach.txt`) were audited: all fork
modifications remain valid and none duplicate upstream 162.0.1 changes. The delta adds no campaign,
tournament, or other fixed-term activity, so the activity-removal policy had nothing to remove. `CLOBBER`
and `docs/` are unchanged, so the documentation gate keeps the 162.0 result.

The release uses the pinned official 162.0.1 arm64-v8a GeckoView package recorded in
`FENIX_UPSTREAM_GECKOVIEW.json`; local GeckoView compilation remains prohibited because no Fenix-authored
Gecko, C++, Rust, or Gecko locale source changed. The exact official arm64-v8a versionCode is `2016202074`,
and the official APK SHA-256 is
`60E24DEC0E021C3E06CF6D33B3AC82BAD2E8CBF5BAE618EE2CF50B673F5A7600`.

## 162.0.2 synchronization

`FIREFOX-ANDROID_162_0_2_RELEASE` (`240969af5975604545e2a230c17bcb3868808f45`) changed 43 files
(+3621/-1270) from 162.0.1. None overlapped the fork. All 43 merged paths matched the tag. No new
fixed-term activity was introduced. `CLOBBER` and `docs/` were unchanged, so the 162.0 documentation
gate carries forward. The subsequent DwarfRabbit rename did not modify Gecko sources or locales.

The official arm64-v8a APK (`versionCode 2016202818`, SHA-256
`1443ACB8C0FDB4EB47252D44BAF71A9B3FB17506F58BBB731A1D748F60AAD13D`) was verified against the
Mozilla signing certificate and pinned in `FENIX_UPSTREAM_GECKOVIEW.json`. The release uses
`-UseUpstreamGecko`; `assets/omni.ja`, `libmozglue.so`, and `libxul.so` match the official package.

## Source-to-binary traceability

If APKs are distributed, record their SHA-256 hashes and the exact Fenix tag in release notes. The
source URL and tag must remain available to recipients for as long as required by the applicable
licenses. Never attach signing keys or `signing-local.properties` to a release.
