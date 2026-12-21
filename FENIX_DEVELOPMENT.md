# DwarfRabbit development

## Scope

DwarfRabbit is maintained as a focused Android fork. Use `fenix:*` Gradle tasks and do not build Focus.
Mozilla's general Firefox source documentation remains authoritative for the rest of the tree.

## Current fork customization summary

The current upstream baseline is Firefox Android 162.0.2 (`FIREFOX-ANDROID_162_0_2_RELEASE`). The first
upstream synchronization, including manual conflict resolution and the limited-time activity policy,
is recorded in [FENIX_UPSTREAM_SYNC.md](FENIX_UPSTREAM_SYNC.md). Release-by-release user-facing notes
are kept in [FENIX_CHANGELOG.md](FENIX_CHANGELOG.md).

### Upstream merge and activity policy

- Baseline updates are manually initiated and promoted. No scheduled GitHub Actions workflow merges
  new Firefox Android releases into `fenix`. Use `tools/fenix/sync-official-release.ps1` to prepare a
  candidate, then resolve and review it file by file, apply the product policies below, and complete
  the documented validation before promotion.
- The 155.0 update was the first upstream merge after the original 154.0.1 Fenix baseline. Conflicts
  were resolved file by file, preserving fork behavior and local-only files where they remained
  compatible with the new upstream APIs.
- A finished campaign, tournament, experiment, or other fixed-term activity is not retained merely
  because it exists in the previous baseline. Remove its state, actions, reducers, entry points,
  controller/interactor code, tests, strings, artwork, and flags. Keep shared infrastructure and
  unrelated settings whose names only happen to overlap. The retired Sports/World Cup activity was
  removed under this rule.
- Upstream features that duplicate a fork-added control take precedence. The fork-added floating
  new-tab action inside expanded groups was removed after the upstream group-toolbar plus action was
  confirmed; the upstream action is required to remain visible on phones, tablets, and both
  orientations.

### Branding and localization

- Visible Mozilla Firefox fox assets are removed from the fork's user-facing surfaces. DwarfRabbit Labs,
  the About screen, the home-screen search widget, Custom Tab "Powered by DwarfRabbit" menu item, and
  launcher assets use the rabbit icon;
  the default-browser prompt no longer displays Mozilla artwork. The Labs and in-app rabbit mark is
  background-free; the launcher foreground uses a transparent canvas with the rabbit scaled to 80% so
  the app icon is not oversized. The widget and launcher variants must be checked separately because
  they use different Android resource paths.
- Every shield panel banner state is text-only and left-aligned: the "is on guard", not-secure, and
  protections-off banners must not render the upstream Mozilla fox illustrations
  (`kit_head_protection_blocker_banner`, `protection_panel_not_secure`,
  `protection_panel_not_protected`), all three of which are standalone vectors rather than part of a
  plate. The protected banner's purple-to-orange gradient plate is drawn by Compose and is kept.
- The add-widget preview must remain a wide horizontal search field. Its rabbit belongs in a larger,
  contained left icon area, while the runtime layouts reserve separate space for the search text and
  microphone action. The DwarfRabbit Labs welcome banner is text-only; the rabbit is reserved for the Labs
  empty state instead of being used as a small banner decoration.
- The default-browser prompt no longer reserves space for the removed fox artwork; its close button
  is vertically centered at the right edge.
- The About DwarfRabbit screen displays the fork revision after the upstream version line using localized
  Android resources. This revision is display metadata only and never changes `versionName` or
  `versionCode`. The About "What's new" link and text refer to DwarfRabbit rather than Firefox.
- Release notes are always bilingual: a complete `## 中文` section followed by an equivalent
  `## English` section.
- Simplified Chinese is a fork-maintained locale, not an upstream passthrough: `values-zh-rCN`
  carries more strings than upstream's copy. Every user-visible string added by an upstream baseline
  update must be translated, otherwise Android silently falls back to English for that string only,
  which is easy to miss. After each baseline update, diff the resource names in
  `values/strings.xml` and `values/arrays.xml` against `values-zh-rCN/strings.xml` and translate any
  missing entry, reusing the terminology already established in the file. English comments stay above
  each translated string, and the file must keep LF line endings. Other shipped locales are upstream's
  partially translated set; per-string English fallback there is expected and not a defect.
- Because GitHub keeps only one release, the retained release notes must list all effective
  user-facing DwarfRabbit changes relative to the exact official upstream baseline, not only changes since
  the previous `rN`. Exclude intermediate behavior that was later reverted, and keep artifact metadata
  and validation results current for the retained APK.
  Before replacing an `rN`, derive the notes from the final source tree and baseline diff, verify that
  the Chinese and English sections describe the same changes, and only then remove the superseded
  remote release and tag.

### Tabs and tab groups

- URL and search suggestion clicks must use the current `AppStore.searchState.sourceTabId` and
  verify that it still exists in `BrowserStore`, matching direct toolbar submission. Never use the
  suggestion screen's initial `SearchFragmentState.tabId` to decide whether to create a tab: it may
  be null or stale while editing an existing grouped tab. Preserve existing-tab/group membership,
  private mode, and the new-tab fallback when the search source is absent or has been closed.
- Expanded groups reuse the All Tabs selection toolbar styling and content width. Long-pressing a
  group tab dispatches the group-scoped selection action, so the group toolbar appears without
  changing the global tab-tray navigation behavior.
- The expanded-group bottom sheet has exactly two states: fully expanded and dismissed. It must never
  rest at the partially expanded height, so its entry metadata comes from
  `BottomSheetSceneStrategy.tabGroupSheet`, which fixes `skipPartiallyExpanded = true` and
  `shouldDismissOnBackPress = false` for every group destination, including the tab group flow outside
  the tabs tray. Do not inline those arguments at a call site: the 158.0 merge rebuilt
  `TabManagementFragment` from upstream and silently dropped them, which brought the half-height state
  back. `BottomSheetSceneStrategyTest` asserts both flags, and `TabGroupSheetBackTest` builds its sheet
  from the same helper so the fixture cannot drift from production.
- Back while a group-tab long-press selection toolbar is open is consumed by the expanded-group
  screen. It closes the toolbar and clears selection/local drag state once; it must not collapse the
  group or run the root back action a second time.
- The expanded-group content must handle system Back even with no selection. If the browser's
  focused tab belongs to the currently displayed group, show that tab; otherwise collapse the group.
  Root Back first clears non-empty tab/group selection, then shows the focused browser tab.
  Manual sheet dismissal (drag, scrim, or handle) always collapses the group and clears its selection;
  it must never open a browser tab. Keep this callback separate from system Back. Cover the actual
  modal dialog's Back dispatcher in tests, not just the membership predicate.
- Closing the last ungrouped tab while a group remains must remove the item from both the immutable
  browser-tab snapshot and the Lazy list/grid interaction state immediately. Reset missing drag keys
  without starting a stale animation, so the removed tab cannot remain visible, selected, or
  interactable until a later navigation.
- Any change to the displayed tab items must reset the list/grid interaction state, not only a change
  that removes the dragged key. Drag offsets are computed against the previous layout, so a key that
  survives the change still pins its item at the old screen position while the rest of the list
  reflows. `resetForItemChange()` in the list and grid interaction states encodes this. A live reorder
  drag never changes the item set (only the order, which compares equal as a key set), and drag-and-drop
  commits its drop before the store updates the set, so an unconditional reset is safe.
- Keep the item pin for `LocalPinnableContainer` as upstream has it: a tab item pins itself while it is
  dragged and releases the handle in `onDispose`. Two attempts to rework this — delaying the pin until
  the drag moved, and moving ownership of the handle into the interaction state — both targeted a
  "frozen pinned item" mechanism that was not the cause of the leftover-card bug, and the second was
  defective by construction: one state-level slot written by every item, so a non-dragged item released
  the pin a dragged item had just taken. Do not reintroduce either without evidence that the item pin is
  actually involved.
- The tabs tray has no list layout: it always renders the grid (`TabGrid`), and there is no setting to switch
  layouts. Do not reintroduce a list layout: the in-place reorder list could not keep the dragged card under
  the pointer while the list scrolled, and deriving the card from the item's slot drifted by a row. The retired
  `pref_key_tab_view_grid` preference is forced to `true` in `Settings` so a stored "list" value cannot come
  back through a future upstream merge.
- Drag and drop grouping ("drag a tab over another tab or a group to group it") is grid-only, because its overlap
  gesture needs the row to stay in the list. Groups can still be formed from the multi-select toolbar.
- The browser tab strip still uses the in-place reorder list (`ReorderableDragItemContainer`), so its drag rules
  still apply there: the translation must subtract the dragged item's live slot (`visibleItemsInfo` while it is
  laid out, its `LayoutCoordinates` at draw time once it has left the viewport) and must be read inside the
  `graphicsLayer` block, never during composition. `ReorderableListDragTest` covers it.
- Every grid interaction state must set its `moved` flag once the drag passes touch slop and keep it until the
  drag ends; without it `onExitLongPress` fires on every drag event and re-dispatches `TabDragStart` for the
  whole gesture.
- Neither tab item animation may use a fade-out spec. A removed item that fades is drawn at its old
  position, detached from the layout: it does not follow the scroll and has no touch target, so it
  remains visible as non-interactive content until some later update removes it. The grid item animation
  has always disabled fade-out for exactly this reason; the list item animation did too only while a
  group was entering, so a tab grouped into an existing group could be left behind as a leftover card.
  Both now pass `fadeOutSpec = null` unconditionally.
- Only creating a new group marks it as entering. The selected-tabs path into an existing group must not
  set `enteringGroupId`: the group is already on screen, so it would replay its entrance animation on
  every add. Suppressing the exiting tabs' fade-out does not depend on that flag anyway, because neither
  item animation uses a fade-out spec.
- The upstream long-press gesture sequence is intentionally preserved. Do not synchronously change
  the `pointerInput` mode from the long-press callback: doing so cancels the active gesture. Normal
  long-press drag paths use `preserveSelectMode = false`; selection-mode synchronization waits until
  the active drag key is cleared. This lets a held long press select a tab and still lets a continued
  drag move it. This guard is part of the retained Fenix behavior and must remain covered by
  regression tests when tab interaction changes.

### Release and GeckoView decisions

- Keep the exact upstream ABI-specific `versionCode`; the fork `rN` suffix is only release metadata
  shown in About DwarfRabbit. Changing `versionCode` would break normal overwrite and downgrade paths.
- Any Fenix source change after a revision was published is a new `rN`: bump the revision and publish
  its own release instead of re-uploading over the existing asset. The suffix reaches the APK through
  `BuildConfig.FENIX_RELEASE_REVISION`, so the published binary and the revision it reports must match;
  the release script derives the next `rN` from the local and remote tags and prints it as
  `Release version:`. Downloading or re-signing an older asset is never a substitute for the rebuild.
- Publish only the selected `arm64-v8a` APK for the current release workflow. `.idsig` files remain
  local verification/re-signing inputs and are not GitHub Release assets.
- For Fenix-only changes, always import the pinned official multi-locale Fenix APK with
  `-UseUpstreamGecko`; never build or package GeckoView locally. Validate baseline, Gecko revision,
  ABI, all locales, `omni.ja`, native libraries, versionCode, signature, and checksums before
  assembly. Never accept an API-only or single-locale package as a release GeckoView.
- Local GeckoView packaging is an explicit exception only when Fenix itself changes GeckoView,
  Gecko, C++, Rust, or Gecko locale sources. An upstream baseline update must use that baseline's
  pinned official package. Use `-BuildLocalGecko` only for Fenix-authored native or Gecko locale
  changes and record those changes in the release notes.
- GitHub Release retention keeps a single release: after the new release is verified, remove every
  older release and its remote tag, whichever upstream baseline it belongs to. Fenix changes accumulate
  as a rolling set, so attributing a change to a particular `rN` is not meaningful and only the newest
  release is retained. This does not require deleting local APKs, `.idsig` files, notes, logs, or
  reusable build caches.

### Current validation state

DwarfRabbit 162.0.2-r1 uses the official 162.0.2 baseline. Spotless, debug compilation (app, JVM
and instrumentation tests), `lintVitalRelease`, and the signed arm64-v8a build passed. Of 277 targeted
JVM tests, 108 passed and 169 Glean-dependent tests were skipped on Windows. The release APK has
156 application labels, all DwarfRabbit. Its package and signing certificate match 162.0.1-r1.
All three pinned Gecko entries match the official APK; 99 Gecko locales were verified. See
[FENIX_CHANGELOG.md](FENIX_CHANGELOG.md) for the artifact digest.

### Previous validation results

The 162.0.1-r1 release synchronizes the official 162.0.1 baseline (`FIREFOX-ANDROID_162_0_1_RELEASE`, `ce6adfe35a90`). The upstream delta spans 525 files; `git merge-tree` with `FIREFOX-ANDROID_162_0_RELEASE` as the base merged all non-locale files cleanly, and all 86 conflicted `values-*/strings.xml` locale files resolved to the fork because upstream changed no English string in `values/strings.xml`. The 5 non-locale files touched by both the fork and upstream (`nimbus.fml.yaml`, `Settings.kt`, `preference_keys.xml`, `secret_settings_preferences.xml`, `python/sites/mach.txt`) were audited and retain all fork changes with no duplication.

Validation: `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`, targeted unit tests (`CertificateDetailsTest`, `CertificateIssuedToTest`, `ExpandedTabGroupTest`, `BottomSheetSceneStrategyTest`, `TabGroupSheetBackTest`, `TabStorageMiddlewareTest`), and the arm64-v8a release build (`-UseUpstreamGecko`, 99 Gecko locales verified, `lintVitalRelease`, v2/v3 signing) all pass. `CLOBBER` and `docs/` did not change, so the 162.0-r1 documentation gate result (`Failures: 0`, `Known Failures: 8`) carries forward. The signed APK `Fenix-162.0.1-r1-arm64-v8a-release.apk` (135543447 bytes, SHA-256 `20D4E555900955561BF3A93B79C6FCF4742B313C25035806C44BADE6815EA417`) supersedes `Fenix-162.0-r2-arm64-v8a-release.apk`.

The 162.0-r2 release fixes the four 162.0 regressions (expanded tab group `+` no-op when HNT is disabled, `TabGroupFlowFragment` Back key swallowed, default-browser menu banner fox illustration, and Custom Tab `ic_firefox` attribution), replaces or hides all remaining user-facing Mozilla/Firefox artwork across Fenix, and cleans up upstream-superseded code, 8 orphan source/resource files, 3 orphan unit tests, and file-mode/formatting drift.

Validation: `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`, `fenix:compileDebugAndroidTestKotlin`, targeted unit tests (`ExpandedTabGroupActionsBuilderTest`, `ExpandedTabGroupTest`, `TabGroupFlowFragmentTest`, `TabGroupLinkUseCasesTest`, `TabManagementFragmentTest`, `TabManagementBackTest`, `DefaultBrowserMenuItemProviderTest`, `ProtectionPanelTest`), and the arm64-v8a release build (`-UseUpstreamGecko`, 99 Gecko locales verified) all pass. `docs/` did not change, so the 162.0-r1 documentation gate result (`Failures: 0`, `Known Failures: 8`) carries forward. The signed APK `Fenix-162.0-r2-arm64-v8a-release.apk` (135482007 bytes, SHA-256 `AFF17617E1F3CBDDD2C7EC1F8B3F9006ECDE04468514D88C12ADCE1E26FF8855`) supersedes `Fenix-162.0-r1-arm64-v8a-release.apk`.

The 162.0-r1 release synchronizes the official 162.0 baseline. The upstream delta spans 16248 files and
`git apply --3way` rejected it, so the merge tree came from `git merge-tree`; 116 paths conflicted (72
locale files, the English `values/strings.xml`, 12 delete/modify pairs for features the fork removes, and
31 files under `mobile/android` and `python/`). The candidate changes 16225 files against its Fenix parent.
The Wrexham A.F.C. homepage widget is now integrated across the app upstream and is removed at the product
level again. [FENIX_UPSTREAM_SYNC.md](FENIX_UPSTREAM_SYNC.md) records the merge and the release pins.

Validation: `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`,
`fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release build pass. 83 files under `docs/`
changed, so the documentation gate was rerun into `artifacts/docs-full-20261209-2140` and reports
`Failures: 0` with `Known Failures: 8`. `fenix:testDebugUnitTest` reports 7591 tests, 271 failures, and 1878 skips, matching the 161.0.1-r1 failure categories. The 162.0 baseline carries the
2026-12-02 merge-day `CLOBBER`, so one full local Gecko build is required before `assembleDebug` and
`testDebugUnitTest`; that build was completed and both tasks then pass. The release build still uses the
pinned official GeckoView package. The build toolchain moved to Gradle 9.9.1 and JDK 25.0.5+8, so the
repository-local `GRADLE_USER_HOME` gradle.properties must list the new JDK and `tools/fenix/mach-local.ps1`
points at it.

The arm64-v8a release uses the pinned official 162.0 GeckoView package through `-UseUpstreamGecko` and the
exact official versionCode `2016200154`; no local GeckoView build is permitted because no Fenix-authored
Gecko, C++, Rust, or Gecko locale source changed. The signed APK
`Fenix-162.0-r1-arm64-v8a-release.apk` (135763707 bytes, SHA-256 `E5014AB1BB061B56B588E39C5DED8B1191E58BE1030ACA3FC34E444E8DC923C3`) supersedes
`Fenix-161.0.1-r1-arm64-v8a-release.apk`.
The 161.0.1-r1 release synchronizes the official 161.0.1 baseline on top of `161.0-r2`. The upstream
delta spans 556 files and is almost entirely localization; 85 locale `values-*/strings.xml` files
conflicted on line endings only, and the delta adds no English string, so each resolves to the fork. The
candidate changes 559 files against its Fenix parent. No fixed-term activity is added, and no file under
`docs/` changed, so the documentation gate keeps the 161.0 result (`Failures: 0` with `Known Failures: 30`).
[FENIX_UPSTREAM_SYNC.md](FENIX_UPSTREAM_SYNC.md) records the merge and the release pins.

Validation: `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, and the arm64-v8a release build pass.
`fenix:testDebugUnitTest` reports 7288 tests with 271 failures and 1806 skips, all in the Windows limitation
categories below: 249 megazord/JNA, 11 download path separators, 5 directory rename, 4 Robolectric SQLite,
and the known `markAsTriggered` and `PackageManager` cases. `CLOBBER` is unchanged at the 2026-11-18 merge
day, so the existing full local Gecko build is reused.

The arm64-v8a release uses the pinned official 161.0.1 GeckoView package through `-UseUpstreamGecko` and the
exact official versionCode `2016199482`; no local GeckoView build is permitted because no Fenix-authored
Gecko, C++, Rust, or Gecko locale source changed. The signed APK
`Fenix-161.0.1-r1-arm64-v8a-release.apk` (133113639 bytes, SHA-256
`AFF6997A4D35F6CEC46DC005FB8096477E35E5EC9DAA26272C2F55139A09D465`) supersedes
`Fenix-161.0-r2-arm64-v8a-release.apk`.
The 161.0-r2 release fixes drops immediately after a group in All Tabs. The tray places the group at
its first member, so a drop must follow its first contiguous run, not a later separated member.
All 60 `feature-tabdata-coordinator` unit tests passed, including moving a tab and a whole group to
this boundary. The gesture was not tested on a physical device.

The 161.0-r1 release synchronizes the official 161.0 baseline. The upstream delta spans 10813 files, and
`git apply --3way` rejected it, so the merge tree came from `git merge-tree`; 45 paths conflicted (23
locale files, the English `values/strings.xml`, and 21 `mobile/android/fenix` files, three of them
delete/modify pairs for features the fork removes). The candidate changes 10814 files against its Fenix
parent. The Wrexham A.F.C. homepage widget is the only fixed-term activity in the delta and is removed at
the product level. [FENIX_UPSTREAM_SYNC.md](FENIX_UPSTREAM_SYNC.md) records the merge and the release pins.

Validation: `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`,
`fenix:compileDebugUnitTestKotlin`, `fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release build
pass. 17 files under `docs/` changed, so the documentation gate was rerun into
`artifacts/docs-full-20261127-0100` and reports `Failures: 0` with `Known Failures: 30`.
`fenix:testDebugUnitTest` reports 7288 tests with 271 failures and 1806 skips, all in the Windows limitation categories below: 249 megazord/JNA, 11 download path separators, 5 directory rename, 4 Robolectric SQLite, and the known `markAsTriggered` and `PackageManager` cases. The 161.0 baseline carries the 2026-11-18 merge-day
`CLOBBER`, so one full local Gecko build is required before `assembleDebug` and `testDebugUnitTest`; that
build was completed, and both tasks then pass. The release build still uses the pinned official GeckoView
package and no GeckoView was compiled or packaged locally.

The arm64-v8a release uses the pinned official 161.0 GeckoView package through `-UseUpstreamGecko` and the
exact official versionCode `2016197106`; no local GeckoView build is permitted because no Fenix-authored
Gecko, C++, Rust, or Gecko locale source changed. The signed APK
`Fenix-161.0-r1-arm64-v8a-release.apk` (133109425 bytes, SHA-256
`8A2D3E434D1E8DBE4C34AFAD6152B0F25A6B408BB364E557C07CE987366B5925`) supersedes
`Fenix-160.0.1-r1-arm64-v8a-release.apk`.

The 160.0.1-r1 release synchronizes the official 160.0.1 baseline and carries the whole `160.0-r6`
content. The upstream delta spans 560 files, and `git apply --3way` rejected it, so all 114 conflicted
paths are `values-*/strings.xml` locale files that resolve to the fork because the delta adds no English
string; the candidate changes 449 files against its Fenix parent.
[FENIX_UPSTREAM_SYNC.md](FENIX_UPSTREAM_SYNC.md) records the merge and the release pins.

Validation: `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, and the arm64-v8a release build
pass. No file under `docs/` changed, so the documentation gate keeps the baseline merge result
(`Failures: 0` with `Known Failures: 32`). `fenix:testDebugUnitTest` reports 7043 tests with 270
failures and 1739 skips, all in the Windows limitation categories below: 248 megazord/JNA, 11 download
path separators, 5 directory rename, 4 Robolectric SQLite, and the known `markAsTriggered` and
`PackageManager` cases. The 160.0 baseline carries the 2026-11-04 merge-day `CLOBBER`, so
`assembleDebug` would need a full local Gecko rebuild and was skipped; the release build uses the
pinned official GeckoView package instead. The 160.0.1 baseline has the same build virtualenv
requirement: run `tools/fenix/mach-local.ps1 configure` before the first release build, otherwise
`:machConfigure` fails with `PermissionError: [WinError 5]`.

The arm64-v8a release uses the pinned official 160.0.1 GeckoView package through `-UseUpstreamGecko`
and the exact official versionCode `2016196674`; no local GeckoView build is permitted because no
Fenix-authored Gecko, C++, Rust, or Gecko locale source changed. The signed APK
`Fenix-160.0.1-r1-arm64-v8a-release.apk` (132539952 bytes, SHA-256
`FC4D60444DA496F0170A8D29784938EB9114AC67CAF092C97FDC7E2EBA1C7A44`) supersedes
`Fenix-160.0-r6-arm64-v8a-release.apk`.

The 160.0-r6 release removes the tabs tray list layout and its setting; the tray always renders the grid. The
list could not keep the dragged card under the pointer while the list scrolled, and four revisions of slot
tracking did not fix it, so the layout and its drag path are gone. `Settings` forces the retired
`pref_key_tab_view_grid` to `true`, and the browser tab strip keeps the in-place reorder list.

Validation: `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`,
`fenix:compileDebugUnitTestKotlin`, `fenix:compileDebugAndroidTestKotlin`, the
`components:compose-draggable` module tests, and the arm64-v8a release build pass, and
`org.mozilla.fenix.tabstray.*`, `org.mozilla.fenix.tabgroups.*`, and
`org.mozilla.fenix.browser.tabstrip.*` pass. No file under `docs/` changed, so the documentation gate keeps the
baseline merge result (`Failures: 0` with `Known Failures: 32`). `fenix:testDebugUnitTest` reports 7041 tests
with 271 failures and 1737 skips, all in the Windows limitation categories below: 248 megazord/JNA, 11 download
path ordering, 5 directory rename, 4 Robolectric SQLite, and the 3 known `markAsTriggered`,
`getHashedIdentifier`, and `PackageManager` cases. The 160.0 baseline carries the 2026-11-04 merge-day
`CLOBBER`, so `assembleDebug` would need a full local Gecko rebuild and was skipped; the release build uses the
pinned official GeckoView package instead.

The arm64-v8a release uses the pinned official 160.0 GeckoView package through `-UseUpstreamGecko` and the
exact official versionCode `2016194410`; no local GeckoView build is permitted because no Fenix-authored
Gecko, C++, Rust, or Gecko locale source changed. The signed APK
`Fenix-160.0-r6-arm64-v8a-release.apk` (132531760 bytes, SHA-256
`37A791E8A8D65BD91C53F2F8463E772DE135F3BFBB9ED863DB010C202518A1FB`) supersedes
`Fenix-160.0-r5-arm64-v8a-release.apk`.

The 160.0-r1 release synchronizes the official 160.0 baseline. The upstream delta spans 13018 files and
the candidate changes 13013 files against its Fenix parent. `git apply --3way` rejected it atomically, so
the tree came from `git merge-tree --write-tree`. The 60 conflicted paths are mostly line-ending noise:
the fork's English and 42 locale files are CRLF while upstream's are LF, which makes git treat every line
as changed on both sides. Merging line-ending-normalized copies leaves 30 real conflicts.
[FENIX_UPSTREAM_SYNC.md](FENIX_UPSTREAM_SYNC.md) records the merge, the move of the draggable tab UI into
android-components, and the release pins.

The 160.0 baseline changes Gradle and AGP, so the build virtualenv must be recreated through
`tools/fenix/mach-local.ps1 configure` before the first release build; otherwise `:machConfigure` fails
with `PermissionError: [WinError 5]` on the virtualenv's `python.exe`.

The 159.0.1-r2 release fixes the list-layout tab drag translation and carries the whole `159.0.1-r1`
content. `ReorderableDragItemContainer` measured `computeItemOffset()` while composing, so a frame that
reorders the tab drew the card one slot away from the pointer. The read now happens inside the item's
`graphicsLayer` block. `ReorderableListDragTest` asserts it on a single frame, which a `waitForIdle`
assertion cannot: the next composition corrects the value.

The 159.0.1-r1 release synchronizes the official 159.0.1 baseline; it carries the whole `159.0-r4`
content. The upstream delta spans 407 files, and `git apply --3way` rejected it, so the
merge tree came from `git merge-tree --write-tree`. The candidate changes 325 files against its
Fenix parent after 85 locale files resolved to fork content, which is how the update is verified rather than by
the merge commit merely existing. 87 files conflicted and were resolved by keeping the fork's product
policy while adopting upstream's detached-fragment guard.
[FENIX_UPSTREAM_SYNC.md](FENIX_UPSTREAM_SYNC.md) records the merge and the release pins.

Validation: `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`,
`fenix:compileDebugUnitTestKotlin`, `fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release
build pass, and `org.mozilla.fenix.tabstray.*` plus `org.mozilla.fenix.browser.tabstrip.*` pass. No file
under `docs/` changed, so the documentation gate was not rerun (last result `Failures: 0` with
`Known Failures: 37`).
The 159.0 baseline carries the 2026-10-21 merge-day `CLOBBER`, so `assembleDebug` would need a full local
Gecko rebuild and was skipped; the release build uses the pinned official GeckoView package instead.
`fenix:testDebugUnitTest` ran with `-x machBuildFaster -x machStagePackage -x machConfigure` for the same
reason and reports 6880 tests with 265 failures and 1603 skips: 262 are the Windows environment
limitations described below (242 megazord/JNA, 11 download path ordering, 5 directory rename, 4
Robolectric SQLite), and 3 are the known `markAsTriggered`, uncaught-exception, and `PackageManager`
limitations.

The arm64-v8a release uses the pinned official 159.0.1 GeckoView package through `-UseUpstreamGecko` and
the exact official versionCode `2016193994`; no local GeckoView build is permitted because no
Fenix-authored Gecko, C++, Rust, or Gecko locale source changed. The signed APK
`Fenix-159.0.1-r2-arm64-v8a-release.apk` (131130254 bytes, SHA-256
`130161A75FF195A13DB8472F1B61DA3A6FE12D2D0AE19C1824062D73F8D0AE9A`) supersedes
`Fenix-159.0.1-r1-arm64-v8a-release.apk`. The 159.0 revisions narrowed the app icon picker to the rabbit
variants, deleted the unused Firefox icon artwork, and restored androidTest compilation.
The Windows `FenixGleanTestRule`
native-library limitation remains documented below; affected tests need Linux or CI coverage even
when the Windows task completes by skipping them.

A debug or test Gradle run replaces the object directory's staged GeckoView `omni.ja` with an
`en-US`-only copy. A later `-UseUpstreamGecko` release build can then reuse that stale asset, because
Gradle's asset merge tasks report `UP-TO-DATE` and the import step only rewrites the native
libraries. The release script catches this: the assembled APK fails with
`has an invalid Gecko locale set`. Delete the staged `omni.ja` copies under
`<objdir>\dist\geckoview\assets\` and `gradle\build\mobile\android\**\merge*Assets\` and rebuild; never
repair it by compiling Gecko locally.

## Repository-local state

The wrapper at `tools/fenix/mach-local.ps1` redirects developer state into the checkout:

| State | Repository path |
| --- | --- |
| Mozilla toolchains and Android SDK/NDK | `.mozbuild/` |
| Gradle cache | `.gradle/` |
| Cargo and Rustup | `.cargo/`, `.rustup/` |
| Android user data and AVDs | `.android/`, `.mozbuild/android-device/` |
| Temporary files | `.tmp/` |
| Build output | `obj-firefox-android-aarch64/`, `obj-firefox-android-arm/`, `obj-firefox-android-x86_64/` |
| Logs, screenshots, and recordings | `artifacts/` |

These paths are ignored by Git.

### Host isolation

Every supported entry point keeps build state in those paths, so a build leaves nothing in the user
profile:

- `tools/fenix/mach-local.ps1` exports `GRADLE_USER_HOME`, `CARGO_HOME`, `RUSTUP_HOME`,
  `ANDROID_HOME`, `ANDROID_USER_HOME`, `MOZBUILD_STATE_PATH`, `SCCACHE_DIR`, `TEMP`, and `TMP` for the
  repository.
- `gradlew` and `gradlew.bat` default `GRADLE_USER_HOME` to `.gradle/` when the caller has not set it,
  so a direct wrapper invocation cannot populate `~/.gradle`.
- `ensure_gradle_jdk_installations` in `python/mozboot` writes the `org.gradle.java.installations.paths`
  property into the Gradle user home Gradle actually uses (`GRADLE_USER_HOME`, else `~/.gradle`), so
  `mach bootstrap` keeps that property in `.gradle/gradle.properties`.
- Fenix unit-test tasks set `java.io.tmpdir` to
  `<objdir>/gradle/build/mobile/android/fenix/app/tmp/unit-tests` and point Robolectric at
  `.gradle/robolectric` with `robolectric.offline` enabled, so tests do not write to `%TEMP%` or
  populate `~/.m2`. Copy any newly required `android-all-instrumented-*.jar` into `.gradle/robolectric`
  when a Robolectric SDK level changes.

Android Studio does not read these variables. Set its Gradle user home to `.gradle/` and its Android
SDK to `.mozbuild/android-sdk-windows` for this project, otherwise the IDE populates `~/.gradle` and
`~/.android` on its own.

### Reclaiming space

The upstream GeckoView flow reads only `dist/geckoview`, the generated GeckoView sources under
`mobile/`, and the configure state of each object directory. The Gecko compile trees and the object
directory's Gradle outputs are local-build state that a Fenix-only release never consumes.
[tools/fenix/clean-repo.ps1](tools/fenix/clean-repo.ps1) drops that state, together with toolchains,
caches, and logs used only by local Gecko builds or old releases:

```powershell
.\tools\fenix\clean-repo.ps1 -DryRun
.\tools\fenix\clean-repo.ps1 -IncludeAvds
```

The next `-UseUpstreamGecko` release rebuilds the Gradle outputs. A debug build that stages Gecko
binaries needs `./mach build` again, as described above. `-IncludeAvds` also drops
`.mozbuild/android-device`, which `./mach bootstrap` recreates; `-GitGc` repacks the Git object
store, which takes a long time and reclaims little on a shallow clone.

## Bootstrap

On Windows, download MozillaBuild from Mozilla's official distribution and extract it to
`.toolchain/mozilla-build/`. This location is ignored by Git and is the only host-level prerequisite
used by the wrapper.

From PowerShell at the repository root:

```powershell
.\tools\fenix\mach-local.ps1 bootstrap
```

The wrapper then directs bootstrap downloads into `.mozbuild/`. The checked-in mozconfig selects
`mobile/android`, targets `aarch64`, and writes the object directory inside the checkout.

## Searchfox CLI

Searchfox CLI is repository-local and must be invoked through
`tools/fenix/searchfox-local.ps1`. Do not rely on a global executable or add it to `PATH`.

Install it once from the repository root:

```powershell
cargo install --root .\searchfox-cli searchfox-cli
.\tools\fenix\searchfox-local.ps1 --help
```

The ignored installation lives under `searchfox-cli/`, and the wrapper stores cache data under
`.mozbuild/searchfox-cache`. See [tools/fenix/README.md](tools/fenix/README.md) for the canonical
command reference and examples. Root-level `AGENTS.md` directs future development sessions to the
same wrapper.

## Build and test

```powershell
# Debug APKs
.\tools\fenix\mach-local.ps1 gradle fenix:assembleDebug

# Fenix unit tests
.\tools\fenix\mach-local.ps1 gradle fenix:testDebugUnitTest

# Kotlin formatting and lint
.\tools\fenix\mach-local.ps1 gradle fenix:spotlessApply fenix:spotlessKotlinCheck

# Arm64 multi-locale release APK using the official upstream GeckoView package
.\tools\fenix\build-release-local.ps1 -UseUpstreamGecko -Abi arm64-v8a
```

Release builds must use `build-release-local.ps1`. By default, and for every Fenix-only change, it
downloads the pinned official multi-locale GeckoView package for each selected ABI, verifies the
baseline, locale set, native libraries, versionCode, signature, and checksum, then assembles and
signs Fenix. Running `fenix:assembleRelease` directly is not a release workflow because it can stage
an incomplete single-locale GeckoView package.

### GeckoView source policy

The release workflow must never compile or package GeckoView locally for Fenix-only changes. Apply
this order:

1. Reuse existing signed APKs when they were built from the intended source changes and already pass
   version, application ID, ABI, locale, signature, and checksum validation.
2. Re-sign an existing validated unsigned APK when only the signing output needs to change.
3. For Fenix-only Kotlin, resource, or manifest changes, assemble with `-UseUpstreamGecko` and keep
   the verified upstream GeckoView package.
4. Retry only the failed or invalid ABI with `-UseUpstreamGecko -Abi`; preserve completed artifacts.
5. Use `-BuildLocalGecko` only after a GeckoView, Gecko, C++, Rust, or Gecko locale source change.

Creating a commit or annotated release tag after a successful build does not by itself invalidate
the APKs, provided the exact intended source changes were present during the build. Do not rebuild
solely to align commit or tag metadata unless a release contract explicitly requires that metadata
inside the binaries. For Fenix-only changes, a local GeckoView package is never a valid fallback.

Local GeckoView packaging is required only after Fenix-authored changes to GeckoView, Gecko, C++,
Rust, or Gecko locale sources. Updating to an official upstream baseline uses that baseline's pinned
official package. Use `-BuildLocalGecko` explicitly only for the source-change exception. For all
other changes, use the pinned upstream package and treat any local GeckoView package as invalid
release input.

Debug and test Gradle tasks can replace an object directory's staged GeckoView package with an
`en-US`-only package. This does not invalidate previously verified signed APKs. Always restore the
official package with `-UseUpstreamGecko` before assembling a Fenix-only release; never repair it by
silently compiling Gecko locally.

To retry one architecture while preserving completed APKs, pass its ABI to the release script:

```powershell
.\tools\fenix\build-release-local.ps1 -UseUpstreamGecko -Abi x86_64
```

For Fenix-only Kotlin, resource, or manifest changes, use the pinned upstream package:

```powershell
.\tools\fenix\build-release-local.ps1 -UseUpstreamGecko -Abi arm64-v8a
```

Omit `-Abi` to produce all supported APKs. The script downloads the official multi-locale package,
verifies its provenance and contents, and assembles the Android application. A custom source may be
passed with `-UpstreamGeckoApk`, but it must pass the same checks; missing or ambiguous provenance is
a hard failure. To package a changed GeckoView locally, use `-BuildLocalGecko` and document the
native source change; do not use that switch for Fenix-only changes.

Signed filenames use the baseline from `FENIX_UPSTREAM_RELEASE`. When the current commit already has
a matching `fenix-<version>-rN` tag, that revision is reused. Otherwise the script selects the next
revision after the highest matching local or `origin` tag. For example, a new untagged commit after
`fenix-154.0.1-r4` produces `Fenix-154.0.1-r5-arm64-v8a-release.apk`. Use `-VersionName` to rebuild a
specific release revision.

Release APKs must use the exact versionCode from the corresponding official upstream APK for the
same baseline and ABI. The checked-in `FENIX_UPSTREAM_VERSION_CODES.json` records those values;
update it from the official Mozilla archive when changing `FENIX_UPSTREAM_RELEASE`. The release
script passes the recorded value to Gradle and verifies the resulting APK manifest, so a build-time
clock value cannot silently become the release versionCode. For the 158.0.1 baseline, the official
arm64-v8a value is `2016191346`; the 158.0 baseline used `2016189050` and the 157.0.1 baseline used
`2016188626`.

Do not add a fork revision offset: a fork build is a modified build of that upstream versionCode,
and changing it would prevent normal downgrade or replacement workflows.

The `rN` suffix is fork release metadata, not an Android package version. The release script passes
it to `BuildConfig.FENIX_RELEASE_REVISION` only so the About Fenix screen can show the revision. It
must not affect `versionCode` or the upstream `versionName`.

### Release completion and cache retention

Publish a release only after the source commit and annotated tag are ready and every selected ABI
has passed application ID, version, ABI, locale, native-library, signature, and checksum validation.
After upload, read the GitHub Release back and confirm that it is not a draft, is marked as the latest
release, and that every remote asset name, size, and SHA-256 digest matches the local file. Only then
may superseded GitHub Releases and tags for the same baseline be removed.

Every GitHub Release body must be bilingual, with a complete Chinese section first and a complete
English section second. Use the headings `## 中文` and `## English`, and keep the version metadata,
change summary, validation results, supported ABI, and `.idsig` publication policy equivalent in
both sections. Do not publish release notes that contain only one language.

Collapse each language body into a `<details>` block so the release page stays short. Keep the two
headings visible outside the fold, use `<summary>展开完整说明</summary>` for Chinese and
`<summary>Expand full notes</summary>` for English, and leave a blank line after each `<summary>` so
GitHub renders the Markdown inside the fold:

```text
## 中文

<details>
<summary>展开完整说明</summary>

...complete Chinese section...

</details>

## English

<details>
<summary>Expand full notes</summary>

...complete English section...

</details>
```

GitHub Release history retains a single release: only the newest `fenix-<baseline>-rN` release and its
matching tag survive. When publishing a new revision, verify the new release first, then remove every
older release and tag, including those of other upstream baselines. Fenix changes accumulate as a
rolling set, so attributing a change to a particular `rN` is not meaningful. This remote-release policy
does not require deleting local APKs, `.idsig` files, release notes, logs, or cross-release build
caches; retain those locally according to reuse and verification needs.

If an ABI fails, retry only that ABI and retain already completed current-revision APKs. A transient
Android Lint internal failure is not a reason to rebuild Gecko or other ABIs; rerun the affected ABI
first and require the normal lint, packaging, and signature checks to pass on the successful attempt.

For a narrow test class, append Gradle's test selector:

```powershell
.\tools\fenix\mach-local.ps1 gradle fenix:testDebugUnitTest `
    --tests org.mozilla.fenix.tabgroups.ExpandedTabGroupTest
```

Slow command output should be redirected to `artifacts/` and inspected there instead of piping the
live process through output filters.

### Windows native-test limitation in the 154.0.1, 155.0, 155.0.1, 156.0, 156.0.1, 157.0, 157.0.1, 158.0, and 158.0.1 baselines

Some Fenix JVM test classes use `FenixGleanTestRule`, which loads Application Services through JNA.
The upstream `full-megazord-libsForTests-154.0.1.jar` contains Linux and macOS megazord libraries but
does not contain the required Windows native libraries. On native Windows, these classes fail during
test-rule initialization with `UnsatisfiedLinkError` for `jnidispatch.dll`; their test bodies have not
started at that point. The same limitation was observed when validating the 155.0, 155.0.1, 156.0,
156.0.1, 157.0, 157.0.1, 158.0, and 158.0.1 baselines.

Do not repeatedly clear Gradle caches or download only `jnidispatch.dll`: JNA is merely the first
missing layer, and the Windows megazord is absent as well. Run affected Glean-backed unit tests in a
Linux environment or CI. On native Windows, `FenixGleanTestRule` marks these tests skipped before
their test bodies run, so the full Gradle task can complete without turning the missing native
artifact into a product failure; skipped tests still need Linux/CI coverage. Unaffected unit tests,
lint, APK builds, emulator tests, and visual checks continue to run on Windows. Recheck this
limitation after changing `FENIX_UPSTREAM_RELEASE`, because a newer official baseline may provide
complete host-native test artifacts.

Do not simulate an unwritable directory with a POSIX absolute path. `File("/non_existent_read_only_path")`
resolves to `C:\non_existent_read_only_path` on Windows, where the directory is writable: the write
succeeds, the assertion fails, and the capture JPEGs are left on the system drive.
`LensCameraFragmentTest` uses a regular file as the cache directory instead, because no platform can
create the image directory under a file, so the write-failure path holds everywhere and leaves nothing
outside the object directory.

## Local signing

Signing files are local-only and must never be committed:

- `MAGI-OpenSource.jks`
- `signing-local.properties`

The properties file has this shape:

```properties
storePassword=replace-with-local-value
keyPassword=replace-with-local-value
```

`build-release-local.ps1` signs selected APKs automatically. To re-sign an existing unsigned APK
without rebuilding it, run:

```powershell
.\tools\fenix\sign-release-local.ps1 -Abi arm64-v8a `
    -VersionName 154.0.1-r5 `
    -KeyStorePath .\MAGI-OpenSource.jks `
    -KeyAlias magi-opensource
```

The script reads passwords from the ignored properties file and passes them to `apksigner` through
process environment variables. It does not print passwords. Unsigned APKs are written under
`artifacts/fenix-release/unsigned/`; verified signed APKs are written under
`artifacts/fenix-release/signed/`.

## Before committing

```powershell
git diff --check
git status --short --untracked-files=all
```

Confirm that no key stores, password files, APKs, SDKs, AVDs, logs, or generated object directories
appear in the staged changes.



