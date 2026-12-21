# DwarfRabbit changes

## 162.0.2-r1

### 中文

- 合并 Firefox Android `FIREFOX-ANDROID_162_0_2_RELEASE`（`240969af5975`）的 43 个文件，包含 Android 在 Glean 初始化前读取时间的修复和 Gecko 更新。
- Fenix 更名为 DwarfRabbit，沿用原来的侏儒兔图标。统一各语言的应用名称以及首页、关于页和解锁页字标。包名和签名不变，可覆盖安装。保留 Firefox 来源说明及其他设备配对指引。
- 仅发布 `arm64-v8a`，沿用官方 `versionName 162.0.2`、`versionCode 2016202818` 和 99 种语言的官方 GeckoView。简体中文无缺失、无重复。
- Spotless、Debug 编译、`lintVitalRelease` 与 v2/v3 签名验证通过。定向测试 108 项通过、0 项失败；Windows 跳过 169 项依赖 Glean 的测试。

### English

- Merged all 43 files from Firefox Android `FIREFOX-ANDROID_162_0_2_RELEASE` (`240969af5975`), including Android fixes for timing before Glean initialization and Gecko updates.
- Renamed Fenix to DwarfRabbit across locales and updated the home, About and unlock wordmarks. Kept the rabbit icon, package and signing identity for in-place upgrades. Preserved Firefox attribution and pairing instructions for other devices.
- The `arm64-v8a` APK uses the official `versionName 162.0.2`, `versionCode 2016202818` and pinned GeckoView with 99 locales. No missing or duplicate Simplified Chinese strings.
- Spotless, debug compilation, `lintVitalRelease` and v2/v3 verification passed. Targeted tests: 108 passed, 0 failed, 169 Glean-dependent tests skipped on Windows.

`DwarfRabbit-162.0.2-r1-arm64-v8a-release.apk` · 135592599 bytes · SHA-256: `62DEB4D0C329CEA95AC2FE7E68B5E5CAE9AD8CF30D4398428BBF689D1EB8EA76`

## 162.0.1-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_162_0_1_RELEASE`（`ce6adfe35a90`）。上游增量 525 个文件（17071 行新增、9762 行删除）。

#### 本版变更（同步官方 162.0.1）

- 合并官方 Firefox Android 162.0.1 正式版增量：包含信任面板证书详情与欧盟 QWAC 信任标记改进（证书缺少组织/地区/国家时回退显示通用名、仅在安全页面且存在可展示证书详情时可打开详情页、QWAC UI 改为由 Nimbus 控制）、`ListenMediaSessionService` 空播放状态媒体按键防护、`GeckoInputStream` / `WebExecutorSupport` 修复、Remote Settings / Merino 清单与本地化更新。
- 核对本仓库改动与上游 162.0.1 的 5 处非语言文件交集（`nimbus.fml.yaml`、`Settings.kt`、`preference_keys.xml`、`secret_settings_preferences.xml`、`python/sites/mach.txt`），确认本仓库所有修改均仍然有效且无重复；未引入固定期限活动。
- 86 个冲突文件均为 `values-*/strings.xml`；上游未改动英文 `values/strings.xml`，冲突语言文件保留本仓库版本，`values-zh-rCN` 保持 0 缺失、0 重复。
- 沿用官方 arm64-v8a `versionCode 2016202074` 与上游 `versionName 162.0.1`。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用固定官方 162.0.1 多语言 GeckoView（99 个 Gecko 语言包），沿用官方 `versionCode 2016202074` 与上游 `versionName 162.0.1`；未在本地编译或打包 GeckoView。
- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin` 与定向单元测试（`CertificateDetailsTest`、`CertificateIssuedToTest`、`ExpandedTabGroupTest`、`BottomSheetSceneStrategyTest`、`TabGroupSheetBackTest`、`TabStorageMiddlewareTest`）全部通过；`lintVitalRelease`、v2/v3 签名与多语言包校验通过。
- APK：`Fenix-162.0.1-r1-arm64-v8a-release.apk`，大小 `135543447` 字节，SHA-256：`20D4E555900955561BF3A93B79C6FCF4742B313C25035806C44BADE6815EA417`。

### English

Official upstream baseline: `FIREFOX-ANDROID_162_0_1_RELEASE` (`ce6adfe35a90`). Upstream delta spans 525 files (17071 insertions, 9762 deletions).

#### This change (sync official 162.0.1)

- Merged the official Firefox Android 162.0.1 release delta: Trust Panel certificate details and EU QWAC trust mark improvements (common-name fallback when organization/locality/country are absent, gating certificate details on secure pages with displayable details, moving QWAC UI to Nimbus), `ListenMediaSessionService` media-button guard when nothing is loaded, `GeckoInputStream` / `WebExecutorSupport` fixes, Remote Settings / Merino manifest updates, and localization updates.
- Audited all 5 non-locale files touched by both the fork and upstream (`nimbus.fml.yaml`, `Settings.kt`, `preference_keys.xml`, `secret_settings_preferences.xml`, `python/sites/mach.txt`) and confirmed all fork changes remain valid with no duplication; no fixed-term activity was introduced.
- All 86 conflicted files were `values-*/strings.xml`; upstream changed no English string in `values/strings.xml`, so conflicted locales keep the fork content and `values-zh-rCN` keeps 0 missing and 0 duplicate entries.
- Keeps the official arm64-v8a `versionCode 2016202074` and upstream `versionName 162.0.1`.

#### Release and validation

- Publishes only `arm64-v8a` using the pinned official 162.0.1 multi-locale GeckoView (99 Gecko locales), official `versionCode 2016202074`, and upstream `versionName 162.0.1`; no local GeckoView was compiled or packaged.
- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`, targeted unit tests (`CertificateDetailsTest`, `CertificateIssuedToTest`, `ExpandedTabGroupTest`, `BottomSheetSceneStrategyTest`, `TabGroupSheetBackTest`, `TabStorageMiddlewareTest`), `lintVitalRelease`, v2/v3 signing, and multi-locale verification all pass.
- APK: `Fenix-162.0.1-r1-arm64-v8a-release.apk`, `135543447` bytes, SHA-256: `20D4E555900955561BF3A93B79C6FCF4742B313C25035806C44BADE6815EA417`.

## 162.0-r2

### 中文

官方上游基线：`FIREFOX-ANDROID_162_0_RELEASE`（`28eab01ab96b`）。

#### 本版变更

- 修复展开标签页组右上角 `+` 按钮在默认配置（未开启 HNT）下点击无反应的问题：`ExpandedTabGroupActionsBuilder` 不再在 `homepageAsNewTabEnabled` 为 `false` 时返回空操作，并移除 `TabManagementFragment` 中遗留的未调用私有实现。
- 修复从外部流（`TabGroupFlowFragment`）打开展开标签页组时系统返回键被吞掉无法关闭弹窗的问题，同时补齐 `+` 按钮点击后的主页跳转。
- 修复 162.0 主菜单重写后两处品牌回退：`DefaultBrowserMenuItemProvider` 与 `MenuBanner` 不再渲染 Mozilla 默认浏览器狐狸插图，关闭按钮垂直居中于右侧；Custom Tab 的 “Powered by Fenix” 归属菜单项恢复为兔子图标。
- 全局替换或隐藏其余用户可见界面中的 Mozilla / Firefox 美术资产：标签页条、标签页网格、缩略图回退、分享二维码、使用条款弹窗、微调查、研究问卷与拦截计数卡片统一替换为兔子图标；书签空态/搜索无结果、下载空态、标签搜索无结果、设置搜索无结果、账号登录推广卡、发送到设备空态/错误态、启动崩溃页、合集迁移卡、标签页组引导卡、IP 保护与 AI 控制面板隐藏上游狐狸插图，同时修正启动崩溃页与 IP 保护推广卡中的产品名引用。
- 清理上游已实现或已删除的过时代码与孤儿文件：移除 `TabGroupLinkUseCases.addTabToGroupOrCreateGroup`、`ContextMenuCandidate.createOpenInNewTabCandidate` 未使用的 `parentId`/`onTabCreated` 参数、`TabManagerFloatingToolbar` 冗余拆分、8 个上游已删除的孤儿源码/资源文件及 3 个对应单测，并恢复 22 个非 Android 脚本的文件权限漂移与 `longfox` 格式化漂移。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用固定官方 162.0 多语言 GeckoView（99 个 Gecko 语言包），沿用官方 `versionCode 2016200154` 与上游 `versionName 162.0`；未在本地编译或打包 GeckoView。
- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、`fenix:compileDebugAndroidTestKotlin` 与定向单元测试全部通过；`lintVitalRelease`、v2/v3 签名与多语言包校验通过。
- APK：`Fenix-162.0-r2-arm64-v8a-release.apk`，大小 `135482007` 字节，SHA-256：`AFF17617E1F3CBDDD2C7EC1F8B3F9006ECDE04468514D88C12ADCE1E26FF8855`。

### English

Official upstream baseline: `FIREFOX-ANDROID_162_0_RELEASE` (`28eab01ab96b`).

#### This change

- Fixed the expanded tab group header `+` button doing nothing when `homepageAsNewTabEnabled` is `false` (the default): `ExpandedTabGroupActionsBuilder` now always creates and adds the new homepage tab to the group, and the dead private `expandedTabGroupActions` copy in `TabManagementFragment` is removed.
- Fixed system Back being swallowed in `TabGroupFlowFragment`'s expanded tab group sheet by wiring `onBack` to `TabGroupAction.NavigateBackInvoked`, and wired `onAddNewTabCompleted` to navigate home.
- Fixed two branding regressions introduced by the 162.0 menu rewrite: `DefaultBrowserMenuItemProvider` and `MenuBanner` now omit the Mozilla fox illustration with the dismiss button vertically centered on the right, and the Custom Tab "Powered by Fenix" attribution uses the Fenix rabbit icon.
- Replaced or hid remaining user-facing Mozilla / Firefox artwork across the app: tab strip, tab grid, thumbnail fallback, share QR code, Terms of Use sheet, microsurveys, research survey, and trackers-blocked card now use the rabbit mark; empty/error/promo fox illustrations in Bookmarks, Downloads, Tab Search, Settings Search, Account Sign-In promo, Send to Devices, Startup Crash, Collections Migration, Tab Group Onboarding, IP Protection, and AI Controls are hidden cleanly, and product-name strings in Startup Crash and IP Protection promo now use Fenix.
- Cleaned up upstream-superseded code and orphan files: removed unused `TabGroupLinkUseCases.addTabToGroupOrCreateGroup`, unused `parentId`/`onTabCreated` parameters in `ContextMenuCandidate.createOpenInNewTabCandidate`, unnecessary `NewTabFloatingActionButton` extraction in `TabManagerFloatingToolbar`, 8 upstream-deleted orphan source/resource files plus 3 orphan unit tests, and restored 22 file-mode-only non-Android scripts and `longfox` formatting drift.

#### Release and validation

- Publishes only `arm64-v8a` using the pinned official 162.0 multi-locale GeckoView (99 Gecko locales), official `versionCode 2016200154`, and upstream `versionName 162.0`; no local GeckoView was compiled or packaged.
- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`, `fenix:compileDebugAndroidTestKotlin`, targeted unit tests, `lintVitalRelease`, v2/v3 signing, and multi-locale verification all pass.
- APK: `Fenix-162.0-r2-arm64-v8a-release.apk`, `135482007` bytes, SHA-256: `AFF17617E1F3CBDDD2C7EC1F8B3F9006ECDE04468514D88C12ADCE1E26FF8855`.

## 162.0-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_162_0_RELEASE`（`28eab01ab96b`）。上游增量 16248 个文件（580279 行新增、
417649 行删除）。

#### 本版变更（同步官方 162.0）

- 采用上游重写的主菜单：新的 `MenuFragment`、`MenuScaffold`、`MenuBuilder` 与按目标划分的菜单配置取代
  `MenuDialogFragment`、`MainMenu`、`CustomTabMenu`、`MenuBanner` 与 `MenuNavigationMiddleware`；
  默认浏览器横幅改为由 `DefaultBrowserMenuItemProvider` 提供的菜单项。
- 上下文菜单的「在标签页群组中打开」抽取为 `TabGroupContextMenuCandidate`，并保留 fork 的动态标签：
  按父标签是否已在群组中显示「在标签页群组中打开」或「新建标签页群组打开」。
- 展开群组的动作与分享逻辑移入 `ExpandedTabGroupActionsBuilder` 与 `shareTabGroup` 扩展；分享缩略图的
  ColorOS 兼容处理随上游实现保留，原先依赖已移除控制器 API 的私有实现删除。
- `InteractableList` 改为带落位动画的实现；fork 的 `resetImmediately()` / `resetForItemChange()` 以
  `resetImmediately` 形式保留，拖拽偏移缓存并入 `offsetFromLayout`。
- `BaseBrowserFragment` 的 PIN/WebAuthn 提示改用 `ActivityResultLauncher`；画中画支持新增
  `PictureInPictureActivity` 与 `PictureInPictureMiddleware`。
- 构建工具链升级到 Gradle 9.9.1 与 JDK 25.0.5+8，`tools/fenix/mach-local.ps1` 指向新的 JDK。
- 移除上游新近完成的 Wrexham A.F.C. 首页赛事组件（固定期限赞助活动）：`SportsWidgetState`、
  `SportsWidgetReducer`、`AppAction.SportsWidgetAction`、`AppState.sportsWidgetState`、
  `components/Sports`、`home/sports` UI、首页渲染、两个设置项、偏好键、Nimbus 特性、队徽图标与
  25 条 `wrex_widget_*` 字符串全部删除；地址栏 sports 建议保留。
- 上游新增的 41 条英文串中 39 条随合并进入，`contextmenu_open_in_tab_group` 因新候选代码引用而补回；
  `values-zh-rCN` 补译 34 条，并清理合并引入的 2 条重复。
- 版本号随基线为 `162.0`，沿用官方 arm64-v8a `versionCode 2016200154`。

#### 上游改动（用户可见）

- 主菜单支持自定义与分区管理：可隐藏分区、重置为默认菜单，并显示「无法隐藏此分区」提示。
- 新增画中画：工具栏按钮与 `PictureInPictureActivity`。
- 证书面板细分「颁发给」「验证者」「欧盟信任标记」；连接安全面板提供「查看证书详情」。
- 账号设置新增登录推广卡与配对引导（扫码或邮箱登录）。
- 标签页群组相关提示：添加到群组、移动到群组的 Snackbar 与「查看」操作。
- 新增「将搜索小组件添加到主屏幕」设置项；崩溃报告对话框文案更新。

#### 品牌与功能精简

- 正式版 launcher、圆形图标、adaptive icon 与主题图标使用兔子品牌；新标签页左上角与关于页显示
  「兔子 + Fenix」wordmark；Fenix Labs、关于页、主屏搜索小组件与 Custom Tab 的 “Powered by Fenix”
  菜单项使用 Fenix 品牌；默认浏览器提示不显示 Mozilla 美术资源。
- 界面与 Gecko 内置品牌资源中的产品名统一为 Fenix；上游来源与许可说明中必要的 Firefox、Mozilla、
  GeckoView 名称保留。
- 盾牌面板三种横幅状态仍为纯文本左对齐，不渲染上游狐狸插图；已防护状态的紫→橙渐变底板保留。
- 密码、地址、信用卡与个人信息管理仍从 UI、Android 自动填充服务与默认同步数据范围中移除；新菜单中
  `FenixMenuItem.Passwords` 仍映射到 `EmptyMenuItemProvider`，系统自动填充提供方列表仍不提供 Fenix。

#### 标签页与标签页组

- 标签页托盘只保留卡片（网格）布局；浏览器工具栏下方的标签页条仍使用原地重排列表。
- 展开群组保留完整功能集：群组作用域多选、复用全部标签页样式的选择工具栏与二级菜单、选择期间的系统
  返回键消费、手动收起只折叠群组，以及始终可见的新建标签页动作（`onAddNewTabClick` 保持非空）。
- 群组底部弹窗只有全高与收起两种状态；群组内标签页的移出群组、关闭后清空群组、撤销恢复到原群组三条
  存储动作保留，并在新的流程中间件中显式列为由托盘处理。
- 拖拽落点以可见群组边界为准；列表与网格的拖拽状态在显示项变化时立即重置。

#### 本地化

- `values/strings.xml` 保留 fork 的 5 条本地串并补回 `contextmenu_open_in_tab_group`；72 个冲突 locale
  保留 fork 措辞，其余 locale 采用上游翻译；`values-zh-rCN` 0 缺失、0 重复。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 162.0 多语言 GeckoView，沿用官方 `versionCode 2016200154` 与上游
  `versionName 162.0`；未进行本地 GeckoView 编译或打包。
- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin` 与
  `fenix:compileDebugAndroidTestKotlin` 通过。
- `fenix:testDebugUnitTest`：7591 个测试，271 个失败，1878 个跳过；失败与 161.0.1-r1 同类，仍为 Robolectric/Windows 环境限制（249 个 megazord/Glean、11 个下载路径分隔符、5 个目录重命名、4 个 Robolectric SQLite、1 个 `markAsTriggered`、1 个 `PackageManager`）。
- `docs/` 有 83 个文件变化，文档门禁用新输出目录重跑：`Failures: 0`、`Known Failures: 8`。
- 162.0 基线把 `CLOBBER` 推进到 2026-12-02 合并日，因此先完成一次完整本地 Gecko 构建，随后
  `fenix:assembleDebug` 与单元测试才可运行；发布 APK 仍使用固定官方 GeckoView 包，未在本地编译或打包
  GeckoView。构建工具链升级到 Gradle 9.9.1 与 JDK 25.0.5+8。
- APK：`Fenix-162.0-r1-arm64-v8a-release.apk`，大小 `135763707` 字节，SHA-256：`E5014AB1BB061B56B588E39C5DED8B1191E58BE1030ACA3FC34E444E8DC923C3`。

### English

Official upstream baseline: `FIREFOX-ANDROID_162_0_RELEASE` (`28eab01ab96b`). Upstream delta: 16248 files,
580279 insertions, 417649 deletions.

#### This change (the 162.0 sync)

- Adopts the rewritten upstream menu: `MenuFragment`, `MenuScaffold`, `MenuBuilder`, and the per-target
  configurations replace `MenuDialogFragment`, `MainMenu`, `CustomTabMenu`, `MenuBanner`, and
  `MenuNavigationMiddleware`; the default-browser banner is now a menu item provided by
  `DefaultBrowserMenuItemProvider`.
- The "open in tab group" context menu candidate is extracted into `TabGroupContextMenuCandidate`, keeping
  the fork's dynamic label ("Open in tab group" or "Open in new tab group" depending on the parent tab).
- The expanded-group actions and sharing move into `ExpandedTabGroupActionsBuilder` and the `shareTabGroup`
  extension; the fork's ColorOS thumbnail workaround is retained by the shared implementation, and the
  obsolete controller-based private copy is removed.
- `InteractableList` now animates the dropped item; the fork keeps `resetImmediately()` and
  `resetForItemChange()`, implemented on top of the new drop animation, and the offset cache lives in
  `offsetFromLayout`.
- `BaseBrowserFragment` moves the PIN and WebAuthn prompt results to an `ActivityResultLauncher`, and
  picture-in-picture arrives as `PictureInPictureActivity` plus `PictureInPictureMiddleware`.
- The toolchain moves to Gradle 9.9.1 and JDK 25.0.5+8, with `tools/fenix/mach-local.ps1` pointing at it.
- The now fully integrated Wrexham A.F.C. homepage widget, a fixed-term sponsorship campaign, is removed
  again: `SportsWidgetState`, `SportsWidgetReducer`, `AppAction.SportsWidgetAction`,
  `AppState.sportsWidgetState`, `components/Sports`, the `home/sports` UI, the homepage rendering, two
  settings, preference keys, the Nimbus feature, badge artwork, and 25 `wrex_widget_*` strings. The
  awesomebar sports suggestions are retained.
- 39 of the 41 English strings the delta adds are in; `contextmenu_open_in_tab_group` is restored because
  the new candidate refers to it. `values-zh-rCN` gained 34 translations and two merge-introduced
  duplicates were collapsed.
- The version is `162.0` and the upstream arm64-v8a `versionCode` is `2016200154`.

#### Upstream changes (user-visible)

- The main menu can be customized and organized by section: sections can be hidden, the menu can be reset
  to its default, and "Can't hide this section" is shown where hiding is not allowed.
- Picture-in-picture is available through a toolbar button and `PictureInPictureActivity`.
- The certificate panel splits out "Issued to", "Verified by", and the EU trust mark, and the connection
  security panel links to the certificate details.
- Account settings gain a sign-in promo card and a sync pairing flow.
- Tab group actions confirm with "Added to" / "Moved to" snackbars and a "View" action.
- A new "Add search widget to Home screen" setting and refreshed crash dialog strings.

#### Branding and feature reductions

- The launcher, round icon, adaptive icon, and themed icon use the rabbit branding; the new tab and the
  About page show the rabbit plus Fenix wordmark; Fenix Labs, the About page, the home-screen search
  widget, and the Custom Tab "Powered by Fenix" item use Fenix branding; the default-browser prompt shows
  no Mozilla artwork.
- The product name is Fenix throughout the UI and Gecko's built-in brand resources; Firefox, Mozilla, and
  GeckoView names remain where upstream provenance and licensing require them.
- The three shield panel banner states stay text-only and left-aligned instead of drawing upstream's fox
  illustrations; the protected state keeps its purple-to-orange gradient plate.
- Passwords, addresses, credit cards, and personal information stay out of the UI, the Android autofill
  service, and the default sync scope; `FenixMenuItem.Passwords` still maps to an `EmptyMenuItemProvider`
  in the new menu, and Fenix is not offered as a system autofill provider.

#### Tabs and tab groups

- The tabs tray keeps only the grid layout; the browser tab strip keeps the in-place reorder list.
- Expanded groups keep the full feature set: group-scoped multi-select, the selection toolbar and menu
  reusing the all-tabs styling, Back consumed by the group while that toolbar is open, manual dismissal
  collapsing only the group, and an always-visible new-tab action (`onAddNewTabClick` stays non-nullable).
- The group bottom sheet has exactly two states, and the storage actions for tabs removed from a group,
  tabs closed from a group, and undo restoring tabs into their group are kept and listed as tray-handled
  in the new flow middleware.
- Drop positions anchor to the visible group edge, and list and grid drag state resets immediately when
  the displayed items change.

#### Localization

- `values/strings.xml` keeps the fork's 5 local strings and restores `contextmenu_open_in_tab_group`; the
  72 conflicted locales keep the fork's wording and the remaining locales take upstream's translations;
  `values-zh-rCN` has 0 missing and 0 duplicate names.

#### Release and validation

- Only the `arm64-v8a` APK is published, using the official 162.0 multi-locale GeckoView with the official
  `versionCode 2016200154` and upstream `versionName 162.0`; no local GeckoView was compiled or packaged.
- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`, and
  `fenix:compileDebugAndroidTestKotlin` pass.
- `fenix:testDebugUnitTest`: 7591 tests, 271 failures, 1878 skips; the failures match the 161.0.1-r1 categories and stay Robolectric-on-Windows environment limits (249 megazord/Glean, 11 download path separators, 5 directory renames, 4 Robolectric SQLite, 1 `markAsTriggered`, 1 `PackageManager`).
- 83 files under `docs/` changed, so the documentation gate was rerun into a new output directory:
  `Failures: 0` with `Known Failures: 8`.
- The 162.0 baseline advances `CLOBBER` to the 2026-12-02 merge day, so one full local Gecko build was
  completed before `fenix:assembleDebug` and the unit tests could run; the release APK still uses the
  pinned official GeckoView package. The toolchain moves to Gradle 9.9.1 and JDK 25.0.5+8.
- APK: `Fenix-162.0-r1-arm64-v8a-release.apk`, `135763707` bytes, SHA-256: `E5014AB1BB061B56B588E39C5DED8B1191E58BE1030ACA3FC34E444E8DC923C3`.
## 161.0.1-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_161_0_1_RELEASE`（`33d569888c77`）。上游增量 556 个文件（21280 行新增、
34304 行删除），除版本戳外几乎全部是本地化。

#### 本版变更（同步官方 161.0.1）

- 采纳上游修复：`AdjustMetricsService` 改用 `accumulateSingleSample` 记录归因耗时，避开监听器在 Glean
  初始化前运行导致的崩溃（bug 2090806）；`SummarizationFragment` 在惰性 view-model 工厂外层取出
  `crashReporter`；Merino 清单与 `initial_experiments.json` 更新；CSP、zstd 与 CSS 打印测试等 Gecko 修复。
- 85 个 `values-*/strings.xml` 冲突全部来自行尾差异（fork 为 CRLF、上游为 LF）。该增量不新增英文串，
  因此每个冲突都裁决到 fork 内容；`values-zh-rCN` 保持 0 缺失、0 重复。
- 该增量没有新增固定期限活动，活动策略无需删除任何内容。
- 版本号随基线为 `161.0.1`，沿用官方 arm64-v8a `versionCode 2016199482`。

#### 上游改动（用户可见）

- 多语言翻译刷新，并新增 14 个本地化文件（含 `values-brh` 等新语种资源）。

#### 承接 161.0-r2（标签页拖拽）

- 修复「全部标签页」拖拽回弹：当组内成员在底层标签页顺序中不连续时，把普通标签页或整个组拖到该组
  后面会落在组卡片与下一个可见项目之间，不再跳到靠后的组成员之后。

#### 品牌与功能精简

- 正式版 launcher、圆形图标、adaptive icon 与主题图标使用兔子品牌；新标签页左上角与关于页显示
  「兔子 + Fenix」wordmark；Fenix Labs、关于页、主屏搜索小组件与 Custom Tab 的 “Powered by Fenix”
  菜单项使用 Fenix 品牌；默认浏览器提示不显示 Mozilla 美术资源。
- 界面与 Gecko 内置品牌资源中的产品名统一为 Fenix；上游来源与许可说明中必要的 Firefox、Mozilla、
  GeckoView 名称保留。
- 盾牌面板三种横幅状态仍为纯文本左对齐，不渲染上游狐狸插图；已防护状态的紫→橙渐变底板保留。
- 密码、地址、信用卡与个人信息管理仍从 UI、Android 自动填充服务与默认同步数据范围中移除：
  `BackgroundServices` 只同步历史、书签与标签页，账号设置页不恢复密码/信用卡/地址复选框；系统自动
  填充提供方列表中仍不提供 Fenix，Play 商店评分与评论提示入口仍未恢复。

#### 标签页与标签页组

- 标签页托盘只保留卡片（网格）布局；浏览器工具栏下方的标签页条仍使用原地重排列表。
- 展开群组保留完整功能集：群组作用域多选、复用全部标签页样式的选择工具栏与二级菜单、选择期间的系统
  返回键消费、手动收起只折叠群组，以及始终可见的新建标签页动作。
- 群组底部弹窗只有全高与收起两种状态；群组内标签页的移出群组、关闭后清空群组、撤销恢复到原群组三条
  存储动作保留。
- 群组页面产生的新标签默认留在当前群组，并提供「在标签页群组内打开」与「新建标签页组打开」长按菜单项；
  拖拽落点以可见群组边界为准。

#### 本地化

- `values/strings.xml` 保留 fork 的 5 条本地串；85 个冲突 locale 保留 fork 措辞，其余 locale 采用上游
  翻译；`values-zh-rCN` 0 缺失、0 重复。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 161.0.1 多语言 GeckoView，沿用官方 `versionCode 2016199482` 与上游
  `versionName 161.0.1`；未进行本地 GeckoView 编译或打包。
- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin` 与 arm64-v8a release 构建通过。
- `fenix:testDebugUnitTest`：7288 项，271 失败、1806 跳过。失败全部是已记录的 Windows 环境限制：249 项 megazord/JNA 原生库缺失、11 项下载路径分隔符、5 项目录重命名、4 项 Robolectric SQLite，以及既有的 `markAsTriggered` 与 `PackageManager` 两项。
- `docs/` 未改动，文档门禁沿用基线结果：`Failures: 0`、`Known Failures: 30`。
- `CLOBBER` 仍为 2026-11-18 合并日，已有完整本地 Gecko 构建可复用。
- APK：`Fenix-161.0.1-r1-arm64-v8a-release.apk`，大小 `133113639` 字节，SHA-256：
  `AFF6997A4D35F6CEC46DC005FB8096477E35E5EC9DAA26272C2F55139A09D465`。

### English

Official upstream baseline: `FIREFOX-ANDROID_161_0_1_RELEASE` (`33d569888c77`). Upstream delta: 556 files,
21280 insertions, 34304 deletions; apart from the version stamps it is almost entirely localization.

#### This change (the 161.0.1 sync)

- Adopted upstream fixes: `AdjustMetricsService` records attribution time with `accumulateSingleSample`
  instead of the Glean timing API, which crashed when the listener ran before Glean initialization
  (bug 2090806); `SummarizationFragment` captures the `crashReporter` outside the lazy view-model factory;
  the Merino manifest and `initial_experiments.json` are refreshed; and the delta carries CSP, zstd, and CSS
  print test fixes.
- All 85 `values-*/strings.xml` conflicts came from line endings (the fork is CRLF, upstream is LF). The
  delta adds no English string, so every conflict resolves to the fork's content, and `values-zh-rCN` keeps
  0 missing and 0 duplicate names.
- The delta adds no fixed-term activity, so the activity policy removes nothing.
- The version is `161.0.1` and the upstream arm64-v8a `versionCode` is `2016199482`.

#### Upstream changes (user-visible)

- Translation refreshes and 14 new locale resource files, including new languages such as `values-brh`.

#### Carried from 161.0-r2 (the tab drag fix)

- Fixed drag-and-drop snapback in All Tabs. When a group's members are separated in the underlying tab
  order, dropping a tab or an entire group after that group now places it between the group card and the
  next visible item, not after a later group member.

#### Branding and feature reductions

- The launcher, round icon, adaptive icon, and themed icon use the rabbit branding; the new tab and the
  About page show the rabbit plus Fenix wordmark; Fenix Labs, the About page, the home-screen search
  widget, and the Custom Tab "Powered by Fenix" item use Fenix branding; the default-browser prompt shows
  no Mozilla artwork.
- The product name is Fenix throughout the UI and Gecko's built-in brand resources; Firefox, Mozilla, and
  GeckoView names remain where upstream provenance and licensing require them.
- The three shield panel banner states stay text-only and left-aligned instead of drawing upstream's fox
  illustrations; the protected state keeps its purple-to-orange gradient plate.
- Passwords, addresses, credit cards, and personal information stay out of the UI, the Android autofill
  service, and the default sync scope: `BackgroundServices` syncs only history, bookmarks, and tabs, the
  account settings screen restores no passwords/credit-card/address switches, Fenix is not offered as a
  system autofill provider, and the Play Store rating and review prompt entry points stay removed.

#### Tabs and tab groups

- The tabs tray keeps only the grid layout; the browser tab strip keeps the in-place reorder list.
- Expanded groups keep the full feature set: group-scoped multi-select, the selection toolbar and menu
  reusing the all-tabs styling, Back consumed by the group while that toolbar is open, manual dismissal
  collapsing only the group, and an always-visible new-tab action.
- The group bottom sheet has exactly two states, and the storage actions for tabs removed from a group,
  tabs closed from a group, and undo restoring tabs into their group are kept.
- Tabs opened from a group page stay in that group, with the "open link in tab group" and "open link in
  new tab group" menu items; drop positions anchor to the visible group edge.

#### Localization

- `values/strings.xml` keeps the fork's 5 local strings; the 85 conflicted locales keep the fork's wording
  and the remaining locales take upstream's translations; `values-zh-rCN` has 0 missing and 0 duplicate
  names.

#### Release and validation

- Only the `arm64-v8a` APK is published, using the official 161.0.1 multi-locale GeckoView with the
  official `versionCode 2016199482` and upstream `versionName 161.0.1`; no local GeckoView was compiled or
  packaged.
- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, and the arm64-v8a release build pass.
- `fenix:testDebugUnitTest`: 7288 tests, 271 failed, 1806 skipped. Every failure is a recorded Windows environment limitation: 249 megazord/JNA native-library failures, 11 download path separators, 5 directory renames, 4 Robolectric SQLite, and the known `markAsTriggered` and `PackageManager` cases.
- No file under `docs/` changed, so the gate keeps the baseline result: `Failures: 0` with
  `Known Failures: 30`.
- `CLOBBER` is still the 2026-11-18 merge day, and the existing full local Gecko build is reused.
- APK: `Fenix-161.0.1-r1-arm64-v8a-release.apk`, `133113639` bytes, SHA-256:
  `AFF6997A4D35F6CEC46DC005FB8096477E35E5EC9DAA26272C2F55139A09D465`.
## 161.0-r2

### 中文

- 修复「全部标签页」中的拖拽回弹：当组内成员在底层标签页顺序中不连续时，把普通标签页或整个组拖到该组后面，会落在组卡片与下一个可见项目之间，不再跳到靠后的组成员之后。
- 上游基线仍为 `FIREFOX-ANDROID_161_0_RELEASE`（`9c70d5d48c86`）。标签页数据协调器模块的 60 项单元测试全部通过；回归测试覆盖拖动普通标签页与整个组。未做真机手势验证。
- `Fenix-161.0-r2-arm64-v8a-release.apk`：`133109543` 字节，SHA-256 `D0ED09F3AA941C49ADA1D2565E62717558CC1479234626B825FF35C7FB2F60C7`。已校验 99 个 Gecko 语言资源与原生库；APK v2/v3 签名有效，签名证书与 r1 相同。

### English

- Fixed drag-and-drop snapback in All Tabs. When a group's members are separated in the underlying tab order, dropping a tab or an entire group after that group now places it between the group card and the next visible item, not after a later group member.
- The upstream baseline remains `FIREFOX-ANDROID_161_0_RELEASE` (`9c70d5d48c86`). All 60 tab data coordinator unit tests passed, including the regression test for moving both a tab and a group. The gesture was not tested on a physical device.
- `Fenix-161.0-r2-arm64-v8a-release.apk`: `133109543` bytes, SHA-256 `D0ED09F3AA941C49ADA1D2565E62717558CC1479234626B825FF35C7FB2F60C7`. The build verified 99 Gecko locales and the native libraries. APK v2/v3 signatures are valid and the signing certificate matches r1.

## 161.0-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_161_0_RELEASE`（`9c70d5d48c86`）。上游增量 10813 个文件（650696 行新增、
259307 行删除）。

#### 本版变更（同步官方 161.0）

- 采用上游的标签页数据重构：`feature-tabdata-coordinator` 的 `TabDataCoordinator`、`TabsSnapshot` 与
  `TabsSnapshotMapper` 负责生成标签页托盘模型，`TabStorageMiddleware` 收缩为编排层。fork 的
  `transformTabData` 由上游同名实现取代；三条 fork 专属存储动作（移出群组、关闭后清空群组、撤销恢复）
  通过新增的 `tabGroupRepository` 参数保留。
- 上游删除实验性首页头部（`ExperimentalHomepageHeader`、`HeaderState.Experimental`、新闻按钮动画），
  首页工具栏新增「故事」与隐私模式按钮；fork 的「新建标签页快捷方式」动作与处理逻辑保留。
- 菜单提供方接口改为 `itemsFlow`，`HistoryMenuItemProvider` 接收 `MenuTarget`；上游删除 `LazyMonitored`，
  fork 剩余调用点改为 `by lazy`。
- 移除上游新增的 Wrexham A.F.C. 首页赛事组件（固定期限赞助活动）：13 个 `home/sports` 源文件、25 个俱乐部
  队徽图标、Wrexham 壁纸集合入口、2 个偏好键、25 条 `wrex_widget_*` 字符串与
  `homepage-wrexham-widget` Nimbus 特性一并删除；与活动无关的地址栏 sports 建议保留。
- 上游新增的 27 条英文串在 `values-zh-rCN` 中补译，相对 `values/strings.xml` 无缺失、无重复。
- 版本号随基线为 `161.0`，沿用官方 arm64-v8a `versionCode 2016197106`。

#### 上游改动（用户可见）

- 扩展更新的权限变更确认：菜单中显示「查看更新」与「查看设置以更新」，并提供扩展移除确认对话框。
- AI controls 新增「朗读页面」开关。
- 首页搜索位置可选「中间」与「顶部」；链接可选择在 YouTube 应用中打开。
- 账号设置新增「同步此设备」开关及其说明。
- 下载列表中 `data:`/`blob:` 来源条目显示「（数据）」。
- 证书面板新增「安全连接」分区标题；PDF 工具新增添加签名的无障碍描述；阅读模式菜单项改为
  「阅读模式，阅读或朗读页面」。
- Android Automotive 新增敏感数据设备锁设置对话框。

#### 品牌与功能精简

- 正式版 launcher、圆形图标、adaptive icon 与主题图标使用兔子品牌；新标签页左上角与关于页显示
  「兔子 + Fenix」wordmark；Fenix Labs、关于页、主屏搜索小组件与 Custom Tab 的 “Powered by Fenix”
  菜单项使用 Fenix 品牌；默认浏览器提示不显示 Mozilla 美术资源。
- 界面与 Gecko 内置品牌资源中的产品名统一为 Fenix；上游来源与许可说明中必要的 Firefox、Mozilla、
  GeckoView 名称保留。
- 盾牌面板三种横幅状态仍为纯文本左对齐，不渲染上游狐狸插图；已防护状态的紫→橙渐变底板保留。
- 密码、地址、信用卡与个人信息管理仍从 UI、Android 自动填充服务与默认同步数据范围中移除：
  `BackgroundServices` 只同步历史、书签与标签页，账号设置页不恢复密码/信用卡/地址复选框；系统自动
  填充提供方列表中仍不提供 Fenix，Play 商店评分与评论提示入口仍未恢复。

#### 标签页与标签页组

- 标签页托盘只保留卡片（网格）布局；浏览器工具栏下方的标签页条仍使用原地重排列表。
- 展开群组保留完整功能集：群组作用域多选、复用全部标签页样式的选择工具栏与二级菜单、选择期间的系统
  返回键消费、手动收起只折叠群组，以及始终可见的新建标签页动作。
- 群组底部弹窗只有全高与收起两种状态；群组内标签页的移出群组、关闭后清空群组、撤销恢复到原群组三条
  存储动作保留，`TabStorageMiddlewareTest` 覆盖这些动作与聚焦群组自动展开、末个非群组标签页移除、
  非连续群组标签页索引三处行为。
- 群组页面产生的新标签默认留在当前群组，并提供「在标签页群组内打开」与「新建标签页组打开」长按菜单项。

#### 本地化

- `values/strings.xml` 合并后保留 fork 的 5 条本地串（关于页修订号、菜单横幅关闭、群组多选移除标签、
  两条「在群组内打开链接」），并采用上游 161.0 新增串。
- 20 个仍冲突的 locale 文件全部按 fork 措辞裁决，其余 locale 采用上游译文；`values-zh-rCN` 0 缺失、
  0 重复。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 161.0 多语言 GeckoView，沿用官方 `versionCode 2016197106` 与上游
  `versionName 161.0`；未进行本地 GeckoView 编译或打包。
- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:compileDebugAndroidTestKotlin` 与 arm64-v8a release 构建通过。
- `fenix:testDebugUnitTest`：7288 项，271 失败、1806 跳过。失败全部是已记录的 Windows 环境限制：249 项 megazord/JNA 原生库缺失、11 项下载路径分隔符、5 项目录重命名、4 项 Robolectric SQLite，以及既有的 `markAsTriggered` 与 `PackageManager` 两项。
- `docs/` 有 17 个文件变化，文档门禁用新输出目录重跑：`Failures: 0`、`Known Failures: 30`。
- 161.0 基线把 `CLOBBER` 推进到 2026-11-18 合并日，因此先完成一次完整本地 Gecko 构建，随后
  `fenix:assembleDebug` 与单元测试才可运行；发布 APK 仍使用固定官方 GeckoView 包，未在本地编译或打包
  GeckoView。
- APK：`Fenix-161.0-r1-arm64-v8a-release.apk`，大小 `133109425` 字节，SHA-256：
  `8A2D3E434D1E8DBE4C34AFAD6152B0F25A6B408BB364E557C07CE987366B5925`。

### English

Official upstream baseline: `FIREFOX-ANDROID_161_0_RELEASE` (`9c70d5d48c86`). Upstream delta: 10813 files,
650696 insertions, 259307 deletions.

#### This change (the 161.0 sync)

- Adopts the upstream tab data refactor: `TabDataCoordinator`, `TabsSnapshot`, and the new
  `TabsSnapshotMapper` in `feature-tabdata-coordinator` build the tray models, and `TabStorageMiddleware`
  becomes an orchestration layer. The fork's `transformTabData` is replaced by the upstream mapper with the
  same ordering; its three storage actions (removed from group, closed from group, undo restore) survive
  through a new `tabGroupRepository` argument.
- Upstream deleted the experimental homepage header (`ExperimentalHomepageHeader`, `HeaderState.Experimental`,
  the news-button animation) and added Stories and private-mode home toolbar actions; the fork's new-tab
  shortcut action and handler are kept.
- `MenuItemProvider` now exposes `itemsFlow`, `HistoryMenuItemProvider` takes a `MenuTarget`, and upstream
  deleted `LazyMonitored`, so the remaining fork sites use `by lazy`.
- The upstream Wrexham A.F.C. homepage widget, a fixed-term sponsorship campaign, is removed: 13
  `home/sports` sources, 25 club badge drawables, the Wrexham wallpaper collection entry, 2 preference keys,
  25 `wrex_widget_*` strings, and the `homepage-wrexham-widget` Nimbus feature. The unrelated awesomebar
  sports suggestions are retained.
- The 27 English strings this baseline adds are translated in `values-zh-rCN`, which has no missing and no
  duplicate name against `values/strings.xml`.
- The version is `161.0` and the upstream arm64-v8a `versionCode` is `2016197106`.

#### Upstream changes (user-visible)

- Extension updates that change permissions are surfaced as "Review update" / "Review settings to update",
  and removing an extension asks for confirmation.
- AI controls gain a "Listen to page" switch.
- The homepage search bar can be placed in the middle or at the top, and links can open in the YouTube app.
- Account settings gain a "Sync this device" switch with its explanations.
- Downloads from `data:`/`blob:` URLs show "(data)" instead of a website name.
- The certificate panel gains a "Secure connection" section title, the PDF tools gain an adding-signature
  description, and the reader mode item reads "Reader view, read or listen to page".
- Android Automotive gains a sensitive-data device-lock dialog.

#### Branding and feature reductions

- The launcher, round icon, adaptive icon, and themed icon use the rabbit branding; the new tab and the
  About page show the rabbit plus Fenix wordmark; Fenix Labs, the About page, the home-screen search
  widget, and the Custom Tab "Powered by Fenix" item use Fenix branding; the default-browser prompt shows
  no Mozilla artwork.
- The product name is Fenix throughout the UI and Gecko's built-in brand resources; Firefox, Mozilla, and
  GeckoView names remain where upstream provenance and licensing require them.
- The three shield panel banner states stay text-only and left-aligned instead of drawing upstream's fox
  illustrations; the protected state keeps its purple-to-orange gradient plate.
- Passwords, addresses, credit cards, and personal information stay out of the UI, the Android autofill
  service, and the default sync scope: `BackgroundServices` syncs only history, bookmarks, and tabs, the
  account settings screen restores no passwords/credit-card/address switches, Fenix is not offered as a
  system autofill provider, and the Play Store rating and review prompt entry points stay removed.

#### Tabs and tab groups

- The tabs tray keeps only the grid layout; the browser tab strip keeps the in-place reorder list.
- Expanded groups keep the full feature set: group-scoped multi-select, the selection toolbar and menu
  reusing the all-tabs styling, Back consumed by the group while that toolbar is open, manual dismissal
  collapsing only the group, and an always-visible new-tab action.
- The group bottom sheet has exactly two states, and the storage actions for tabs removed from a group,
  tabs closed from a group, and undo restoring tabs into their group are kept; `TabStorageMiddlewareTest`
  covers them together with the focused-group auto-open, last-ungrouped-tab, and noncontiguous-group-index
  behaviour.
- Tabs opened from a group page stay in that group, with the "open link in tab group" and "open link in
  new tab group" menu items.

#### Localization

- After the merge `values/strings.xml` keeps the fork's 5 local strings (the About revision, the menu banner
  dismiss, the group multi-select remove label, and the two "open link in group" labels) and takes the
  strings 161.0 adds.
- The 20 locale files that still conflicted resolve to the fork's wording, and the remaining locales take
  upstream's translations; `values-zh-rCN` has 0 missing and 0 duplicate names.

#### Release and validation

- Only the `arm64-v8a` APK is published, using the official 161.0 multi-locale GeckoView with the official
  `versionCode 2016197106` and upstream `versionName 161.0`; no local GeckoView was compiled or packaged.
- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`,
  `fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release build pass.
- `fenix:testDebugUnitTest`: 7288 tests, 271 failed, 1806 skipped. Every failure is a recorded Windows environment limitation: 249 megazord/JNA native-library failures, 11 download path separators, 5 directory renames, 4 Robolectric SQLite, and the known `markAsTriggered` and `PackageManager` cases.
- 17 files under `docs/` changed, so the documentation gate was rerun into a new output directory:
  `Failures: 0` with `Known Failures: 30`.
- The 161.0 baseline advances `CLOBBER` to the 2026-11-18 merge day, so one full local Gecko build was
  completed before `fenix:assembleDebug` and the unit tests could run; the release APK still uses the
  pinned official GeckoView package, and no GeckoView was compiled or packaged locally.
- APK: `Fenix-161.0-r1-arm64-v8a-release.apk`, `133109425` bytes, SHA-256:
  `8A2D3E434D1E8DBE4C34AFAD6152B0F25A6B408BB364E557C07CE987366B5925`.

## 160.0.1-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_160_0_1_RELEASE`（`58fed86b1b68`）。本版同步官方 160.0.1 点版本，
`160.0-r6` 的全部内容保持不变。

#### 变更

- 上游增量 560 个文件：tzdata、`gfx`/`gl` 与 WebGL、APZ 输入队列、Selection、媒体解码、neqo HTTP/3
  等修复，远程设置数据刷新，版本戳更新到 160.0.1。
- 采用的上游 Fenix 与组件修复：onboarding 页面缺失时跳过曝光统计、注册 Nimbus 目标上下文 ping、
  `FilePicker` 与 `AppLinks` 异常处理、图标候选比较不再按 URL 提前判定相等。
- 114 个 locale `values-*/strings.xml` 冲突按 fork 内容裁决（上游未新增英文串）；`values-zh-rCN`
  相对 `values/strings.xml` 无缺失、无重复。
- 版本号随基线为 `160.0.1`，上游 arm64-v8a versionCode 为 `2016196674`。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin` 与 arm64-v8a release 构建通过；`assembleDebug`
  因基线自带的 merge-day `CLOBBER` 需要完整本地 Gecko 重建而跳过，release 使用固定官方 GeckoView 包。
- `fenix:testDebugUnitTest`：7043 项，270 失败、1739 跳过。失败全部是已记录的 Windows 环境限制：248 项
  megazord/JNA 原生库缺失、11 项下载路径分隔符、5 项目录重命名、4 项 Robolectric SQLite，以及既有的
  `markAsTriggered` 与 `PackageManager` 两项。
- `docs/` 未改动，文档门禁沿用基线合并结果（`Failures: 0`、`Known Failures: 32`）。
- APK `Fenix-160.0.1-r1-arm64-v8a-release.apk`：`132539952` 字节，SHA-256
  `FC4D60444DA496F0170A8D29784938EB9114AC67CAF092C97FDC7E2EBA1C7A44`。

### English

Official upstream baseline: `FIREFOX-ANDROID_160_0_1_RELEASE` (`58fed86b1b68`). This release follows the
official 160.0.1 point release; everything in `160.0-r6` is unchanged.

#### Changes

- The upstream delta spans 560 files: tzdata, `gfx`/`gl` and WebGL, APZ input queue, Selection, media decoding,
  and neqo HTTP/3 fixes, refreshed remote-settings data, and the version stamps moved to 160.0.1.
- Adopted upstream Fenix and component fixes: skip the onboarding impression when the page is missing, register the
  Nimbus targeting-context ping, `FilePicker` and `AppLinks` exception handling, and icon resources are no longer
  treated as equal early by URL.
- The 114 conflicted locale `values-*/strings.xml` files resolve to the fork's content because the delta adds no
  English string; `values-zh-rCN` has no missing and no duplicate name against `values/strings.xml`.
- The version is `160.0.1` and the upstream arm64-v8a versionCode is `2016196674`.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, and the arm64-v8a release build pass; `assembleDebug` is
  skipped because the baseline merge-day `CLOBBER` needs a full local Gecko rebuild, and the release uses the pinned
  official GeckoView package.
- `fenix:testDebugUnitTest`: 7043 tests, 270 failed, 1739 skipped. Every failure is a recorded Windows environment
  limitation: 248 megazord/JNA native-library failures, 11 download path separators, 5 directory renames, 4
  Robolectric SQLite, and the known `markAsTriggered` and `PackageManager` cases.
- No file under `docs/` changed, so the documentation gate keeps the baseline merge result (`Failures: 0`,
  `Known Failures: 32`).
- APK `Fenix-160.0.1-r1-arm64-v8a-release.apk`: `132539952` bytes, SHA-256
  `FC4D60444DA496F0170A8D29784938EB9114AC67CAF092C97FDC7E2EBA1C7A44`.

## 160.0-r6

### 中文

官方上游基线：`FIREFOX-ANDROID_160_0_RELEASE`。本版移除列表式标签页布局与「标签页布局」设置，
`160.0-r5` 的其余内容不变。

#### 变更

- 标签页托盘只保留卡片（网格）布局：删除列表布局的整条渲染路径（列表拖拽、列表行样式、列表引导卡、
  列表预览与相关测试），`TabLayout` 固定渲染 `TabGrid`，不再接收 `displayTabsInGrid`。
- 删除「标签页布局」（列表 / 网格）设置项及其偏好；`Settings` 初始化时把遗留的 `pref_key_tab_view_grid`
  强制写成 `true`，原先选择列表的安装升级后直接是卡片布局，不会因残留取值出错。
- 标签页托盘的配置与状态同步收窄（`TabsTrayConfig`、`TabGroupFlowState` 不再携带布局选项），标签页组流程、
  私密标签页、预览与测试调用点一并更新。
- 「拖动标签页覆盖到另一个标签页或组以成组」原本只存在于列表布局，随列表移除；分组仍可通过长按多选完成。
- 浏览器工具栏下方的标签页条仍使用原地重排列表，其拖拽逻辑与其测试保持不变。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:compileDebugAndroidTestKotlin` 与 arm64-v8a release 构建通过；`org.mozilla.fenix.tabstray.*`、
  `org.mozilla.fenix.tabgroups.*` 与 `org.mozilla.fenix.browser.tabstrip.*` 通过。
- `fenix:testDebugUnitTest`：7041 项，271 失败、1737 跳过。失败全部是已记录的 Windows 环境限制：248 项
  megazord/JNA 原生库缺失、11 项下载路径顺序、5 项目录重命名、4 项 Robolectric SQLite，其余 3 项为既有的
  `markAsTriggered`、`getHashedIdentifier` 与 `PackageManager` 限制；数量减少来自被删除的列表布局测试。
- `docs/` 未改动，文档门禁沿用基线合并结果（`Failures: 0`、`Known Failures: 32`）。
- APK `Fenix-160.0-r6-arm64-v8a-release.apk`：`132531760` 字节，SHA-256
  `37A791E8A8D65BD91C53F2F8463E772DE135F3BFBB9ED863DB010C202518A1FB`。

### English

Official upstream baseline: `FIREFOX-ANDROID_160_0_RELEASE`. This release removes the list layout and the
"Tab layout" setting; everything else is `160.0-r5`.

#### Changes

- The tabs tray keeps only the grid layout: the whole list rendering path (list drag, list row styling, the list
  onboarding card, the list previews and their tests) is deleted, `TabLayout` always renders `TabGrid`, and it no
  longer takes `displayTabsInGrid`.
- The "Tab layout" (list/grid) setting and its preference are removed; `Settings` forces the retired
  `pref_key_tab_view_grid` to `true` when it is constructed, so an installation that had chosen the list starts on
  the grid and a stale value cannot cause the old layout to come back.
- The tabs tray configuration and state no longer carry the layout choice (`TabsTrayConfig`, `TabGroupFlowState`),
  and the tab group flow, private tabs, previews and tests are updated.
- "Drag a tab over another tab or a group to group it" only existed in the list layout and goes away with it;
  groups can still be formed from the multi-select toolbar.
- The browser tab strip keeps the in-place reorder list, its drag behaviour and its tests.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`,
  `fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release build pass; `org.mozilla.fenix.tabstray.*`,
  `org.mozilla.fenix.tabgroups.*`, and `org.mozilla.fenix.browser.tabstrip.*` pass.
- `fenix:testDebugUnitTest`: 7041 tests, 271 failed, 1737 skipped. Every failure is a recorded Windows environment
  limitation: 248 megazord/JNA native-library failures, 11 download path ordering, 5 directory renames, 4
  Robolectric SQLite, and the 3 known `markAsTriggered`, `getHashedIdentifier`, and `PackageManager` cases. The
  smaller count comes from the deleted list-layout tests.
- No file under `docs/` changed, so the documentation gate keeps the baseline merge result
  (`Failures: 0`, `Known Failures: 32`).
- APK `Fenix-160.0-r6-arm64-v8a-release.apk`: `132531760` bytes, SHA-256
  `37A791E8A8D65BD91C53F2F8463E772DE135F3BFBB9ED863DB010C202518A1FB`.

## 160.0-r5

### 中文

官方上游基线：`FIREFOX-ANDROID_160_0_RELEASE`。本版让列表布局改用与标签页组相同的原地重排，`160.0-r4`
的其余内容不变。

#### 修复

- 列表布局此前在启用拖放时（debug 构建始终启用）会切到 android-components 的可拖放列表；该实现平移列表项来移动
  卡片，位置取决于该项的槽位，快速拖拽让列表在卡片下方滚动时卡片就会偏离手指。标签页组从不启用拖放，一直走原地
  重排的列表，因此组内拖拽没有这个问题。
- 现在所有列表式标签页都使用与标签页组相同的原地重排列表，卡片在列表上方单独绘制，偏移只由手势决定，滚动、重排
  与布局偏移都影响不到它；被拖拽的选项卡保留为隐藏占位，重排与落点逻辑不变。
- 代价：列表布局不再提供「拖动标签页覆盖到另一个标签页或组上以成组」，该手势只保留在网格布局；分组仍可通过长按
  多选完成。
- 原地重排列表现在也会上报「群组引导卡已展示」，此前只有可拖放列表会。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:compileDebugAndroidTestKotlin` 与 arm64-v8a release 构建通过；`org.mozilla.fenix.tabstray.*`、
  `org.mozilla.fenix.browser.tabstrip.*` 与 `org.mozilla.fenix.tabgroups.*` 通过。
- `fenix:testDebugUnitTest`：7050 项，271 失败、1739 跳过。失败全部是已记录的 Windows 环境限制：248 项
  megazord/JNA 原生库缺失、11 项下载路径顺序、5 项目录重命名、4 项 Robolectric SQLite，其余 3 项为既有的
  `markAsTriggered`、`getHashedIdentifier` 与 `PackageManager` 限制。
- `docs/` 未改动，文档门禁沿用基线合并结果（`Failures: 0`、`Known Failures: 32`）。
- APK `Fenix-160.0-r5-arm64-v8a-release.apk`：`132560432` 字节，SHA-256
  `862B3146FDCE0C470D266D50E98E54BAE32A5516F87A9460A427FB55652D473D`。

### English

Official upstream baseline: `FIREFOX-ANDROID_160_0_RELEASE`. This release moves the list layout onto the same
in-place reorder as the tab group; everything else is `160.0-r4`.

#### Fix

- With drag and drop enabled - always true on debug builds - the list layout used the draggable list from
  android-components. It moves the card by translating the list item, so the position depends on the item's slot
  and drifts when a fast drag scrolls the list under the card. The tab group never enables drag and drop, keeps the
  in-place reorder list, and does not drift.
- Every list layout now uses the group's in-place reorder list: the card is drawn above the list at an offset taken
  from the gesture alone, so scrolling, reorders and layout offsets cannot move it; the dragged tab stays as a
  hidden placeholder and reordering and the drop target work as before.
- Cost: the list layout no longer offers "drag a tab over another tab or a group to group it". That gesture stays in
  the grid layout; groups can still be formed from the multi-select toolbar.
- The in-place reorder list also reports the tab group onboarding card as shown; only the draggable list did.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`,
  `fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release build pass; `org.mozilla.fenix.tabstray.*`,
  `org.mozilla.fenix.browser.tabstrip.*`, and `org.mozilla.fenix.tabgroups.*` pass.
- `fenix:testDebugUnitTest`: 7050 tests, 271 failed, 1739 skipped. Every failure is a recorded Windows
  environment limitation: 248 megazord/JNA native-library failures, 11 download path ordering, 5 directory renames,
  4 Robolectric SQLite, and the 3 known `markAsTriggered`, `getHashedIdentifier`, and `PackageManager` cases.
- No file under `docs/` changed, so the documentation gate keeps the baseline merge result
  (`Failures: 0`, `Known Failures: 32`).
- APK `Fenix-160.0-r5-arm64-v8a-release.apk`: `132560432` bytes, SHA-256
  `862B3146FDCE0C470D266D50E98E54BAE32A5516F87A9460A427FB55652D473D`.

## 160.0-r4

### 中文

官方上游基线：`FIREFOX-ANDROID_160_0_RELEASE`。本版把列表布局的拖拽卡片改为在手指处单独绘制，`160.0-r3`
的其余内容不变。

#### 修复

- 列表布局原先平移被拖拽的列表项：卡片位置 = 该项的槽位 + 由槽位算出的修正量。滚动、实时重排、布局偏移都会
  改变槽位，修正量慢一帧卡片就离开手指一行；快速拖到顶部让列表快速滚动时最明显。
- 现在卡片不再属于列表，而在列表上方单独绘制，偏移只由手势决定（按下时的槽位 + 手指累计位移），与槽位、
  滚动、重排无关。
- 被拖拽的选项卡仍留在列表里作为隐藏占位（保留槽位、不绘制、不进入无障碍树），重排与落点逻辑不变；松手时
  浮动卡片消失，列表项按原有回弹动画回到槽位。
- 拖拽手势检测器移到同时容纳列表与卡片的容器，卡片不会挡住手势；卡片不可交互（不响应点击与滑动，不会取消
  拖拽）。
- `moved` 在整个手势期间保持置位：此前选项卡离开布局时会被清零，导致每次重新进入布局都重启卡片。
- `ReorderableListTest` 新增用例覆盖「按住未移动无卡片、移动后卡片只跟手势、松手清空」；`TabLayoutTest`
  覆盖列表布局的空闲渲染。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:compileDebugAndroidTestKotlin` 与 arm64-v8a release 构建通过；`org.mozilla.fenix.tabstray.*`
  与 `org.mozilla.fenix.browser.tabstrip.*` 通过。
- `fenix:testDebugUnitTest`：7050 项，271 失败、1739 跳过。失败全部是已记录的 Windows 环境限制：248 项
  megazord/JNA 原生库缺失、11 项下载路径顺序、5 项目录重命名、4 项 Robolectric SQLite，其余 3 项为既有的
  `markAsTriggered`、`getHashedIdentifier` 与 `PackageManager` 限制。
- `docs/` 未改动，文档门禁沿用基线合并结果（`Failures: 0`、`Known Failures: 32`）。
- APK `Fenix-160.0-r4-arm64-v8a-release.apk`：`132572720` 字节，SHA-256
  `893C26B883DBF099E5780818AAEACBEBCF601038F5F25640C7475E0A9E1BE8F5`。

### English

Official upstream baseline: `FIREFOX-ANDROID_160_0_RELEASE`. This release draws the list-layout drag card at the
pointer instead of translating the list item; everything else is `160.0-r3`.

#### Fix

- The list used to translate the dragged list item: the card sat at the item's slot plus a correction computed
  from that slot. Scrolling, live reorders and layout offsets all changed the slot, and a correction that lagged
  one frame put the card a row away from the finger, worst when a fast drag to the top edge made the list scroll
  quickly.
- The card no longer belongs to the list. It is drawn above it at an offset taken from the gesture alone (the
  slot at the touch point plus the accumulated pointer movement), independent of the slot, the scroll and the
  reorders.
- The dragged tab stays in the list as a hidden placeholder (it keeps the slot, does not draw and stays out of the
  accessibility tree), so reordering and the drop target work as before; on release the floating card disappears
  and the item animates back to its slot.
- The drag detector moved to the container that holds both the list and the card, so the card cannot starve it of
  pointer events; the card is non-interactive (no clicks, no swipes, so it cannot cancel the drag).
- `moved` now stays set for the whole gesture. It used to be cleared when the tab left the layout, which
  restarted the card every time the tab re-entered.
- `ReorderableListTest` covers "no card while held, a card that follows only the pointer, cleared on release";
  `TabLayoutTest` covers the idle list rendering.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`,
  `fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release build pass;
  `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.browser.tabstrip.*` pass.
- `fenix:testDebugUnitTest`: 7050 tests, 271 failed, 1739 skipped. Every failure is a recorded Windows
  environment limitation: 248 megazord/JNA native-library failures, 11 download path ordering, 5 directory
  renames, 4 Robolectric SQLite, and the 3 known `markAsTriggered`, `getHashedIdentifier`, and
  `PackageManager` cases.
- No file under `docs/` changed, so the documentation gate keeps the baseline merge result
  (`Failures: 0`, `Known Failures: 32`).
- APK `Fenix-160.0-r4-arm64-v8a-release.apk`: `132572720` bytes, SHA-256
  `893C26B883DBF099E5780818AAEACBEBCF601038F5F25640C7475E0A9E1BE8F5`.

## 160.0-r3

### 中文

官方上游基线：`FIREFOX-ANDROID_160_0_RELEASE`。本版补齐列表布局拖拽在「拖出视口」后的槽位读取，`160.0-r2`
的其余内容不变。

#### 修复

- 列表布局的平移量等于「起始槽位 + 手指累计位移 − 当前槽位」。旧实现把 `onGloballyPositioned` 回调里读到
  的位置缓存成槽位；该回调在布局之后派发，滚动或实时重排改变槽位的那一帧里缓存仍是上一帧的值，item 拖出
  视口后更是直接沿用旧数值。卡片因此偏一行（80 px），下一次拖拽事件才纠正；标签页多、快速拖到顶部让列表
  快速滚动时最明显。
- 现在平移量在 `graphicsLayer` 块内、绘制该帧时读取：item 仍在布局中时槽位取 `visibleItemsInfo`；已离开
  视口（被 pin 住、仍按原槽位绘制）时直接用它自己的 `LayoutCoordinates` 查 `localPositionOf`，与回调的
  派发时机无关。
- `ReorderableListTest` 固定两条取值路径（过期坐标不得覆盖布局槽位；离开视口后按绘制帧查询实时坐标，
  两种情况沿用旧值都会偏 80 px）；`ReorderableListDragTest` 覆盖「item 离开布局后列表在卡片下方继续
  滚动、卡片仍停在手指」。
- 顺带修正 160.0 合并遗留的 import 顺序，`spotlessKotlinCheck` 恢复通过。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:compileDebugAndroidTestKotlin` 与 arm64-v8a release 构建通过；`org.mozilla.fenix.tabstray.*`
  与 `org.mozilla.fenix.browser.tabstrip.*` 通过。
- `fenix:testDebugUnitTest`：7046 项，271 失败、1739 跳过。失败全部是已记录的 Windows 环境限制：248 项
  megazord/JNA 原生库缺失、11 项下载路径顺序、5 项目录重命名、4 项 Robolectric SQLite，其余 3 项为既有的
  `markAsTriggered`、`getHashedIdentifier` 与 `PackageManager` 限制。
- `docs/` 未改动，文档门禁沿用基线合并结果（`Failures: 0`、`Known Failures: 32`）。
- APK `Fenix-160.0-r3-arm64-v8a-release.apk`：`132572720` 字节，SHA-256
  `EA697BC63AFAE7D2458ADFB946CE69DEA72EA2B8D4060E3AF64FB4142FC8E603`。

### English

Official upstream baseline: `FIREFOX-ANDROID_160_0_RELEASE`. This release completes the slot lookup for the
list-layout drag once the tab leaves the viewport; everything else is `160.0-r2`.

#### Fix

- The list translation is "start slot + drag distance - current slot". The old implementation captured the
  position reported by `onGloballyPositioned` as the slot; that callback is dispatched after the layout, so
  in the frame that a scroll or a live reorder changes the slot the capture is still the previous one, and
  once the item leaves the viewport the old number is reused outright. The card is drawn one row (80 px)
  away from the pointer until a later drag event corrects it, most visibly with long tab lists when a fast
  drag to the top edge makes the list scroll quickly.
- The translation is now read inside the `graphicsLayer` block when the frame is drawn: the slot comes from
  `visibleItemsInfo` while the item is laid out, and from the item's own `LayoutCoordinates` through
  `localPositionOf` once it has left the viewport (pinned, still drawn at its slot), independent of when the
  callback runs.
- `ReorderableListTest` pins both sources (stale coordinates must not override the layout slot, and an item
  outside the viewport must be queried when the frame is drawn; reusing the old value is 80 px off in both
  cases); `ReorderableListDragTest` covers a pinned tab that the list scrolls under a stationary card.
- Also fixes the import order left by the 160.0 update, so `spotlessKotlinCheck` passes again.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`,
  `fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release build pass;
  `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.browser.tabstrip.*` pass.
- `fenix:testDebugUnitTest`: 7046 tests, 271 failed, 1739 skipped. Every failure is a recorded Windows
  environment limitation: 248 megazord/JNA native-library failures, 11 download path ordering, 5 directory
  renames, 4 Robolectric SQLite, and the 3 known `markAsTriggered`, `getHashedIdentifier`, and
  `PackageManager` cases.
- No file under `docs/` changed, so the documentation gate keeps the baseline merge result
  (`Failures: 0`, `Known Failures: 32`).
- APK `Fenix-160.0-r3-arm64-v8a-release.apk`: `132572720` bytes, SHA-256
  `EA697BC63AFAE7D2458ADFB946CE69DEA72EA2B8D4060E3AF64FB4142FC8E603`.

## 160.0-r2

### 中文

官方上游基线：`FIREFOX-ANDROID_160_0_RELEASE`。本版只修复列表布局下的标签页拖拽定位，`160.0-r1`
的其余内容不变。

#### 修复

- 列表布局（发布渠道禁用拖放，因此走旧版 `ReorderableDragItemContainer`）原先优先用
  `onGloballyPositioned` 缓存的位置计算槽位，只有缓存缺失时才查布局。该回调在布局之后派发，滚动或实时
  重排改变槽位的那一帧里缓存仍是上一帧的槽位：卡片被画在离手指一行（80 px）的位置，下一次拖拽事件才
  纠正；标签页多、需要长距离滚动时最明显。
- 改为与网格、可交互列表一致：item 仍在布局中时直接读 `visibleItemsInfo` 的槽位，缓存坐标只在 item
  已离开视口时兜底——此时 `visibleItemsInfo` 不再报告它，而它仍按原槽位继续绘制。
- `ReorderableListTest` 新增两个用例固定该优先级：过期坐标不得覆盖布局槽位（修复前偏差一个槽位
  80 px），pin 住的 item 仍回退到坐标。
- 顺带修正 160.0 合并遗留的 import 顺序，`spotlessKotlinCheck` 恢复通过。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:compileDebugAndroidTestKotlin` 与 arm64-v8a release 构建通过；`org.mozilla.fenix.tabstray.*`
  与 `org.mozilla.fenix.browser.tabstrip.*` 通过。
- `fenix:testDebugUnitTest`：7045 项，271 失败、1739 跳过。失败全部是已记录的 Windows 环境限制：248 项
  megazord/JNA 原生库缺失、11 项下载路径顺序、5 项目录重命名、4 项 Robolectric SQLite，其余 3 项为既有的
  `markAsTriggered`、`getHashedIdentifier` 与 `PackageManager` 限制。
- `docs/` 未改动，文档门禁沿用基线合并结果（`Failures: 0`、`Known Failures: 32`）。
- APK `Fenix-160.0-r2-arm64-v8a-release.apk`：`132568624` 字节，SHA-256
  `EB11C5F39DCC9B9FEB420BDA92A55DFADF69B91B9F869EC07D83B074944BF4B4`。

### English

Official upstream baseline: `FIREFOX-ANDROID_160_0_RELEASE`. This release only fixes tab drag positioning in
the list layout; everything else is `160.0-r1`.

#### Fix

- The list layout (the release channel disables drag and drop, so it uses the legacy
  `ReorderableDragItemContainer`) preferred the position cached by `onGloballyPositioned` for the slot and
  only consulted the layout when the cache was missing. That callback is dispatched after the layout, so in
  the frame that a scroll or a live reorder changes the slot the cache still holds the previous one: the
  card is drawn one row (80 px) away from the pointer until the next drag event corrects it, which is most
  visible with long tab lists.
- It now reads the slot from `visibleItemsInfo` while the item is laid out, like the grid and the
  interactable list, and keeps the cached coordinates only for an item that has left the viewport, where the
  layout stops reporting it while the item keeps drawing at its slot.
- `ReorderableListTest` pins that precedence: stale coordinates no longer override the layout slot (80 px,
  one row, before the fix), and a pinned item still falls back to the coordinates.
- Also fixes the import order left by the 160.0 update, so `spotlessKotlinCheck` passes again.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`,
  `fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release build pass;
  `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.browser.tabstrip.*` pass.
- `fenix:testDebugUnitTest`: 7045 tests, 271 failed, 1739 skipped. Every failure is a recorded Windows
  environment limitation: 248 megazord/JNA native-library failures, 11 download path ordering, 5 directory
  renames, 4 Robolectric SQLite, and the 3 known `markAsTriggered`, `getHashedIdentifier`, and
  `PackageManager` cases.
- No file under `docs/` changed, so the documentation gate keeps the baseline merge result
  (`Failures: 0`, `Known Failures: 32`).
- APK `Fenix-160.0-r2-arm64-v8a-release.apk`: `132568624` bytes, SHA-256
  `EB11C5F39DCC9B9FEB420BDA92A55DFADF69B91B9F869EC07D83B074944BF4B4`.

## 160.0-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_160_0_RELEASE`（`2887d9de1f69`，上游增量 13018 个文件、809062 行新增、
507862 行删除）。本版把 fork 的全部既有改动重放到该基线之上。

#### 合并

- `git apply --3way` 原子性拒绝该增量，改用 `git merge-tree --write-tree`（合并基为 159.0.1 标签）生成
  合并树，合并提交的第二父为 160.0 标签；候选相对 fenix 父提交改动 13013 个文件。
- 60 个冲突路径里多数不是内容冲突：fork 的 `values/strings.xml` 与 42 个 locale 文件是 CRLF，上游是 LF，
  git 因而把每一行都当成双方改动（英文文件忽略空白只有 11 增 51 删，原始差异却是 8444 行）。按行尾归一化
  后重新三方合并，只剩 30 个真实冲突，其中 5 个是二进制图；写回时逐个恢复该文件已提交的行尾风格，否则
  整个文件都会被改写。
- 上游把标签页拖拽 UI 移进 android-components 的 `components/compose/draggable`（含 `ItemInteractionHandler`、
  `ItemInteractionState`、`Elevation` 与项动画）。fork 的拖拽平移量修复随之落到 `InteractableList.kt`：
  `resetImmediately`、`resetForItemChange`、`computeItemOffset` 的布局偏移缓存，以及 `resetState` 中
  `previousKeyOfDraggedItem` 的清理；上游删掉了 `ListInteractionState.itemSize`，改用 `draggedItem.size`。
- 项动画迁到 `DraggableItemAnimations.kt`，fork 策略在新文件上重新落实：列表项与网格项动画均无条件
  `fadeOutSpec = null`，被移除的项立即离开布局，不留脱离布局的残影。
- `TabGroupMiddleware` 保留 fork 的 `tabGroupLinkUseCases` 与 `isTabGroupingEnabled`，并接受上游的
  `scope = applicationScope`；`ExpandedTabGroup` 改从新包导入交互处理器，snackbar 导入保留。
- 搜索小组件改写为 Glance；fork 的 `setIcon` 继续把 `ic_launcher_rabbit_foreground` 画进小组件，不恢复
  图标选择器的仓库路径。
- 自动填充服务注册、密码菜单提供者及其测试、`beta`/`release` 的 `AndroidManifest.xml`、四个小组件兔子
  图片继续保持 fork 状态；`FenixMenuItem.Passwords` 仍映射到 `EmptyMenuItemProvider`。
- 依赖拖拽包的测试改用新包名；`InteractableListDragTest` 随被测类迁入 android-components 模块，在该模块
  通过，覆盖“拖拽项离开视口后仍按最后布局偏移绘制”的回归。
- 上游删除了 onboarding 的“通知权限”页面类型，`MarketingPageRemovalSupportTest` 改用仍然存在的页面类型。

#### 上游改动（用户可见）

- 主菜单新增长按弹出“自定义菜单”。
- 搜索小组件改为 Glance 实现：新增私有搜索按钮、紧凑搜索栏与含 Lens 的变体，并在小组件选择器中显示说明。
- 标签页组条新增“展开以全屏显示标签页”按钮。
- 历史与最近关闭页面新增选中勾选标记的无障碍描述。
- 新增 Collections 到标签页组的迁移卡。
- 移除 onboarding 的“添加搜索小组件”“通知权限”“工具栏位置与主题选择”页面及对应字符串。
- 设置页新增 AI controls 入口，版本戳更新到 160.0。

#### 品牌与功能精简

- 正式版 launcher、圆形图标、adaptive icon 与主题图标使用兔子品牌；新标签页左上角与关于页显示
  「兔子 + Fenix」wordmark；Fenix Labs、关于页、主屏搜索小组件与 Custom Tab 的 “Powered by Fenix”
  菜单项使用 Fenix 品牌；默认浏览器提示不显示 Mozilla 美术资源。
- 界面与 Gecko 内置品牌资源中的产品名统一为 Fenix；上游来源与许可说明中必要的 Firefox、Mozilla、
  GeckoView 名称保留。
- 盾牌面板三种横幅状态仍为纯文本左对齐，不渲染上游狐狸插图；已防护状态的紫→橙渐变底板保留。
- 密码、地址、信用卡与个人信息管理仍从 UI、Android 自动填充服务与默认同步数据范围中移除：
  `BackgroundServices` 只同步历史、书签与标签页，账号设置页不恢复密码/信用卡/地址复选框；系统自动
  填充提供方列表中仍不提供 Fenix，Play 商店评分与评论提示入口仍未恢复。

#### 标签页与标签页组

- 展开群组保留完整功能集：群组作用域多选、复用全部标签页样式的选择工具栏与二级菜单、选择期间的系统
  返回键消费、手动收起只折叠群组，以及始终可见的新建标签页动作。
- 群组底部弹窗只有全高与收起两种状态：`BottomSheetSceneStrategy.tabGroupSheet` 固定
  `skipPartiallyExpanded = true`，系统返回键由群组自身处理。
- 群组内标签页的移出群组、关闭后清空群组、撤销恢复到原群组三条存储动作由 `TabStorageMiddleware` 处理；
  显示项集合变化时无条件重置交互状态；拖拽越过 touch slop 后置 `moved`。
- 群组页面产生的新标签默认留在当前群组，并提供「在标签页群组内打开」与「新建标签页组打开」长按菜单项；
  URL 与搜索建议点击使用当前 `searchState.sourceTabId`。

#### 本地化

- `values/strings.xml` 在行尾归一化后无冲突合并：保留 fork 的 5 条新增（`about_fenix_revision`、
  `browser_menu_default_banner_dismiss_promotion`、多选“移出群组”、两条“在标签页组中打开”），保留删除
  未使用的图标变体，并接受上游新增字符串。
- `values-zh-rCN` 为上游新增的 26 条字符串补全简体中文，位置紧随同类条目；相对 `values/strings.xml`
  0 缺失、无重复。
- 其余 14 个冲突 locale 按“同名条目保留 fork 措辞、上游新增条目补入”解决；其他语言沿用上游部分翻译集合，
  逐条英文回退属预期行为。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 160.0 多语言 GeckoView，沿用官方 `versionCode 2016194410` 与上游
  `versionName 160.0`；未进行本地 GeckoView 编译或打包。
- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:compileDebugAndroidTestKotlin` 与 arm64-v8a release 构建通过；`components:compose-draggable` 模块
  测试（含迁入的 `InteractableListDragTest`）通过。
- `fenix:testDebugUnitTest`：7043 项，271 失败、1739 跳过。失败全部是已记录的 Windows 环境限制：248 项
  megazord/JNA 原生库缺失、11 项下载路径顺序、5 项目录重命名、4 项 Robolectric SQLite，其余 3 项为既有的
  `markAsTriggered`、`getHashedIdentifier` 与 `PackageManager` 限制。本版另修正了两个测试适配问题
  （`MenuItemProvidersFactoryTest` 的密码菜单项、`FenixOnboardingTest` 对真实 `SharedPreferences` 的桩），
  定向验证通过。
- 文档门禁 `mach doc docs --no-serve --no-open --outdir artifacts/docs-full-20261110-215727`：
  `Failures: 0`、`Known Failures: 32`，未新增允许列表条目。
- `160.0` 基线把 `CLOBBER` 推进到 2026-11-04 合并日，`fenix:assembleDebug` 需要重编本地 Gecko，故按既有
  约定未运行；发布构建使用固定官方 GeckoView 包。
- APK：`Fenix-160.0-r1-arm64-v8a-release.apk`，大小 `132568624` 字节，SHA-256：`388333DCBAB926B532C81847E28FF9D689EA0F55176C74A5AFFD38F4F5AE74EE`。
- 对应完整源码：[fenix-160.0-r1](https://github.com/aenerv7/fenix/tree/fenix-160.0-r1)。Fenix 是非官方
  独立修改版，不受 Mozilla 赞助或背书；保留 MPL 2.0 与第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 只保留在本地用于校验与重签名，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需
  Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_160_0_RELEASE` (`2887d9de1f69`, upstream delta: 13018
files, 809062 insertions, 507862 deletions). This release replays the fork's whole change set onto that
baseline.

#### Merge

- `git apply --3way` rejected the delta atomically, so the tree came from `git merge-tree --write-tree`
  with the 159.0.1 tag as the merge base; the merge commit's second parent is the 160.0 tag. The
  candidate changes 13013 files against its Fenix parent.
- Most of the 60 conflicted paths are not content conflicts: the fork's `values/strings.xml` and 42
  locale files use CRLF while upstream's use LF, so git treats every line as changed on both sides (the
  English file is 11 insertions and 51 deletions whitespace-insensitively but 8444 changed lines raw).
  Merging line-ending-normalized copies leaves 30 real conflicts, five of them binary artwork. Each
  result is converted back to the file's committed line-ending style; otherwise the whole file is
  rewritten.
- Upstream moved the draggable tab UI into android-components' `components/compose/draggable`
  (`ItemInteractionHandler`, `ItemInteractionState`, `Elevation`, and the item animations). The fork's
  drag-offset fix therefore moves into `InteractableList.kt`: `resetImmediately`, `resetForItemChange`,
  the `computeItemOffset` layout-offset cache, and the `resetState` cleanup of `previousKeyOfDraggedItem`.
  Upstream dropped `ListInteractionState.itemSize`, so the merged code uses `draggedItem.size`.
- The item animations moved to `DraggableItemAnimations.kt`, where the fork policy is reapplied: both the
  list and the grid animation pass `fadeOutSpec = null` unconditionally, so a removed item leaves the
  layout instead of fading out detached from it.
- `TabGroupMiddleware` keeps the fork's `tabGroupLinkUseCases` and `isTabGroupingEnabled` and gains
  upstream's `scope = applicationScope`; `ExpandedTabGroup` imports the interaction handlers from the new
  package and keeps its snackbar import.
- The search widget is now a Glance implementation; the fork's `setIcon` keeps drawing
  `ic_launcher_rabbit_foreground` and does not restore the icon-picker repository path.
- The autofill service registration, the passwords menu provider and its test, the `beta` and `release`
  `AndroidManifest.xml` files, and the four rabbit widget images keep the fork's state;
  `FenixMenuItem.Passwords` still maps to `EmptyMenuItemProvider`.
- Tests that used the draggable package now use the new one; `InteractableListDragTest` moves into the
  android-components module with the class it covers and passes there, keeping the regression case for a
  dragged item that leaves the viewport.
- Upstream removed the onboarding notification-permission page type, so
  `MarketingPageRemovalSupportTest` uses a page type that still exists.

#### Upstream changes (user-visible)

- Long-pressing the main menu opens "Customize menu".
- The search widget is a Glance implementation with a private-search button, a compact search bar, and a
  Lens variant, each described in the widget picker.
- The tab group strip gains an "expand to show tabs in full screen" button.
- History and recently closed tabs gain a selection check-mark description.
- A Collections to tab groups migration card is added.
- The onboarding add-search-widget, notification-permission, and toolbar/theme selection pages and their
  strings are gone.
- Settings gains an AI controls entry, and the version stamp is 160.0.

#### Branding and feature reductions

- The launcher, round icon, adaptive icon, and themed icon use the rabbit branding; the new tab and the
  About page show the rabbit plus Fenix wordmark; Fenix Labs, the About page, the home-screen search
  widget, and the Custom Tab "Powered by Fenix" item use Fenix branding; the default-browser prompt shows
  no Mozilla artwork.
- The product name is Fenix throughout the UI and Gecko's built-in brand resources; Firefox, Mozilla, and
  GeckoView names remain where upstream provenance and licensing require them.
- The three shield panel banner states stay text-only and left-aligned instead of drawing upstream's fox
  illustrations; the protected state keeps its purple-to-orange gradient plate.
- Passwords, addresses, credit cards, and personal information stay out of the UI, the Android autofill
  service, and the default sync scope: `BackgroundServices` syncs only history, bookmarks, and tabs, the
  account settings screen restores no passwords/credit-card/address switches, Fenix is not offered as a
  system autofill provider, and the Play Store rating and review prompt entry points stay removed.

#### Tabs and tab groups

- Expanded groups keep the full feature set: group-scoped multi-select, the selection toolbar and menu
  reusing the all-tabs styling, Back consumed by the group while that toolbar is open, manual dismissal
  collapsing only the group, and an always-visible new-tab action.
- The group bottom sheet has exactly two states: `BottomSheetSceneStrategy.tabGroupSheet` fixes
  `skipPartiallyExpanded = true`, and system Back is handled by the group.
- `TabStorageMiddleware` keeps the storage actions for tabs removed from a group, tabs closed from a
  group, and undo restoring tabs into their group; any change to the displayed items resets the
  interaction state, and a drag past touch slop sets `moved`.
- Tabs opened from a group page stay in that group, with the "open link in tab group" and "open link in
  new tab group" menu items; URL and search suggestion clicks use the current `searchState.sourceTabId`.

#### Localization

- `values/strings.xml` merged without conflicts once line endings were normalized: it keeps the fork's
  five additions (`about_fenix_revision`, `browser_menu_default_banner_dismiss_promotion`, the multiselect
  remove-from-group label, and the two open-link-in-group labels), keeps the unused icon variants
  removed, and takes upstream's new strings.
- `values-zh-rCN` gains Simplified Chinese for the 26 strings this baseline adds, next to their siblings;
  it has no missing name against `values/strings.xml` and no duplicate.
- The other 14 conflicted locales keep the fork's wording for names both sides translate and take
  upstream's translation for the new names it carries; the remaining locales stay on upstream's partial
  translation set, where per-string English fallback is expected.

#### Release and validation

- Only the `arm64-v8a` APK is published, using the official 160.0 multi-locale GeckoView with the
  official `versionCode 2016194410` and upstream `versionName 160.0`; no local GeckoView was compiled or
  packaged.
- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`,
  `fenix:compileDebugAndroidTestKotlin`, and the arm64-v8a release build pass; the
  `components:compose-draggable` module tests, including the moved `InteractableListDragTest`, pass.
- `fenix:testDebugUnitTest`: 7043 tests, 271 failed, 1739 skipped. Every failure is a recorded Windows
  environment limitation: 248 megazord/JNA native-library failures, 11 download path ordering, 5
  directory renames, 4 Robolectric SQLite, and the 3 known `markAsTriggered`, `getHashedIdentifier`, and
  `PackageManager` cases. This release also fixes two test-adaptation problems
  (`MenuItemProvidersFactoryTest`'s passwords item and `FenixOnboardingTest`'s stub over a real
  `SharedPreferences`), each verified on its own.
- The documentation gate `mach doc docs --no-serve --no-open --outdir
  artifacts/docs-full-20261110-215727` reports `Failures: 0` with `Known Failures: 32`; no allowlist
  entry was added.
- The 160.0 baseline advances `CLOBBER` to the 2026-11-04 merge day, so `fenix:assembleDebug` would need
  a full local Gecko rebuild and is not run, following the established convention; the release build uses
  the pinned official GeckoView package.
- APK: `Fenix-160.0-r1-arm64-v8a-release.apk`, `132568624` bytes, SHA-256:
  `388333DCBAB926B532C81847E28FF9D689EA0F55176C74A5AFFD38F4F5AE74EE`.
- Full source: [fenix-160.0-r1](https://github.com/aenerv7/fenix/tree/fenix-160.0-r1). Fenix is an
  unofficial, independently maintained modification, not sponsored or endorsed by Mozilla; MPL 2.0 and
  third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- The `.idsig` stays local for verification and re-signing and is not a GitHub Release asset; the Windows
  Glean native-library limitation still needs Linux or CI coverage.

## 159.0.1-r2

### 中文

官方上游基线：`FIREFOX-ANDROID_159_0_1_RELEASE`。本版只修复列表布局下的标签页拖拽定位，`159.0.1-r1`
的其余内容不变。

#### 修复

- 发布渠道禁用拖放，列表布局因此走旧版 `ReorderableDragItemContainer`；它是四个拖拽容器里唯一在组合期
  计算拖拽平移量的，网格与可交互列表都在 `graphicsLayer` 块内、绘制时读取。
- 一次会触发实时重排的拖拽事件会在同一帧内把标签页换到另一个槽位，组合期取到的槽位因此描述上一帧布局，
  卡片被画在离手指一个槽位的位置（向上拖拽时正偏上）。快速拖拽每帧重复该误差；拖出视口再拖回时单帧槽位
  跳变量最大，卡片会明显甩开手指。
- 平移量改在 `graphicsLayer` 块内读取；拖拽期间该项不再逐事件重组，只重绘图层。浏览器工具栏下方的标签
  页条使用同一容器，一并修复。
- 新增 `ReorderableListDragTest` 单帧用例：一帧内重排一行并断言卡片仍在手指处；修复前偏差恰为一个槽位
  （80 px）。
- 仓库工具新增 `tools/fenix/clean-repo.ps1`，只清理本地 Gecko 构建产物与缓存，不影响 APK。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugAndroidTestKotlin` 与
  arm64-v8a release 构建通过；`org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.browser.tabstrip.*`
  单测全部通过。
- `fenix:testDebugUnitTest`：6880 项，265 失败、1603 跳过；262 项为 Windows 环境限制（242 megazord/JNA、
  11 下载路径、5 目录重命名、4 Robolectric SQLite），其余 3 项为既有的 `markAsTriggered`、未捕获异常与
  `PackageManager` 限制。
- 未改动 `docs/` 下的 Firefox 文档，文档门禁未重跑（上次结果 `Failures: 0`、`Known Failures: 37`）。
- APK `Fenix-159.0.1-r2-arm64-v8a-release.apk`：`131130254` 字节，SHA-256
  `130161A75FF195A13DB8472F1B61DA3A6FE12D2D0AE19C1824062D73F8D0AE9A`。

### English

Official upstream baseline: `FIREFOX-ANDROID_159_0_1_RELEASE`. This release only fixes tab drag
positioning in the list layout; everything else is `159.0.1-r1`.

#### Fix

- The release channel runs with drag and drop disabled, so the list layout uses the legacy
  `ReorderableDragItemContainer`. It was the only one of the four drag containers that measured the drag
  translation during composition; the grid and the interactable list read it inside the `graphicsLayer`
  block, when the layer is drawn.
- A drag event that reorders the tab moves it to another slot in the same frame that applies the drag, so
  the slot read during composition describes the previous layout and the card is drawn a slot away from
  the pointer (above it for an upward drag). Fast drags repeat the error every frame, and a drag that
  leaves the viewport and comes back makes the biggest single-frame slot jump, so the card visibly runs
  away from the finger.
- The offset is now read inside the `graphicsLayer` block; the item no longer recomposes on every drag
  event either, only its layer is redrawn. The tab strip under the toolbar uses the same container and is
  fixed too.
- Added the `ReorderableListDragTest` single-frame case: it reorders the tab within one frame and asserts
  the card stays at the pointer; before the fix the error is exactly one slot (80 px).
- New developer tool `tools/fenix/clean-repo.ps1`; it only drops local Gecko build output and caches and
  does not affect the APK.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugAndroidTestKotlin`, and the
  arm64-v8a release build pass; `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.browser.tabstrip.*`
  pass.
- `fenix:testDebugUnitTest`: 6880 tests, 265 failed, 1603 skipped; 262 are Windows environment
  limitations (242 megazord/JNA, 11 download paths, 5 directory renames, 4 Robolectric SQLite) and the
  other 3 are the known `markAsTriggered`, uncaught-exception, and `PackageManager` limitations.
- No file under `docs/` changed, so the documentation gate was not rerun (previous result:
  `Failures: 0` with `Known Failures: 37`).
- APK `Fenix-159.0.1-r2-arm64-v8a-release.apk`: `131130254` bytes, SHA-256
  `130161A75FF195A13DB8472F1B61DA3A6FE12D2D0AE19C1824062D73F8D0AE9A`.

## 159.0.1-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_159_0_1_RELEASE`（`6181e6b5f28a`，上游增量 407 个文件：367 修改、23
新增、16 删除、1 重命名）。除版本戳外主要是本地化、tzdata、WebAuthn related-origin 与 `gfx`/`layout`
修复。

#### 合并

- `git apply --3way` 原子失败，改用 `git merge-tree --write-tree`；87 个文件冲突：85 个
  `values-*/strings.xml` 与 `TabManagementFragment.kt` 及其测试。
- 本版增量不含英文界面字符串，85 个 locale 冲突都是 fork 已有字符串的重新翻译，全部按 fork 内容解决。
- `TabManagementFragment` 采用上游的 detach 保护（`viewLifecycleOwnerLiveData.value ?: return`）并把
  snackbar 投递到该 owner 的 scope；保留 fork 的 `parentFolder: BookmarkNode?` 参数，因为控制器仍传节点。
  测试改为上游的 `assertNoUncaughtException` 写法，并补上 synced tab undo 用例。
- 候选相对父提交变更 325 个文件：407 个上游文件中 85 个 locale 与 fork 一致、不计入，加上三个 pin 文件。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:compileDebugAndroidTestKotlin` 通过；arm64-v8a release 构建通过（99 个 locale、v2/v3 签名、
  官方 `versionCode 2016193994`、`versionName 159.0.1`）。
- `fenix:testDebugUnitTest`：6879 项，265 失败、1603 跳过；262 项为 Windows 环境限制（242 megazord/JNA、
  11 下载路径、5 目录重命名、4 Robolectric SQLite），其余 3 项为既有的 `markAsTriggered`、未捕获异常与
  `PackageManager` 限制。
- 文档门禁 `mach doc docs`（`artifacts/docs-full-20261103-213200`）：`Failures: 0`，`Known Failures: 37`。
- APK `Fenix-159.0.1-r1-arm64-v8a-release.apk`：`131130254` 字节，SHA-256
  `24533FB76F943D559A6C71EFC76DB143CF375B35AED23108D6290DD654650ADD`。

### English

Official upstream baseline: `FIREFOX-ANDROID_159_0_1_RELEASE` (`6181e6b5f28a`, upstream delta: 407
files — 367 modified, 23 added, 16 deleted, one renamed). Apart from the version stamps it is
localization, tzdata, WebAuthn related-origin, and `gfx`/`layout` fixes.

#### Merge

- `git apply --3way` rejected the delta, so the tree came from `git merge-tree --write-tree`; 87 files
  conflicted: 85 `values-*/strings.xml` files plus `TabManagementFragment.kt` and its test.
- The delta adds no English string, so all 85 locale conflicts are re-translations of strings the fork
  already carries and resolve to the fork's content.
- `TabManagementFragment` takes upstream's detached-fragment guard
  (`viewLifecycleOwnerLiveData.value ?: return`) and posts the snackbar on that owner's scope; the fork
  keeps its `parentFolder: BookmarkNode?` parameter because its controller still passes the node. The
  test switches to upstream's `assertNoUncaughtException` form and gains the synced-tab undo case.
- The candidate changes 325 files against its Fenix parent: 85 of the 407 upstream files stay identical
  to the fork, plus the three pin files.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`, and
  `fenix:compileDebugAndroidTestKotlin` pass, and the arm64-v8a release build passes (99 locales, v2/v3
  signatures, official `versionCode 2016193994`, `versionName 159.0.1`).
- `fenix:testDebugUnitTest`: 6879 tests, 265 failed, 1603 skipped; 262 are Windows environment
  limitations (242 megazord/JNA, 11 download paths, 5 directory renames, 4 Robolectric SQLite) and the
  other 3 are the known `markAsTriggered`, uncaught-exception, and `PackageManager` limitations.
- Documentation gate `mach doc docs` (`artifacts/docs-full-20261103-213200`): `Failures: 0` with
  `Known Failures: 37`.
- APK `Fenix-159.0.1-r1-arm64-v8a-release.apk`: `131130254` bytes, SHA-256
  `24533FB76F943D559A6C71EFC76DB143CF375B35AED23108D6290DD654650ADD`.

## 159.0-r4

### 中文

官方上游基线：`FIREFOX-ANDROID_159_0_RELEASE`。本版只修复 androidTest 编译，APK 行为与 `159.0-r3`
相同。

#### 修复

- 159.0 合并后，fork 的旧 efficiency 导航测试框架与上游新增的 `generation` 包并存；旧框架引用已不存在
  的 `NavigationRegistry`，导致 androidTest 自合并以来无法编译。删除旧框架及其示例测试，保留上游的
  `generation` 框架。
- 去掉 `SettingsSelectors` 里重复的 `ACCESSIBILITY_BUTTON`、`CUSTOMIZE_BUTTON`、`AUTOFILL_BUTTON`
  声明，补回被测试引用的 `PASSWORDS_BUTTON` 与 `AUTOFILL_BUTTON` 选择器。
- `HomeScreenRobot` 补齐缺失的 `MatcherHelper` 导入，并在 `MatcherHelper` 增加
  `itemWithResIdAndTextAndIndex`、`itemWithResIdAndTextContainingText`。
- `CrashPullDelegateTest` 不再使用 androidTest 不可用的 mockk，改用
  `EngineSession.TrackingProtectionPolicy.none()`；删除 fork 不再提供的 cookie banner 测试；`ToolbarTest` 的
  `mozVerifyElementsByGroup` 传入真实分组。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin` 与
  `fenix:compileDebugAndroidTestKotlin` 通过；arm64-v8a release 构建通过（99 个 locale、v2/v3 签名、
  官方 `versionCode 2016191882`、`versionName 159.0`）。
- APK `Fenix-159.0-r4-arm64-v8a-release.apk`：`131040142` 字节，SHA-256
  `B59A89EAD0E621AC0D4A201A9CC76D55DF91F25EF20E93D12B8751DB1C060260`。

### English

Official upstream baseline: `FIREFOX-ANDROID_159_0_RELEASE`. This release only fixes androidTest
compilation; the APK behaviour matches `159.0-r3`.

#### Fix

- The 159.0 merge left the fork's old efficiency navigation test framework next to upstream's new
  `generation` package. The old tree referenced a `NavigationRegistry` class that no longer exists, so
  androidTest had not compiled since the merge. Delete the superseded tree and its example tests, and
  keep upstream's `generation` framework.
- Remove the duplicate `ACCESSIBILITY_BUTTON`, `CUSTOMIZE_BUTTON`, and `AUTOFILL_BUTTON` declarations in
  `SettingsSelectors`, and restore the `PASSWORDS_BUTTON` and `AUTOFILL_BUTTON` selectors the tests
  reference.
- Add the missing `MatcherHelper` imports in `HomeScreenRobot`, plus the
  `itemWithResIdAndTextAndIndex` and `itemWithResIdAndTextContainingText` helpers in `MatcherHelper`.
- `CrashPullDelegateTest` no longer uses mockk, which androidTest does not have, and passes
  `TrackingProtectionPolicy.none()` instead; the cookie-banner test for a feature the fork no longer
  ships is deleted; `ToolbarTest` passes a real selector group to `mozVerifyElementsByGroup`.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`, and
  `fenix:compileDebugAndroidTestKotlin` pass, and the arm64-v8a release build passes (99 locales, v2/v3
  signatures, official `versionCode 2016191882`, `versionName 159.0`).
- APK `Fenix-159.0-r4-arm64-v8a-release.apk`: `131040142` bytes, SHA-256
  `B59A89EAD0E621AC0D4A201A9CC76D55DF91F25EF20E93D12B8751DB1C060260`.

## 159.0-r3

### 中文

官方上游基线：`FIREFOX-ANDROID_159_0_RELEASE`。本版只删除已无引用的 Firefox 图标资源，其余内容与
`159.0-r2` 相同。

#### 清理

- 删除 52 个不再被引用的 drawable 与 mipmap：23 套 Firefox 图标的前景、背景与 adaptive icon。Momo
  （@heyheymomodraws 创作）与 Cool 这类定制插画无法用兔子素材重建，因此随图标选择器一起移除。
- 从 85 个 locale 的 `strings.xml` 删除对应选项字符串、`alternative_app_icon_group_featured`、
  `alternative_app_icon_group_gradients` 与两条未使用的 onboarding 字符串；`values` 只保留默认、深色与
  “纯色”分组。
- androidTest 的 `SettingsAppIconSelectors` 与 `SettingsSubMenuCustomizeRobot` 收窄到两个选项。
  androidTest 在 159.0 基线上本就有与 fork 删除功能相关的编译错误（`NavigationRegistry`、`Settings`
  参数、`mockk` 等），本版未处理。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin` 通过，
  arm64-v8a release 构建通过（99 个 locale、v2/v3 签名、官方 `versionCode 2016191882`、
  `versionName 159.0`）。
- APK `Fenix-159.0-r3-arm64-v8a-release.apk`：`131040142` 字节，SHA-256
  `DA667B88B9DE583D5D921BF62644F1377326388B3EB83255C19C4DD5DF006A25`。

### English

Official upstream baseline: `FIREFOX-ANDROID_159_0_RELEASE`. This release only removes unreferenced
Firefox icon resources; everything else is `159.0-r2`.

#### Cleanup

- Removed 52 unreferenced drawables and mipmaps: the foregrounds, backgrounds, and adaptive icons of the
  23 Firefox icon styles. Bespoke artwork such as Momo (by @heyheymomodraws) and Cool cannot be rebuilt
  from the rabbit asset, so it goes away with the picker options.
- Removed the matching option strings, `alternative_app_icon_group_featured`,
  `alternative_app_icon_group_gradients`, and two unused onboarding strings from 85 locale
  `strings.xml` files; `values` keeps only the default, dark, and solid-colors entries.
- Narrowed the androidTest `SettingsAppIconSelectors` and `SettingsSubMenuCustomizeRobot` to the two
  remaining options. androidTest already fails to compile on the 159.0 baseline because of fork-removed
  features (`NavigationRegistry`, `Settings` parameters, `mockk`, and others); this release does not
  address that.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, and `fenix:compileDebugUnitTestKotlin` pass,
  and the arm64-v8a release build passes (99 locales, v2/v3 signatures, official
  `versionCode 2016191882`, `versionName 159.0`).
- APK `Fenix-159.0-r3-arm64-v8a-release.apk`: `131040142` bytes, SHA-256
  `DA667B88B9DE583D5D921BF62644F1377326388B3EB83255C19C4DD5DF006A25`.

## 159.0-r2

### 中文

官方上游基线：`FIREFOX-ANDROID_159_0_RELEASE`。本版只调整设置 → 定制里的应用图标选择器，其余内容与
`159.0-r1` 相同。

#### 修复

- 图标选择器原先提供 23 种 Firefox 图标，默认项的预览用的还是 `ic_firefox`。现在只保留兔子图标：默认项
  （浅色背景）与新增的深色背景项，二者都以 `ic_launcher_rabbit_foreground_scaled` 为前景，并各自对应一个
  `activity-alias` 与 adaptive icon。
- 其余 23 个 `activity-alias`、对应 mipmap 与选择器条目删除；`AppIcon` 枚举、仓库分组与测试同步收窄。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin` 通过，
  `org.mozilla.fenix.iconpicker.*` 测试通过；arm64-v8a release 构建通过（99 个 locale、v2/v3 签名、
  官方 `versionCode 2016191882`、`versionName 159.0`）。
- APK `Fenix-159.0-r2-arm64-v8a-release.apk`：`131072910` 字节，SHA-256
  `7010D4ED4F73F4CEF1240314FB16E2EFD497FA7974A6774D0271D37F1AC32B25`。

### English

Official upstream baseline: `FIREFOX-ANDROID_159_0_RELEASE`. This release only changes the app icon
picker in Settings → Customize; everything else is `159.0-r1`.

#### Fix

- The picker offered 23 Firefox icons, and its default preview used `ic_firefox`. Only the rabbit remains:
  the default entry (light background) plus a new dark-background entry, both using
  `ic_launcher_rabbit_foreground_scaled` as the foreground, each backed by an `activity-alias` and an
  adaptive icon.
- The other 23 `activity-alias` entries, their mipmaps, and their picker entries are removed; the
  `AppIcon` enum, repository groups, and tests are narrowed to match.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, and `fenix:compileDebugUnitTestKotlin` pass,
  the `org.mozilla.fenix.iconpicker.*` tests pass, and the arm64-v8a release build passes (99 locales,
  v2/v3 signatures, official `versionCode 2016191882`, `versionName 159.0`).
- APK `Fenix-159.0-r2-arm64-v8a-release.apk`: `131072910` bytes, SHA-256
  `7010D4ED4F73F4CEF1240314FB16E2EFD497FA7974A6774D0271D37F1AC32B25`.

## 159.0-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_159_0_RELEASE`（`9a2dc53c369c`，上游增量 10858 个文件：新增 1576、
删除 683、修改 8540）。`git apply --3way` 原子失败，改用 `git merge-tree` 生成合并树；29 个文件冲突
（19 个带冲突标记，10 个是 fork 已删除功能的上游改动）。

#### 采纳的上游改动

- 账户设置的同步开关重构为 `SyncEngineUiData` 枚举加 `AccountSettingsSwitchPreference`，并新增旧版
  布局 `account_settings_preferences_old_ui.xml`。fork 只保留历史、书签、标签页三个引擎，密码、
  信用卡、地址开关及 PIN 警告流程从两套布局与 fragment 中移除。
- 菜单改为按项提供者（`MenuItemProvidersFactory`、`FenixMenuItem`）。`FenixMenuItem.Passwords`
  映射到 `EmptyMenuItemProvider`，原提供者与其测试删除，密码入口不会经新菜单路径复现。
- `gradlew.bat` 采用上游的错误码处理，同时保留 fork 的 `GRADLE_USER_HOME` 默认值。
- `values-kmr`、`values-skr` 冲突字符串保留 fork 的 Fenix 措辞，并补入上游新增条目；本版上游增量
  不含英文界面字符串，`values-zh-rCN` 无需改动。

#### 保留的 fork 行为

- 评论提示（`ReviewPromptMiddleware`、`ShowReviewPromptBinding`、
  `CustomReviewPromptBottomSheetFragment`、`PlayStoreReviewPromptController` 及其测试）与
  `OpenPasswordManagerIntentProcessor` 保持删除。
- `MenuBanner` 仍是 fork 的纯文本横幅；上游删除了 `browser_menu_default_banner_dismiss_promotion`，
  本地恢复该英文字符串，`values-zh-rCN` 已有对应翻译。
- `SupportUtils` 保留 fork 的项目链接，其测试新增上游的 DNS-over-HTTPS 本地提供者断言。
- `FenixApplication` 中上游新增的自动填充服务注册再次移除。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin` 通过；
  arm64-v8a release 构建通过（99 个 locale、v2/v3 签名、官方 `versionCode 2016191882`、
  `versionName 159.0`）。
- 159.0 携带 2026-10-21 的 merge-day `CLOBBER`，本地 debug 构建需要完整 Gecko 重建；本版因此跳过
  `assembleDebug`，release 仍使用固定的官方 GeckoView 包，未本地编译 Gecko。
- `fenix:testDebugUnitTest`（以 `-x machBuildFaster -x machStagePackage -x machConfigure` 运行）：
  6878 项，265 失败、1602 跳过。262 项为 Windows 环境限制：242 项缺失 megazord/JNA 原生库、11 项
  下载条目路径分隔符与顺序差异、5 项临时目录重命名差异、4 项 Robolectric SQLite 路径；其余 3 项为
  既有的 `markAsTriggered`、未捕获异常与 `PackageManager` 限制。`org.mozilla.fenix.tabstray.*` 共
  732 项 0 失败（195 跳过）。
- APK `Fenix-159.0-r1-arm64-v8a-release.apk`：`131402558` 字节，SHA-256
  `F7F476570A9D24CD08109A0D3024114B6C949C56CD199F989CCE8494DFB6E2AF`。
- 文档门禁 `mach doc docs`（`artifacts/docs-full-20261027-230453`）报 `Failures: 0`、
  `Known Failures: 37`。

### English

Official upstream baseline: `FIREFOX-ANDROID_159_0_RELEASE` (`9a2dc53c369c`, upstream delta: 10858
files — 1576 added, 683 deleted, 8540 modified). `git apply --3way` rejected the delta atomically, so the
merge tree came from `git merge-tree`; 29 files conflicted (19 with conflict markers, 10 delete/modify
pairs for features the fork removes).

#### Upstream changes adopted

- Account settings sync controls were refactored to the `SyncEngineUiData` enum plus
  `AccountSettingsSwitchPreference`, with a new legacy layout
  `account_settings_preferences_old_ui.xml`. The fork keeps only history, bookmarks, and tabs; the
  passwords, credit-card, and address switches and the PIN-warning path are removed from both layouts
  and from the fragment.
- The menu moved to per-item providers (`MenuItemProvidersFactory`, `FenixMenuItem`).
  `FenixMenuItem.Passwords` maps to `EmptyMenuItemProvider`, and the old provider and its tests are
  deleted, so the passwords entry cannot return through the new menu path.
- `gradlew.bat` takes upstream's exit-code handling and keeps the fork's `GRADLE_USER_HOME` default.
- `values-kmr` and `values-skr` keep the fork's Fenix wording for the conflicting strings and take the
  upstream strings the delta adds; this delta carries no English string, so `values-zh-rCN` is unchanged.

#### Fork behaviour retained

- The review prompt (`ReviewPromptMiddleware`, `ShowReviewPromptBinding`,
  `CustomReviewPromptBottomSheetFragment`, `PlayStoreReviewPromptController` and their tests) and
  `OpenPasswordManagerIntentProcessor` stay deleted.
- `MenuBanner` stays the fork's text-only banner; upstream removed
  `browser_menu_default_banner_dismiss_promotion`, so that English string is restored locally and
  `values-zh-rCN` already carried its translation.
- `SupportUtils` keeps the fork's project URLs, and its test adds upstream's DNS-over-HTTPS local
  provider assertion.
- The autofill service registration upstream added to `FenixApplication` is removed again.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, and `fenix:compileDebugUnitTestKotlin` pass;
  the arm64-v8a release build passes (99 locales, v2/v3 signatures, official `versionCode 2016191882`,
  `versionName 159.0`).
- 159.0 carries the 2026-10-21 merge-day `CLOBBER`, so a local debug build needs a full Gecko rebuild;
  `assembleDebug` was therefore skipped, and the release still uses the pinned official GeckoView
  package without compiling Gecko locally.
- `fenix:testDebugUnitTest` (run with `-x machBuildFaster -x machStagePackage -x machConfigure`): 6878
  tests, 265 failed, 1602 skipped. 262 are Windows environment limitations: 242 missing
  megazord/JNA native libraries, 11 download path-separator and ordering differences, 5
  temporary-directory rename differences, and 4 Robolectric SQLite paths; the other 3 are the known
  `markAsTriggered`, uncaught-exception, and `PackageManager` limitations.
  `org.mozilla.fenix.tabstray.*` passes 732 tests with 0 failures (195 skipped).
- APK `Fenix-159.0-r1-arm64-v8a-release.apk`: `131402558` bytes, SHA-256
  `F7F476570A9D24CD08109A0D3024114B6C949C56CD199F989CCE8494DFB6E2AF`.
- Documentation gate `mach doc docs` (`artifacts/docs-full-20261027-230453`) reports `Failures: 0` with
  `Known Failures: 37`.

## 158.0.2-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_158_0_2_RELEASE`（上游增量 7 个文件）。本版只同步上游 158.0.2，
`158.0.1-r2` 的其余内容不变。

#### 上游修复

- 上游 158.0.2 修复 OneCRL 内置吊销列表的加载时机：`RemoteSecuritySettings.init()` 现在主动读取内置
  OneCRL 记录并写入 `cert_storage`，不再等第一次 Remote Settings 同步。内置条目（本版为 eMudhra 的 6 张
  中间证书）因此在首次启动后立即处于 `STATE_ENFORCE`，而不是等到下一次同步才生效。
- 新增 `test_onecrl_loads_bundle.js`：等待 `remote-security-settings:onecrl-bundle-loaded` 通知，再断言
  6 张 eMudhra 中间证书均已被吊销。
- 四个版本戳文件（`browser/config/version.txt`、`browser/config/version_display.txt`、
  `config/milestone.txt`、`mobile/android/version.txt`）随基线升到 158.0.2。
- 本版未改动 `mobile/android/fenix` 下的任何源文件或资源；本版上游增量不含界面字符串，`values-zh-rCN`
  相对 `values/strings.xml` 仍为 0 缺失、无重复项。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:assembleDebug` 通过；
  `fenix:testDebugUnitTest`：6573 项，254 失败、1474 跳过；其中 253 项与 `158.0.1-r2` 的 Windows 环境限制
  分类与数量一致，另 1 项为 `LensCameraFragmentTest` 的 join 中断计时测试，单独运行该类时通过。
  `org.mozilla.fenix.tabstray.*` 共 732 项 0 失败（195 跳过）。
- 文档门禁 `mach doc docs` 报 `Failures: 0`、`Known Failures: 37`，与 `158.0.1` 基线相同。
- 仅发布 `arm64-v8a` APK，使用官方 158.0.2 多语言 GeckoView（99 个 locale，含 `zh-CN`），沿用官方
  `versionCode 2016191570` 与上游 `versionName 158.0.2`；未进行本地 GeckoView 编译或打包。
- APK `Fenix-158.0.2-r1-arm64-v8a-release.apk`：`133024328` 字节，SHA-256
  `955D4D19B486DC9158D8346EDC0831B2969C6BE715FC43CBE0F8AEE2FD3984FD`。

### English

Official upstream baseline: `FIREFOX-ANDROID_158_0_2_RELEASE` (upstream delta: 7 files). This release only
synchronizes upstream 158.0.2; everything else is `158.0.1-r2`.

#### Upstream fix

- Upstream 158.0.2 fixes when the bundled OneCRL revocation list is loaded:
  `RemoteSecuritySettings.init()` now reads the bundled OneCRL records itself and writes them into
  `cert_storage` instead of waiting for the first Remote Settings sync. The bundled entries (six eMudhra
  intermediates in this release) are therefore enforced right after the first start instead of at the
  next sync.
- Added `test_onecrl_loads_bundle.js`: it waits for the
  `remote-security-settings:onecrl-bundle-loaded` notification and then asserts that all six eMudhra
  intermediates are revoked.
- The four version stamps (`browser/config/version.txt`, `browser/config/version_display.txt`,
  `config/milestone.txt`, `mobile/android/version.txt`) move to 158.0.2 with the baseline.
- No file under `mobile/android/fenix` changed; this upstream delta carries no interface string, so
  `values-zh-rCN` still has no missing entry against `values/strings.xml` and no duplicate name.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, and `fenix:assembleDebug` pass;
  `fenix:testDebugUnitTest`: 6573 tests, 254 failed, 1474 skipped; 253 are the Windows environment
  limitations in the same categories and counts as `158.0.1-r2`, and one is the
  `LensCameraFragmentTest` interrupted-join timing test, which passes when its class runs alone.
  `org.mozilla.fenix.tabstray.*` passes 732 tests with 0 failures (195 skipped).
- The documentation gate `mach doc docs` reports `Failures: 0` with `Known Failures: 37`, the same as the
  `158.0.1` baseline.
- Publishes only the `arm64-v8a` APK using the official 158.0.2 multi-locale GeckoView (99 locales
  including `zh-CN`) with the official `versionCode 2016191570` and upstream `versionName 158.0.2`; no
  local GeckoView compilation or packaging was performed.
- APK `Fenix-158.0.2-r1-arm64-v8a-release.apk`: `133024328` bytes, SHA-256
  `955D4D19B486DC9158D8346EDC0831B2969C6BE715FC43CBE0F8AEE2FD3984FD`.

## 158.0.1-r2

### 中文

官方上游基线：`FIREFOX-ANDROID_158_0_1_RELEASE`（上游增量 395 个文件）。本版只修复列表布局下的标签页
拖拽定位，`158.0.1-r1` 的其余内容不变。

#### 修复

- 列表布局下长按拖拽标签页时，卡片可能不再停在手指位置，向上或向下偏移若干行。拖拽平移量原先用「长按
  时记下的布局偏移 + 手指累计位移 − 该项**当前所在槽位**」，而槽位是按该项在组合时的索引去
  `visibleItemsInfo` 里查的：实时重排把该项换到别的槽位后，那个索引仍指向它已经离开的位置，于是平移量
  按错误的基准计算，卡片绘制位置偏离手指。
- 现在槽位改为从被拖拽项自身的布局坐标读取（与网格一致）：平移量放在内层节点，外层节点保留真实槽位坐标，
  因为 `graphicsLayer` 的平移会被计入 `LayoutCoordinates` 测量。索引参数 `position` 从此不再参与计算，
  并从容器签名中移除。
- 拖拽项同时加 `LocalPinnableContainer` 固定，避免它在拖出视口时被回收导致卡片消失；松手后释放。
- 新增回归测试 `ReorderableListDragTest`：真实 `LazyColumn` + 真实容器与状态，逐帧拖拽并实时重排，
  断言被拖拽项始终位于「起始位置 + 累计拖拽量」。修复前该测试找不到被拖拽项（卡片已不在原位绘制），
  修复后通过。

#### 发布与验证

- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:assembleDebug` 通过；`fenix:testDebugUnitTest` 结果与 `158.0.1-r1` 一致。
- 仅发布 `arm64-v8a` APK，使用官方 158.0.1 多语言 GeckoView（99 个 locale，含 `zh-CN`），沿用官方
  `versionCode 2016191346` 与上游 `versionName 158.0.1`；未进行本地 GeckoView 编译或打包。

### English

Official upstream baseline: `FIREFOX-ANDROID_158_0_1_RELEASE` (upstream delta: 395 files). This release
fixes tab drag positioning in the list layout only; everything else is `158.0.1-r1`.

#### Fix

- In the list layout, a long-press drag could stop following the pointer, with the card drawn a few rows
  above or below it. The translation was computed as "layout offset captured at the long press + drag
  distance so far − the item's **current slot**", and that slot was looked up in `visibleItemsInfo` by
  the index the item's composition was created with. A live reorder moves the item to another slot while
  that index still describes the slot it left, so the translation was measured against the wrong
  reference.
- The slot is now read from the dragged item's own layout coordinates, as the grid already does: the
  translation is applied to an inner node and the outer node keeps reporting the real slot, because
  `graphicsLayer` translations are included in `LayoutCoordinates` measurements. The `position` index
  parameter no longer takes part in the calculation and is removed from the container signature.
- The dragged item is now pinned through `LocalPinnableContainer`, so it is not disposed and lost when
  it is dragged past the viewport edge; the pin is released when the drag ends.
- Added the `ReorderableListDragTest` regression test: a real `LazyColumn` with the real container and
  state, dragged frame by frame while the list reorders live, asserting that the dragged item stays at
  "start position + drag distance so far". Before the fix the test cannot find the dragged item at all
  because the card is no longer drawn where it belongs; after the fix it passes.

#### Release and validation

- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`, and
  `fenix:assembleDebug` pass; `fenix:testDebugUnitTest` matches `158.0.1-r1`.
- Publishes only the `arm64-v8a` APK using the official 158.0.1 multi-locale GeckoView (99 locales
  including `zh-CN`) with the official `versionCode 2016191346` and upstream `versionName 158.0.1`; no
  local GeckoView compilation or packaging was performed.

## 158.0.1-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_158_0_1_RELEASE`（上游增量 395 个文件）。本版把整个 Fenix 改动集重放到
158.0.1 之上；下列条目是相对该基线的**全部生效**改动。

#### 上游 158.0.1 的实际改动

- 395 个上游文件中 309 个是 `values-*/strings.xml` 本地化更新；英文 `values/strings.xml` 与
  `values/arrays.xml` 未变，因此没有需要新增翻译的条目。
- Fenix 侧代码改动只有 Application Services 升到 158.0.1、新的 Merino manifest，以及
  `initial_experiments.json` 的实验配置；GeckoView、Gecko、C++、Rust 源码无改动。
- 10 个 fenix 本地化文件（fa、fy-rNL、hy-rAM、kk、lv、pl、pt-rBR、sk、uk、zh-rCN）在
  `git apply --3way` 时冲突，全部按 fork 侧解决：冲突都是既有条目的重新翻译，fork 品牌与既有术语不变。

#### 品牌、功能与标签页群组

- 与 `158.0-r2` 相同，本版未回退其中任何一项：兔子品牌与 Fenix wordmark；密码、地址、信用卡与个人
  信息管理仍从 UI、Android 自动填充服务与默认同步数据范围中移除；Play 商店评分入口不恢复。
- 标签页群组保留群组作用域多选、选择工具栏与二级菜单、选择期间的系统返回键消费、始终可见的新建
  标签页动作，以及只有全高与收起两种状态的群组底部弹窗；`TabStorageMiddleware` 继续处理移出群组、
  关闭群组与撤销恢复。逐条说明见 `158.0-r2` 一节。

#### 本地化与布局

- `values-zh-rCN` 相对 `values/strings.xml` 为 0 缺失、无重复项；其他语言沿用上游的部分翻译集合。
- 只构建 Fenix，不构建 Focus。

#### 发布与验证

- 候选分支相对其 Fenix 父提交改动 386 个文件（385 个上游改动 + `FENIX_UPSTREAM_RELEASE`）；10 个冲突
  文件与父提交内容一致，因此不计入该数量。
- `fenix:spotlessKotlinCheck`、`fenix:compileDebugKotlin`、`fenix:compileDebugUnitTestKotlin`、
  `fenix:assembleDebug` 通过。
- `fenix:testDebugUnitTest`：6572 项，253 失败、1474 跳过，与 158.0-r2 完全一致：230 项为缺失 Windows
  megazord/JNA 原生库，12 项为 Windows 下载条目的路径分隔符与顺序差异，5 项为临时目录重命名差异，
  4 项为 Robolectric SQLite 路径，另有 `PackageManager` 与 `markAsTriggered` 各 1 项。
  `org.mozilla.fenix.tabstray.*` 731 项 0 失败（195 跳过）。
- 文档门禁：`mach doc docs`（新输出目录 `artifacts/docs-full-20261020-160653`）输出 `Failures: 0`、
  `Known Failures: 37`，与 158.0 基线一致。
- APK：`Fenix-158.0.1-r1-arm64-v8a-release.apk`，大小 `133024328` 字节，SHA-256：
  `C20493BA984E53A5978F9D390B0C90A10616AE236F2FDBDEC388327660DE1D75`。
- 使用官方 158.0.1 多语言 GeckoView（99 个 locale，含 `zh-CN`），严格沿用官方 `versionCode 2016191346`
  与上游 `versionName 158.0.1`；未进行本地 GeckoView 编译或打包。
- 对应完整源码：[fenix-158.0.1-r1](https://github.com/aenerv7/fenix/tree/fenix-158.0.1-r1)。`.idsig` 仅本地
  校验与重签名使用，不作为 Release 资产。

### English

Official upstream baseline: `FIREFOX-ANDROID_158_0_1_RELEASE` (upstream delta: 395 files). This release
replays the whole Fenix change set onto 158.0.1; the entries below are the **complete effective** change
set against that baseline.

#### What 158.0.1 actually changes

- 309 of the 395 upstream files are `values-*/strings.xml` localization updates; the English
  `values/strings.xml` and `values/arrays.xml` are unchanged, so no new translation is required.
- The Fenix-side code change is limited to the Application Services bump to 158.0.1, the new Merino
  manifest, and the `initial_experiments.json` experiment configuration; no GeckoView, Gecko, C++, or
  Rust source changed.
- Ten fenix locale files (fa, fy-rNL, hy-rAM, kk, lv, pl, pt-rBR, sk, uk, zh-rCN) conflicted under
  `git apply --3way` and were resolved on the fork side: every conflict re-translates a name the fork
  already carries, so the fork's branding and terminology are unchanged.

#### Branding, features, and tab groups

- Identical to `158.0-r2`, none of which this release reverts: the rabbit branding and the Fenix
  wordmark; password, address, credit-card, and personal-information management stay removed from the
  UI, from the Android autofill service, and from the default sync data set; the Play Store rating
  entry point stays removed.
- Tab groups keep the group-scoped multi-select, the selection toolbar and its secondary menu, the
  system Back consumption while selection is active, the always-visible add-new-tab action, and the
  two-state group bottom sheet; `TabStorageMiddleware` still handles tabs removed from a group, tabs
  closed from a group, and the undo that restores them. The item-by-item description is in the
  `158.0-r2` section.

#### Localization and layout

- `values-zh-rCN` has no missing entry against `values/strings.xml` and no duplicate name; the other
  locales keep upstream's partially translated set.
- Only Fenix is built; Focus is not built.

#### Release and validation

- The candidate changes 386 files against its Fenix parent (385 upstream files plus
  `FENIX_UPSTREAM_RELEASE`); the ten conflicted locale files resolve to the parent's content and are
  therefore not counted.
- `fenix:spotlessKotlinCheck`, `fenix:compileDebugKotlin`, `fenix:compileDebugUnitTestKotlin`, and
  `fenix:assembleDebug` pass.
- `fenix:testDebugUnitTest`: 6572 tests, 253 failed, 1474 skipped, exactly as for 158.0-r2: 230 are the
  missing Windows megazord/JNA native libraries, 12 are Windows download path-separator and ordering
  differences, 5 are temporary-directory rename differences, 4 are the Robolectric SQLite path, and
  `PackageManager` and `markAsTriggered` account for one each. `org.mozilla.fenix.tabstray.*` passes
  731 tests with 0 failures (195 skipped).
- Documentation gate: `mach doc docs` (new output directory `artifacts/docs-full-20261020-160653`)
  reports `Failures: 0` and `Known Failures: 37`, matching the 158.0 baseline.
- APK: `Fenix-158.0.1-r1-arm64-v8a-release.apk`, size `133024328` bytes, SHA-256:
  `C20493BA984E53A5978F9D390B0C90A10616AE236F2FDBDEC388327660DE1D75`.
- Uses the official 158.0.1 multi-locale GeckoView (99 locales including `zh-CN`) with the exact
  official `versionCode 2016191346` and upstream `versionName 158.0.1`; no local GeckoView compilation
  or packaging was performed.
- Complete corresponding source: [fenix-158.0.1-r1](https://github.com/aenerv7/fenix/tree/fenix-158.0.1-r1).
  The `.idsig` is retained locally for verification and re-signing and is not a release asset.

## 158.0-r2

### 中文

官方上游基线：`FIREFOX-ANDROID_158_0_RELEASE`（上游增量 15042 个文件）。本版把整个 Fenix 改动集重放到
158.0 之上；下列条目是相对该基线的**全部生效**改动。

#### 品牌与功能精简

- 正式版 launcher、圆形图标、adaptive icon 与主题图标使用兔子品牌；新标签页左上角与关于页显示
  「兔子 + Fenix」wordmark；Fenix Labs、关于页、主屏搜索小组件与 Custom Tab 的 “Powered by Fenix”
  菜单项使用 Fenix 品牌；默认浏览器提示不再显示 Mozilla 美术资源。
- 界面与 Gecko 内置品牌资源中的产品名统一为 Fenix；上游来源与许可说明中必要的 Firefox、Mozilla、
  GeckoView 名称保留。本版上游新增的界面字符串未引入新的狐狸美术资源。
- 盾牌面板三种横幅状态仍为纯文本左对齐，不渲染上游狐狸插图；已防护状态的紫→橙渐变底板保留。
- 密码、地址、信用卡与个人信息管理仍从 UI、Android 自动填充服务与默认同步数据范围中移除：158.0
  重新引入的密码菜单入口（`MainMenu` 条目、`onPasswordsMenuClick`、`MenuAction.Navigate.Passwords`
  及其导航与遥测分支）在本版中被再次移除；`BackgroundServices` 仍只同步历史、书签与标签页，账号
  设置页不恢复密码/信用卡/地址复选框。系统自动填充提供方列表中仍不提供 Fenix，Play 商店评分入口
  仍未恢复。

#### 标签页与标签页组

- 展开群组保留完整的功能集：群组作用域多选、复用全部标签页样式的选择工具栏与二级菜单、选择期间的
  系统返回键消费、手动收起只折叠群组，以及始终可见的新建标签页动作（`onAddNewTabClick` 不可为空）。
- 上游 158.0 把标签页项动画移到新文件 `TabItemAnimations.kt`，本版在该文件中重新落实 fork 策略：
  列表项与网格项动画均无条件 `fadeOutSpec = null`，被移除的项立即离开布局，不留下脱离布局的残影。
- 群组内标签页的移出群组、关闭后清空群组、撤销恢复到原群组三条存储动作由 `TabStorageMiddleware`
  继续处理；上游新增的 `TabAddedToExistingTabGroup` 命名与新增的群组流程 `when` 分支已适配。
- 群组页面产生的新标签默认留在当前群组，并提供「在标签页群组内打开」与「新建标签页群组打开」长按
  菜单项；URL 与搜索建议点击使用当前 `searchState.sourceTabId`，与工具栏提交一致。
- 只有新建群组才标记为入场；加入已有群组不重放群组入场动画。关闭最后一个未分组标签页时同时从不可变
  快照与 Lazy 列表/网格交互状态中移除；显示项集合变化时无条件重置交互状态；拖拽越过 touch slop 后
  置 `moved`，长按拖拽期间 `onExitLongPress` 恰好触发一次；列表继续缓存被拖拽项的最后布局偏移。
- 保持上游长按手势序列：不在长按回调中同步切换 `pointerInput` 模式，长按选中后仍可继续拖拽。
- 标签页群组存储层改用 android-components 的 `feature-tabgroups-storage`
  （`mozilla.components.feature.tabgroups.storage.*`），`createTabGroupWithTabs` 通过 `TabGroup(tabIds = …)`
  携带标签页；`TabInteractionHandler`/`TabItemInteractionState` 更名为
  `ItemInteractionHandler`/`ItemInteractionState`。
- 底部弹窗仍使用 fork 的 `skipOpeningAnimation`（直接以展开状态创建 sheet，而不是上游的延时展开）；
  上游新增的两个调用点（群组流程与标签页托盘）已映射到该参数。
- 标签页群组的底部弹窗只有全高与收起两种状态：`BottomSheetSceneStrategy.tabGroupSheet` 固定
  `skipPartiallyExpanded = true`，弹窗不会停留在半高；系统返回键由群组自身处理，不会直接关闭弹窗。

#### 本地化与布局

- `values-zh-rCN` 相对 `values/strings.xml` 为 0 缺失、无重复项；158.0 上游新增的 17 条字符串已翻译，
  沿用文件既有术语：标签页栏位置/顶部/底部、标签页布局与整理、标签页群组标题与说明、休眠标签页、
  已缓存、实时页面、添加到群组、页面标记、正在播放媒体、阅读模式选项与朗读、发送到所选设备等。
- 其他语言沿用上游的部分翻译集合；本版上游新增的翻译按上游内容采用，同名的 fork 品牌条目仍以
  fork 文本为准。
- 调整群组多选工具栏、系统导航栏、亮暗主题与溢出菜单的布局、层级与动画。
- 只构建 Fenix，不构建 Focus。

#### 发布与验证

- 上游增量：158.0 相对 157.0 为 15042 个文件，相对上一个已发布基线 157.0.1 为 14748 个文件；候选提交
  相对其第一个父提交（157.0.1 基线）改动 14763 个文件。
- 本版改以三方合并（`git merge-tree --merge-base=FIREFOX-ANDROID_157_0_RELEASE`）落地上游增量，
  31 个文件、46 处冲突需要人工解决，其余文件自动合并；合并过程中被上游重写而丢失的 fork 代码
  （展开群组选择工具栏、`RenderExpandedTabGroup` 参数、`SharedTabItemUi` 动画、`TabsTrayItem`
  的 `shouldFullyExpandOnFirstOpen`）已全部核对并恢复。
- 远端并行完成的 157.0.1 基线提交随后合并进来：40 个文件冲突中，版本戳与上游文件取 158.0 一侧，
  15 个 fenix 本地化文件全部与 158.0 内容一致（应用源码未变），文档保留两个基线的章节。
  `mobile/android/fenix` 与 `mobile/android/android-components` 相对构建时的修订没有任何改动，
  因此已签名的 APK 不需要重建。
- `fenix:spotlessKotlinCheck` 通过；`fenix:compileDebugKotlin` 与 `fenix:compileDebugUnitTestKotlin`
  通过；`fenix:assembleDebug` 通过。
- `fenix:testDebugUnitTest`：6572 项，253 失败、1474 跳过。失败全部是已记录的 Windows 环境限制：230 项
  为缺失 Windows megazord/JNA 原生库（`Could not initialize class com.sun.jna.Native` 与
  `jnidispatch.dll not found`），10 项为下载条目的 Windows 路径分隔符差异，5 项为临时目录重命名差异，
  4 项为 Robolectric SQLite 数据库路径，其余为 MockK 上下文与遥测顺序差异。`org.mozilla.fenix.tabstray.*`
  共 731 项 0 失败（195 跳过）；`org.mozilla.fenix.tabgroups.*` 中除上述 SQLite 路径限制外 0 失败。
- 仅发布 `arm64-v8a` APK，使用官方 158.0 多语言 GeckoView（99 个 locale，含 `zh-CN`），严格沿用官方
  `versionCode 2016189050` 和上游 `versionName 158.0`；未进行本地 GeckoView 编译或打包。
- 文档门禁：`mach doc docs` 输出 `Failures: 0`、`Known Failures: 37`，无 `mobile/android` 相关失败。
- APK：`Fenix-158.0-r2-arm64-v8a-release.apk`，大小 `132934216` 字节，SHA-256：`3139EAF6595F5FD280AB43151C3DF1E631D28E4D16FB9FFA4FF69B381572CF09`。
- 对应完整源码：[fenix-158.0-r2](https://github.com/aenerv7/fenix/tree/fenix-158.0-r2)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需
  Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_158_0_RELEASE` (upstream delta: 15042 files from 157.0, 14748
files from the previously published 157.0.1 baseline). This release replays the whole Fenix change set
onto 158.0; the entries below are the **complete effective** change set against that baseline.

#### Branding and feature reduction

- The release launcher, round icon, adaptive icon, and themed icons use the rabbit branding; the new-tab
  corner and the About screen show the "rabbit + Fenix" wordmark; Fenix Labs, the About screen, the
  home-screen search widget, and the Custom Tab "Powered by Fenix" menu item use Fenix branding; the
  default-browser prompt no longer shows Mozilla artwork.
- Product names in the UI and in Gecko's built-in branding resources are unified as Fenix; the Firefox,
  Mozilla, and GeckoView names required by upstream provenance and licence notices are kept. No string
  the 158.0 delta adds brings new fox artwork back.
- The three shield panel banner states stay text-only and left-aligned instead of rendering the upstream
  fox illustrations; the protected state's purple-to-orange gradient plate is kept.
- Password, address, credit-card, and personal-information management stay removed from the UI, from the
  Android autofill service, and from the default sync data set. The passwords menu entry that 158.0
  brings back (the `MainMenu` item, `onPasswordsMenuClick`, `MenuAction.Navigate.Passwords`, and its
  navigation and telemetry branches) is removed again; `BackgroundServices` still syncs only history,
  bookmarks, and tabs, the account settings screen restores none of the password, credit-card, or
  address checkboxes, Fenix is still not offered as a system autofill provider, and the Play Store
  rating entry point stays removed.

#### Tabs and tab groups

- The expanded group keeps its full feature set: group-scoped multi-select, the All Tabs selection
  toolbar styling and its secondary menu, the system Back consumption while selection is active, a
  manual dismissal that only collapses the group, and the always-visible add-new-tab action
  (`onAddNewTabClick` is non-nullable).
- Upstream 158.0 moved the tab item animations into the new `TabItemAnimations.kt`, so the fork's policy
  is applied there: both the list and the grid item animation pass `fadeOutSpec = null` unconditionally,
  and a removed item leaves the layout at once instead of staying drawn detached from it.
- `TabStorageMiddleware` still handles the fork's three storage actions for tabs removed from a group,
  tabs closed from a group, and an undo that restores tabs into their group, and it adopts upstream's
  `TabAddedToExistingTabGroup` rename and the new group-flow `when` branches.
- A link opened from a group page stays in that group by default, with explicit "open in tab group" and
  "open in a new tab group" long-press menu items; URL and search suggestion clicks use the current
  `searchState.sourceTabId`, matching direct toolbar submission.
- Only a newly created group is marked as entering, and adding tabs to an existing group does not replay
  the entrance animation. Closing the last ungrouped tab removes it from both the immutable snapshot and
  the Lazy list/grid interaction state; any change to the displayed item set resets that state; the drag
  sets `moved` once it passes touch slop so `onExitLongPress` fires exactly once; and the list still
  caches the dragged item's last layout offset.
- The upstream long-press gesture sequence is preserved: the `pointerInput` mode is never switched
  synchronously from the long-press callback, so a held long press can still start a drag.
- Tab-group storage moves to the android-components module `feature-tabgroups-storage`
  (`mozilla.components.feature.tabgroups.storage.*`), with the tab ids carried in
  `TabGroup(tabIds = …)`, and `TabInteractionHandler`/`TabItemInteractionState` become
  `ItemInteractionHandler`/`ItemInteractionState`.
- The bottom sheet keeps the fork's `skipOpeningAnimation`, which creates the sheet already expanded
  instead of expanding it after upstream's delay; upstream's two new call sites (the group flow and the
  tabs tray) are mapped onto that parameter.
- The tab group bottom sheet has only two states, fully expanded and dismissed:
  `BottomSheetSceneStrategy.tabGroupSheet` fixes `skipPartiallyExpanded = true`, so the sheet never
  rests at the partially expanded height, and Back is handled by the group itself rather than
  dismissing the sheet.

#### Localization and layout

- `values-zh-rCN` has no missing entry against `values/strings.xml` and no duplicate name. The 17
  strings the 158.0 delta adds are translated with the terminology already used in that file: the tab
  strip location, top and bottom options, tab layout and organisation, the tab-group title and
  description, inactive tabs, cached and live page indicators, add to tab group, the page badge, the
  media playing indicator, the reader mode panel and its listen action, and send to selected devices.
- The other locales keep upstream's partially translated set; translations the delta adds are taken from
  upstream, while same-named entries keep the fork's wording.
- The group multi-select toolbar, system navigation bar, light and dark themes, and overflow menu
  layout, hierarchy, and animations are adjusted.
- Only Fenix is built; Focus is not built.

#### Release and validation

- Upstream delta: 15042 files from 157.0 and 14748 files from the previously published 157.0.1 baseline;
  the candidate commit changes 14763 files against its first parent, the 157.0.1 baseline.
- This baseline was merged with `git merge-tree --merge-base=FIREFOX-ANDROID_157_0_RELEASE` instead of
  `git apply`: 31 files and 46 conflict blocks needed a manual resolution. Fork code the merge lost
  because upstream had rewritten the same region (the expanded-group selection toolbar, the
  `RenderExpandedTabGroup` parameters, the `SharedTabItemUi` animations, and `TabsTrayItem`'s
  `shouldFullyExpandOnFirstOpen`) was restored after review.
- The 157.0.1 baseline commits that landed on the remote in parallel are then merged in: of their 40
  conflicted files, the version stamps and upstream files take the 158.0 side and all 15 fenix
  localization files resolve to content identical to 158.0, so `mobile/android/fenix` and
  `mobile/android/android-components` are unchanged against the revision the APK was built from and the
  signed APK does not need a rebuild. The documentation documents keep both baseline sections.
- `fenix:spotlessKotlinCheck` passes; `fenix:compileDebugKotlin` and
  `fenix:compileDebugUnitTestKotlin` pass; `fenix:assembleDebug` passes.
- `fenix:testDebugUnitTest`: 6572 tests, 253 failed, 1474 skipped. Every failure is a recorded Windows
  environment limitation: 230 are the missing Windows megazord/JNA native libraries
  (`Could not initialize class com.sun.jna.Native` and `jnidispatch.dll not found`), 10 are Windows path
  separators in download items, 5 are temporary-directory rename differences, 4 are the Robolectric
  SQLite database path, and the rest are MockK context and telemetry ordering differences.
  `org.mozilla.fenix.tabstray.*` passes 731 tests with 0 failures (195 skipped), and
  `org.mozilla.fenix.tabgroups.*` has no failure beyond the SQLite path limitation above.
- Publishes only the `arm64-v8a` APK using the official 158.0 multi-locale GeckoView (99 locales
  including `zh-CN`) and the exact official `versionCode 2016189050` with upstream `versionName 158.0`;
  no local GeckoView compilation or packaging was performed.
- Documentation gate: `mach doc docs` reports `Failures: 0` and `Known Failures: 37`, with no
  `mobile/android` failure.
- APK: `Fenix-158.0-r2-arm64-v8a-release.apk`, size `132934216` bytes, SHA-256: `3139EAF6595F5FD280AB43151C3DF1E631D28E4D16FB9FFA4FF69B381572CF09`.
- Complete corresponding source: [fenix-158.0-r2](https://github.com/aenerv7/fenix/tree/fenix-158.0-r2). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the
  Windows Glean native-library limitation still requires Linux or CI coverage.

## 157.0.1-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_157_0_1_RELEASE`（上游增量 343 个文件）。本版把整个 Fenix 改动集重放到
157.0.1 之上；下列条目是相对该基线的**全部生效**改动，156.0.1 各修订版中被后续修订版回退的中间做法
（r5/r6 的 pin 改动、r8 的 `enteringGroupId` 扩展）不再保留。

#### 品牌与功能精简

- 正式版 launcher、圆形图标、adaptive icon 与主题图标改用兔子品牌；新标签页左上角与关于页显示
  「兔子 + Fenix」wordmark；Fenix Labs、关于页、主屏搜索小组件与 Custom Tab 的 “Powered by Fenix”
  菜单项使用 Fenix 品牌；默认浏览器提示不再显示 Mozilla 美术资源。
- 界面与 Gecko 内置品牌资源中的产品名统一为 Fenix；上游来源与许可说明中必要的 Firefox、Mozilla、
  GeckoView 名称保留。
- 盾牌面板三种横幅状态改为纯文本左对齐，不再渲染上游狐狸插图；已防护状态的紫→橙渐变底板保留。
- 从 UI、Android 自动填充服务与默认同步数据范围中移除密码、地址、信用卡和个人信息管理；系统自动
  填充提供方列表不再提供 Fenix；移除 Play 商店评分入口。
- 上游基线删除了启动崩溃页的两个狐狸矢量，改用非狐狸插图。

#### 标签页与标签页组

- 群组页面产生的新标签默认留在当前群组，并提供「在标签页群组内打开」与「新建标签页群组打开」长按
  菜单项；URL 与搜索建议点击使用当前 `searchState.sourceTabId`，与工具栏提交一致。
- 群组内标签页提供作用域隔离的多选、移出群组、删除撤销与空群组恢复；展开群组复用全部标签页多选
  工具栏的样式与内容宽度；长按群组标签页进入群组作用域选择，不改变全局标签页导航行为。
- 展开群组内的选择工具栏打开时，系统返回键由该界面消费一次：关闭工具栏并清除选择与本地拖拽状态，
  不折叠群组、不重复执行根返回；无选择时系统返回显示当前浏览器标签页（若属于该群组）或折叠群组；
  手动收起（拖动、遮罩、手柄）只折叠群组，绝不打开标签页。
- 群组内的新建标签页动作保持可见：`onAddNewTabClick` 不可为空，与上游群组工具栏的加号动作一致。
- 关闭最后一个未分组标签页时，同时从不可变快照与 Lazy 列表/网格交互状态中移除该项，不留下残留项。
- 显示项集合变化时无条件重置列表/网格交互状态：拖拽偏移按旧布局计算，集合变化后即失效；实时重排
  只改顺序、不改变集合，因此不会触发重置。
- 旧版列表交互状态在拖拽越过 touch slop 后置 `moved`，长按拖拽期间 `onExitLongPress` 恰好触发一次。
- 列表项与网格项动画均无条件 `fadeOutSpec = null`：被移除的项立即离开布局，不会以脱离布局的残影
  继续绘制（列表此前仅在群组入场时禁用淡出）。
- 只有新建群组才标记 `enteringGroupId`；加入已有群组不重放群组入场动画。
- 列表缓存被拖拽项最后一次布局偏移：项离开视口后仍按指针位置绘制，拖拽卡片不再错位约一个视口。
- 保持上游长按手势序列：不在长按回调中同步切换 `pointerInput` 模式，长按选中后仍可继续拖拽。

#### 本地化与布局

- `values-zh-rCN` 相对 `values/strings.xml` 为 0 缺失、无重复项。上游 157.0.1 为 `values-el`、
  `values-en-rCA`、`values-es-rCL`、`values-hu`、`values-lv`、`values-oc`、`values-tt`、`values-uk`
  补齐了既有字符串的翻译，本版保留这些新增翻译与 fork 侧的品牌译法。`ip_protection_settings_title`
  （内置 VPN）与 `ip_protection_open_settings_snackbar_action`（设置）沿用既有术语。
- 调整群组多选工具栏、系统导航栏、亮暗主题与溢出菜单的布局、层级与动画。
- 只构建 Fenix，不构建 Focus。

#### 发布与验证

- 上游增量 343 个文件；候选分支相对其 Fenix 父提交改动 344 个文件（343 个上游改动，另 1 个为
  `FENIX_UPSTREAM_RELEASE` 基线文件）。`git apply --3way` 在 9 个 `mobile/android/fenix` 的
  `values-*/strings.xml` 上保留冲突，已逐一按 fork 侧解决并补齐上游新增翻译。
- `fenix:spotlessKotlinCheck` 通过；`fenix:assembleDebug` 通过。
- `fenix:testDebugUnitTest`：6265 项，263 失败、1394 跳过。失败全部是已记录的 Windows 环境限制
  （缺失 Windows megazord/JNA 原生库，以及 Windows 专有的路径分隔符、Robolectric 临时目录与
  DataStore 重命名差异）；同一组失败特征（`SQLiteCantOpenDatabaseException` 36、
  `Unable to rename` 5、`getPackageManager` 1、`expected:<myProvider>` 1、`markAsTriggered` 1）在
  156.0.1-r13 基线上完全一致。
- 仅发布 `arm64-v8a` APK，使用官方 157.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016188626`
  和上游 `versionName 157.0.1`；未进行本地 GeckoView 编译或打包。
- APK：`Fenix-157.0.1-r1-arm64-v8a-release.apk`，大小 `131950292` 字节，SHA-256：`DCFE95721D7994D9B4466A9D46214938D8C17AED1EAFDB7940EB40D1C0610097`。
- 对应完整源码：[fenix-157.0.1-r1](https://github.com/aenerv7/fenix/tree/fenix-157.0.1-r1)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需
  Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_157_0_1_RELEASE` (upstream delta: 343 files). This release
replays the whole Fenix change set onto 157.0.1; the entries below are the **complete effective** change
set against that baseline. Intermediate behaviour that a later `rN` reverted (r5/r6's pin changes, r8's
`enteringGroupId` extension) is not retained.

#### Branding and feature reduction

- The release launcher, round icon, adaptive icon, and themed icons use the rabbit branding; the new-tab
  corner and the About screen show the "rabbit + Fenix" wordmark; Fenix Labs, the About screen, the
  home-screen search widget, and the Custom Tab "Powered by Fenix" menu item use Fenix branding; the
  default-browser prompt no longer shows Mozilla artwork.
- Product names in the UI and in Gecko's built-in branding resources are unified as Fenix; the Firefox,
  Mozilla, and GeckoView names required by upstream provenance and licence notices are kept.
- The three shield panel banner states are text-only and left-aligned instead of rendering the upstream
  fox illustrations; the protected state's purple-to-orange gradient plate is kept.
- Password, address, credit-card, and personal-information management are removed from the UI, from the
  Android autofill service, and from the default sync data set; Fenix is no longer offered as a system
  autofill provider, and the Play Store rating entry point is removed.
- The upstream baseline deleted the two fox vectors used by the startup crash screen and replaced
  them with non-fox illustrations.

#### Tabs and tab groups

- A link opened from a group page stays in that group by default, with explicit "open in tab group" and
  "open in a new tab group" long-press menu items; URL and search suggestion clicks use the current
  `searchState.sourceTabId`, matching direct toolbar submission.
- Tabs inside a group have group-scoped multi-select, remove-from-group, delete-undo, and empty-group
  recovery; the expanded group reuses the All Tabs selection toolbar styling and content width;
  long-pressing a group tab enters group-scoped selection without changing global tab-tray navigation.
- While the group-tab selection toolbar is open, system Back is consumed once by that screen: it closes
  the toolbar and clears selection and local drag state without collapsing the group or running the root
  back action again. With no selection, system Back shows the focused browser tab when it belongs to the
  displayed group, and otherwise collapses the group. Manual dismissal (drag, scrim, handle) only
  collapses the group and never opens a browser tab.
- The add-new-tab action inside a group stays visible: `onAddNewTabClick` is non-nullable, matching the
  upstream group-toolbar plus action.
- Closing the last ungrouped tab removes it from both the immutable browser-tab snapshot and the Lazy
  list/grid interaction state, so no item is left behind.
- Any change to the displayed item set resets the list/grid interaction state unconditionally: drag
  offsets are computed against the previous layout and are meaningless afterwards. A live reorder only
  changes the order, not the set, so it does not trigger a reset.
- The legacy list interaction state sets `moved` once the drag passes touch slop, so `onExitLongPress`
  fires exactly once per long-press drag.
- Both the list and the grid item animations pass `fadeOutSpec = null` unconditionally: a removed item
  leaves the layout at once instead of staying drawn, detached from the layout (the list previously
  disabled the fade only while a group was entering).
- Only a newly created group is marked as entering; adding tabs to an existing group does not replay the
  group entrance animation.
- The list caches the dragged item's last layout offset, so an item dragged out of the viewport keeps
  drawing under the pointer instead of about one viewport away.
- The upstream long-press gesture sequence is preserved: the `pointerInput` mode is never switched
  synchronously from the long-press callback, so a held long press can still start a drag.

#### Localization and layout

- `values-zh-rCN` has no missing entry against `values/strings.xml` and no duplicate name. Upstream
  157.0.1 added translations for existing strings in `values-el`, `values-en-rCA`, `values-es-rCL`,
  `values-hu`, `values-lv`, `values-oc`, `values-tt`, and `values-uk`; this release keeps those new
  translations alongside the fork's branding. `ip_protection_settings_title` (内置 VPN) and
  `ip_protection_open_settings_snackbar_action` (设置) reuse the established terminology.
- The group multi-select toolbar, system navigation bar, light and dark themes, and overflow menu layout,
  hierarchy, and animations are adjusted.
- Only Fenix is built; Focus is not built.

#### Release and validation

- Upstream delta: 343 files. The candidate changes 344 files against its Fenix parent (the 343 upstream
  changes plus `FENIX_UPSTREAM_RELEASE`). `git apply --3way` kept conflicts in 9
  `mobile/android/fenix` `values-*/strings.xml` files, each resolved on the fork side with the new
  upstream translations added.
- `fenix:spotlessKotlinCheck` passes; `fenix:assembleDebug` passes.
- `fenix:testDebugUnitTest`: 6265 tests, 263 failed, 1394 skipped. Every failure is a recorded Windows
  environment limitation (the missing Windows megazord/JNA native libraries plus Windows-only path
  separator, Robolectric temp directory, and DataStore rename differences); the 156.0.1-r13 baseline
  shows the identical failure signatures (`SQLiteCantOpenDatabaseException` 36, `Unable to rename` 5,
  `getPackageManager` 1, `expected:<myProvider>` 1, `markAsTriggered` 1).
- Publishes only the `arm64-v8a` APK using the official 157.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016188626` with upstream `versionName 157.0.1`; no local GeckoView compilation
  or packaging was performed.
- APK: `Fenix-157.0.1-r1-arm64-v8a-release.apk`, size `131950292` bytes, SHA-256: `DCFE95721D7994D9B4466A9D46214938D8C17AED1EAFDB7940EB40D1C0610097`.
- Complete corresponding source: [fenix-157.0.1-r1](https://github.com/aenerv7/fenix/tree/fenix-157.0.1-r1). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the
  Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r13

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r12` 相同）。

复现（用户提供）：列表模式下按住拖拽一个标签页，超出一定距离后该标签页不再显示半透明的拖拽卡片；此时
松手仍能正常落位。网格模式没有这个问题。

根因在列表的拖拽平移量。被拖拽的项离开视口后，由它自己的 pin 保活并**停在被移出时的布局偏移**上继续
绘制，因此：

```
绘制位置 = 冻结的布局偏移 + 平移量
平移量   = 初始偏移 + 累计拖拽量 − 布局偏移
```

`InteractableList.kt` 的 `computeItemOffset` 在项离开 `visibleItemsInfo` 后回退成
`初始偏移 + 累计拖拽量`，**丢掉了要减去的布局偏移**。实测：项离开视口的那一帧，平移量从 `-150` 跳到
`+210`，卡片被画到 `570` 而手指在 `210`，即下方约一个视口的位置，直接移出屏幕——用户看不到拖拽卡片，
但拖拽状态本身没有变化，所以松手仍能正常落位。网格一直把同一数值缓存在 `cachedDraggedItemLayoutOffset`
里（由 `onGloballyPositioned` 采集），因此没有这个问题。

修复：列表在 `computeItemOffset` 里缓存被拖拽项最后一次的布局偏移，项离开视口后继续用它计算平移量；
拖拽结束时清空缓存。

#### 发布与验证

- 新增回归测试 `InteractableListDragTest`：用真实的 `InteractableDragItemContainer` 与 pin 渲染列表，
  逐帧滚动让被拖拽项移出视口，断言卡片仍绘制在手指位置。修复前该测试失败（`570` 而非 `210`），
  修复后通过。
- `org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败；`fenix:spotlessKotlinCheck` 通过。
- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- APK：`Fenix-156.0.1-r13-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`EA13BC0BEE0B7D885E6023A2ECE4816E792927D3D32F3555E5CAFE1204CC9B03`。
- 对应完整源码：[fenix-156.0.1-r13](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r13)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r12`).

Reproduction (reported): in list mode, press and drag a tab beyond a certain distance and the tab stops
showing the semi-transparent drag card; releasing at that point still lands it correctly. Grid mode does
not have this problem.

The cause is the list's drag translation. Once a dragged item leaves the viewport it is kept alive by its
own pin and **keeps drawing at the layout offset it had when it left**, so:

```
drawn    = frozen layout offset + translation
translation = initial offset + cumulated drag distance - layout offset
```

`InteractableList.kt`'s `computeItemOffset` fell back to `initial offset + cumulated drag distance` once
the item left `visibleItemsInfo`, **dropping the layout offset to subtract**. Measured: on the frame the
item leaves the viewport the translation jumps from `-150` to `+210`, so the card is drawn at `570` while
the pointer is at `210` — about one viewport lower, off screen. The drag card is then invisible, but the
drag state itself is unchanged, which is why the drop still lands correctly. The grid has always cached
that same value in `cachedDraggedItemLayoutOffset` (collected by `onGloballyPositioned`), so it does not
have this problem.

Fix: the list caches the dragged item's last layout offset in `computeItemOffset` and keeps subtracting it
after the item leaves the viewport; the cache is cleared when the drag ends.

#### Release and validation

- Adds the `InteractableListDragTest` regression test: it renders the list with the real
  `InteractableDragItemContainer` and pin, scrolls frame by frame until the dragged item leaves the
  viewport, and asserts the card still draws at the pointer position. The test fails before the fix
  (`570` instead of `210`) and passes after it.
- The full `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.tabgroups.*` suites pass with 0
  failures; `fenix:spotlessKotlinCheck` passes.
- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- APK: `Fenix-156.0.1-r13-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `EA13BC0BEE0B7D885E6023A2ECE4816E792927D3D32F3555E5CAFE1204CC9B03`.
- Complete corresponding source: [fenix-156.0.1-r13](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r13). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r12

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r11` 相同）。

清理一处已无必要的改动。r8 曾让「加入**已有**群组」也置 `enteringGroupId`，当时是为了抑制那些标签页的
淡出。但 r11 之后列表项动画已无条件 `fadeOutSpec = null`，被移除的项会立即离开布局，**不再需要任何标记
来抑制淡出**。

保留它只有副作用：群组本来就在屏幕上，标记为 entering 会让它每次被加入标签页时**重放入场动画**
（从全透明淡入并缩放）。

本版回退该改动，恢复为「只有新建群组才标记 entering」。相应回退了两处全量状态断言与文档条目。

判定依据：幽灵卡片的成因已在 r11 修正并实机确认，与 `enteringGroupId` 无关。

#### 发布与验证

- r8 期的 reducer 测试断言与 `TabStorageMiddlewareTest` 的三处全量状态断言已一并回退。
- `org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败；`fenix:spotlessKotlinCheck` 通过。
- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- APK：`Fenix-156.0.1-r12-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`A4B4012DF7B15EE7BC56EEF33485F858FE0418E82F54C6040FC2B29F79C8EE5D`。
- 对应完整源码：[fenix-156.0.1-r12](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r12)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r11`).

Removes a change that is no longer needed. r8 made adding tabs to an **existing** group mark that group as
entering, in order to suppress those tabs' fade-out. Since r11 the list item animation passes
`fadeOutSpec = null` unconditionally, so a removed tab leaves the layout at once and **no flag is needed to
suppress a fade**.

Keeping it only had a side effect: the group is already on screen, so marking it as entering made it
**replay its entrance animation** — fading in from transparent and scaling — every time tabs were added to
it.

This release reverts that change, restoring "only a new group is marked as entering". The two whole-state
assertions and the doc entry that came with it are reverted as well.

Rationale: the ghost card's cause was fixed in r11 and verified on device, independently of
`enteringGroupId`.

#### Release and validation

- The reducer assertion from r8 and the three whole-state assertions in `TabStorageMiddlewareTest` are
  reverted too.
- The full `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.tabgroups.*` suites pass with 0
  failures; `fenix:spotlessKotlinCheck` passes.
- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- APK: `Fenix-156.0.1-r12-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `A4B4012DF7B15EE7BC56EEF33485F858FE0418E82F54C6040FC2B29F79C8EE5D`.
- Complete corresponding source: [fenix-156.0.1-r12](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r12). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r11

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r10` 相同）。

复现（用户提供）：6 个标签页 a b c d e f，选中 d e f，按住滑动一下列表，再加入标签页组——d e f 进入了
群组，但它们的幽灵卡片出现在 a b c 下方、位置与原来完全对齐。

根因在**列表项动画的淡出规格**。`SharedTabItemUi.kt` 里网格版一直是无条件禁用淡出，注释已写明原因：

> Fade-out stays disabled for grid items so a removed final cell cannot remain visible as
> non-interactive content until the next layout update.

而列表版只在群组入场时禁用，否则使用 spring 淡出。加入**已有**群组时（这条路径要等异步数据库写入，
届时 `enteringGroupId` 往往已被群组入场动画回调清空），被移除的标签页就会走正常淡出：它们仍在旧位置
被绘制却已脱离布局——不跟滚动、没有触摸目标、不在无障碍层级里，要等之后某次更新才消失。这正是你看到的
「位置完全对齐、点不动、重进即消失」。

修复：列表版也改为无条件 `fadeOutSpec = null`，与网格版一致。

说明：本版**无法用现有测试框架验证**。我尝试写布局级复现测试，但在 `autoAdvance = false` 下状态写入未被
观察，测到的是未变化的列表（6 个节点 alpha 全为 1.0、均匀堆叠），该测试已废弃。本条修复依据是网格版既有
的实现与注释，需实机验证。

#### 发布与验证

- `org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败；`fenix:spotlessKotlinCheck` 通过。
- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- APK：`Fenix-156.0.1-r11-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`8B3C5C0CAB3388B6A1F672C7DE64DBB3F3A64A1DD53CE4E4760796A9EFB52554`。
- 对应完整源码：[fenix-156.0.1-r11](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r11)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r10`).

Reproduction (reported): with tabs a b c d e f, select d e f, press and slide the list, then add them to a
tab group — d e f do join the group, but ghost cards for them appear below a b c, exactly aligned with
their previous positions.

The cause is the **list item animation's fade-out spec**. In `SharedTabItemUi.kt` the grid version has
always disabled fade-out unconditionally, and its comment says why:

> Fade-out stays disabled for grid items so a removed final cell cannot remain visible as
> non-interactive content until the next layout update.

The list version only disabled it while a group was entering, and used a spring fade otherwise. So when
tabs join an **existing** group — a path that waits for an asynchronous database write, by which time the
group entrance callback has usually cleared `enteringGroupId` — the removed tabs played their normal
fade-out: drawn at their old positions while detached from the layout, so they did not follow the scroll,
had no touch target, and were absent from the accessibility tree until some later update removed them.
That is exactly the reported "aligned position, not tappable, gone on re-entry".

Fix: the list version now passes `fadeOutSpec = null` unconditionally, matching the grid.

Note: this release **could not be verified with the existing test framework**. A layout-level reproduction
test was attempted, but with `autoAdvance = false` the state write was never observed and the test measured
the unchanged list (6 nodes, all alpha 1.0, evenly stacked); that test was discarded. The fix rests on the
grid's existing implementation and comment and needs on-device verification.

#### Release and validation

- The full `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.tabgroups.*` suites pass with 0
  failures; `fenix:spotlessKotlinCheck` passes.
- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- APK: `Fenix-156.0.1-r11-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `8B3C5C0CAB3388B6A1F672C7DE64DBB3F3A64A1DD53CE4E4760796A9EFB52554`.
- Complete corresponding source: [fenix-156.0.1-r11](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r11). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r10

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r9` 相同）。本版修掉一处排查期间发现的
遗留缺陷，其余内容与 `156.0.1-r9` 相同。

缺陷：旧版列表交互状态 `ListReorderState`（`dragAndDropEnabled` 关闭时走的那条路径）在拖拽越过
touch slop 后**没有把 `moved` 置为 true**：

```kotlin
if (!moved && abs(draggingItemCumulatedOffset) > touchSlop) {
    draggingItemKey?.let { onExitLongPress(it) }   // 每个 drag 事件都会再次进来
}
```

长按拖拽时 `moved` 初始为 `false` 且再也不会变真，于是 `onExitLongPress` 在整个手势期间对**每一个**
drag 事件都触发一次，反复派发 `TabDragStart`。另外三个交互状态（旧版网格、两个新版）都正确置位，
只有这一处漏了。

修复：补上 `moved = true`。新增回归测试，要求该回调在一次长按拖拽中**恰好只触发一次**（修复前实测
3 次）。

#### 发布与验证

- 先写出失败的测试（`verify(exactly = 1)` 实测 3 次匹配），修复后通过。
- `org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败；`fenix:spotlessKotlinCheck` 通过。
- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- APK：`Fenix-156.0.1-r10-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`FCF0C8A0C43E5D733D8BC8123FE4ECB815F077275735FAACBAEFFA06FB0858C9`。
- 对应完整源码：[fenix-156.0.1-r10](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r10)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r9`). This
release fixes a latent defect found while investigating the leftover-card bug; everything else is
identical to `156.0.1-r9`.

Defect: the legacy list interaction state `ListReorderState` (the path taken when
`dragAndDropEnabled` is off) never set `moved` to true once the drag passed touch slop:

```kotlin
if (!moved && abs(draggingItemCumulatedOffset) > touchSlop) {
    draggingItemKey?.let { onExitLongPress(it) }   // fires again on every drag event
}
```

On a long-press drag `moved` starts false and never becomes true, so `onExitLongPress` fired for **every**
drag event of the gesture and re-dispatched `TabDragStart` each time. The other three interaction states
(the legacy grid and both interactable ones) already set the flag; only this one was missed.

Fix: set `moved = true`. A regression test now requires that callback to fire **exactly once** per
long-press drag (it observed 3 before the fix).

#### Release and validation

- A failing test was written first (`verify(exactly = 1)` observed 3 matching calls) and passes after the
  fix.
- The full `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.tabgroups.*` suites pass with 0
  failures; `fenix:spotlessKotlinCheck` passes.
- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- APK: `Fenix-156.0.1-r10-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `FCF0C8A0C43E5D733D8BC8123FE4ECB815F077275735FAACBAEFFA06FB0858C9`.
- Complete corresponding source: [fenix-156.0.1-r10](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r10). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r9

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r8` 相同）。

本版**清理幽灵标签页排查过程中留下的冗余代码**，功能与 `156.0.1-r8` 等价（幽灵修复本身是 r8 的
`enteringGroupId`，未改动）。

排查期间对 `LocalPinnableContainer` 的 pin 做过两次改动，方向都是错的：

- r5：把 pin 的获取从「开始拖拽」推迟到「拖拽发生位移之后」；
- r6：把 pin 句柄的所有权从列表项移到交互状态（`setItemPin`）。

两者针对的都是「被 pin 保留的项无法释放自己」这一机制，但该机制并不是本次 bug 的原因。其中 r6 还有
构造性缺陷：`setItemPin` 是交互状态上的**单个**槽位，而**每个**列表项都会写它，非拖拽项写入 `null`
就会释放掉刚被拖拽项取得的 pin——结果依赖组合顺序，pin 实际上形同失效。

本版把这两处一并回退，恢复上游行为：列表项在自身被拖拽期间 `pin()` 自己，并在 `onDispose` 里释放。
`isHeld`（选择态样式用）与 `resetForItemChange()`（r4 的拖拽状态重置）保留。

#### 发布与验证

- `org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败；`fenix:spotlessKotlinCheck` 通过。
- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- APK：`Fenix-156.0.1-r9-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`D365BC830D07CE177115816B494836A85836C4588C93F6272BBAA1539BAD490B`。
- 对应完整源码：[fenix-156.0.1-r9](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r9)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r8`).

This release **removes the redundant code left over from investigating the leftover-card bug**. It is
functionally equivalent to `156.0.1-r8`; the fix itself is r8's `enteringGroupId` and is untouched.

Two changes to the `LocalPinnableContainer` pushpin were made while investigating, both in the wrong
direction:

- r5 delayed acquiring the pin from "drag started" to "the drag has moved";
- r6 moved ownership of the pin handle from the item into the interaction state (`setItemPin`).

Both targeted a "a pinned item cannot release itself" mechanism that was not the cause. r6 was also
defective by construction: `setItemPin` was a single slot on the interaction state, written by **every**
item, so a non-dragged item writing `null` released the pin a dragged item had just taken — the result
depended on composition order and the pin was effectively disabled.

Both are reverted here, restoring upstream behaviour: an item pins itself while it is dragged and
releases the handle in `onDispose`. `isHeld` (used for selection styling) and `resetForItemChange()`
(r4's drag-state reset) are kept.

#### Release and validation

- The full `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.tabgroups.*` suites pass with 0
  failures; `fenix:spotlessKotlinCheck` passes.
- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- APK: `Fenix-156.0.1-r9-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `D365BC830D07CE177115816B494836A85836C4588C93F6272BBAA1539BAD490B`.
- Complete corresponding source: [fenix-156.0.1-r9](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r9). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r8

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r7` 相同）。本版本修复「把选中的标签页
加入**已有**群组后，列表下方残留一张标签页卡片」的问题，其余内容与 `156.0.1-r7` 相同。

现象（用户确认）：不随滚动移动、点击无反应、只有一个、**不在无障碍层级里**（纯绘制残影）、重新进入
标签页界面即消失、标签页计数器不把它算进去。

原因：新建群组时 reducer 会置 `enteringGroupId`，其作用正是**抑制「正在变成群组」的那些标签页的消失
动画**（`defaultListItemAnimation` 里 `fadeOutSpec = if (enteringGroupId != null) null else spring(...)`，
注释写明「群组入场动画播放时所有淡出动画都应被抑制」）。而**加入已有群组**这条路径只清了选择状态、
没有置这个标记，于是这些标签页照常淡出；其中一张的淡出没有走完（消失动画依赖布局继续发生，而加入群组
时列表正在重排），就停在最后一帧继续被绘制——不再属于布局，所以不跟滚动、没有触摸目标，也不在无障碍
层级里。这也解释了为什么只有「加入**已有**群组」会出问题。

修复：`SelectedTabsAddedToGroup` 也置 `enteringGroupId = action.groupId`，与新建群组一致；群组卡片入场
动画结束后照旧由 `NewGroupAnimationFinished` 清空。

#### 发布与验证

- 先写出失败的 reducer 测试（期望 `enteringGroupId = "12345"`，实测 `null`），修复后通过。
- `org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败；同时更新了
  `TabStorageMiddlewareTest` 中三处全量状态断言。
- `fenix:spotlessKotlinCheck` 通过。
- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- APK：`Fenix-156.0.1-r8-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`8E848DF252958B2D3F2EB1775A52102A1F709FF112169EAEE0D67B3E1F98B11A`。
- 对应完整源码：[fenix-156.0.1-r8](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r8)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r7`). This
release fixes a leftover tab card below the list after adding the selected tabs to an **existing** group;
everything else is identical to `156.0.1-r7`.

Observed (confirmed by the reporter): it does not move when scrolling, taps do nothing, only one is left,
it is **not in the accessibility hierarchy** (a pure drawing artifact), it disappears when the tab tray
is re-entered, and the tab counter does not include it.

Cause: creating a new group sets `enteringGroupId`, whose purpose is exactly to suppress the
disappearance animation of the tabs that are becoming the group (`defaultListItemAnimation` uses
`fadeOutSpec = if (enteringGroupId != null) null else spring(...)`, and its comment states that while the
group entrance animation plays every fade-out is suppressed). The **existing group** path only cleared the
selection and never set that flag, so those tabs played their normal fade-out; one whose fade never
completed — the disappearance needs layout to keep happening, and joining a group reflows the list —
stayed drawn at its last frame. Detached from the layout, it neither followed the scroll nor had a touch
target and was absent from the accessibility tree. This also explains why only adding to an **existing**
group showed it.

Fix: `SelectedTabsAddedToGroup` now sets `enteringGroupId = action.groupId`, matching the new-group path;
`NewGroupAnimationFinished` still clears it once the group's entrance animation has played.

#### Release and validation

- A failing reducer test was written first (expected `enteringGroupId = "12345"`, observed `null`) and
  passes after the fix.
- The full `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.tabgroups.*` suites pass with 0
  failures; three whole-state assertions in `TabStorageMiddlewareTest` were updated accordingly.
- `fenix:spotlessKotlinCheck` passes.
- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- APK: `Fenix-156.0.1-r8-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `8E848DF252958B2D3F2EB1775A52102A1F709FF112169EAEE0D67B3E1F98B11A`.
- Complete corresponding source: [fenix-156.0.1-r8](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r8). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r7

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r6` 相同）。

本版**没有行为改动**。幽灵标签页修复过程中同一处代码改了三次（r4 重置拖拽状态、r5 只在位移后 pin、
r6 pin 句柄改由交互状态持有），四个交互状态的文档注释还停留在第一版的解释：既把成因说成偏移残留，
又把列表项称作 "pinned"——而 r6 之后 "pinned" 已专指 `LocalPinnableContainer` 的 pin，读起来会误导。
本版只是把这些注释改成与最终实现一致（持有 pin 的实现写明会释放 pin，不持有 pin 的 legacy 实现只讲
偏移失效）。

因为仓库要求每次发布都基于一次真实的构建与校验，本版重新打包上传，APK 内容与 `156.0.1-r6` 功能
等价。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- `org.mozilla.fenix.tabstray.browser.compose.*`、`org.mozilla.fenix.tabstray.*`、
  `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败；`fenix:spotlessKotlinCheck` 通过。
- APK：`Fenix-156.0.1-r7-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`02332BA9CFD612BF409CDB0F28637E198B6EBC084203CCE149F0820EE49FC2C8`。
- 对应完整源码：[fenix-156.0.1-r7](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r7)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r6`).

This release has **no behaviour change**. The ghost-tab fix changed the same code three times (r4 reset
the drag state, r5 pinned only after movement, r6 moved ownership of the pin handle into the interaction
state), and the docs on all four interaction states still carried the first attempt's explanation: it
blamed stale offsets and called the item "pinned" — a word that since r6 means the
`LocalPinnableContainer` pin, and so reads as misleading. This release only brings those comments in
line with the final implementation (states that own a pin say they release it; the legacy states, which
do not, only describe the stale offsets).

Because the repository requires every release to be backed by a real build and validation, the APK is
rebuilt and uploaded here and is functionally equivalent to `156.0.1-r6`.

#### Release and validation

- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- `org.mozilla.fenix.tabstray.browser.compose.*`, `org.mozilla.fenix.tabstray.*`, and
  `org.mozilla.fenix.tabgroups.*` all pass with 0 failures; `fenix:spotlessKotlinCheck` passes.
- APK: `Fenix-156.0.1-r7-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `02332BA9CFD612BF409CDB0F28637E198B6EBC084203CCE149F0820EE49FC2C8`.
- Complete corresponding source: [fenix-156.0.1-r7](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r7). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r6

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r5` 相同）。本版本补完幽灵标签页修复，
其余内容与 `156.0.1-r5` 相同。

`156.0.1-r5` 只修掉了「长按后不动」的那条路径：那时不获取 pin。但只要发生位移（拖拽，或长时间按住时
手滑动），`moved` 为真就会获取 pin，幽灵问题依旧——因为 pin 句柄由**列表项自己**持有：

```kotlin
DisposableEffect(isDragged) {
    val handle = if (isDragged) pinnableContainer?.pin() else null
    onDispose { handle?.release() }   // 被 pin 保留的项不会被销毁，这里永不执行
}
```

被 pin 保留的项不会被销毁，也就永远不会执行释放 pin 的 `onDispose`；而交互状态里的拖拽 key 也一直
没被清掉，于是该项冻结在最后一帧，脱离 Lazy 布局继续绘制。

本版把 pin 句柄的所有权交给交互状态（新增 `setItemPin`），并在 `resetImmediately()` 与
`resetState()` 里释放它。这样即使某项已被自己的 pin 保留、无法再自行释放，显示项集合变化时
（`resetForItemChange()`）状态仍能强制释放 pin，该项随即被销毁，幽灵不再出现。列表与网格两条路径
都已处理。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- `org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败。
- `fenix:spotlessKotlinCheck` 通过。
- 说明：pin 的获取/释放不进入语义树，现有测试框架无法观测，因此本条**没有自动化测试覆盖**，需实机验证。
- APK：`Fenix-156.0.1-r6-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`765862F429F5DF1F47D9214B99C7EC2CCEB62589918FDBD26545AB0DA8D33569`。
- 对应完整源码：[fenix-156.0.1-r6](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r6)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r5`). This
release completes the ghost-tab fix; everything else is identical to `156.0.1-r5`.

`156.0.1-r5` only fixed the press-without-moving path, by not acquiring a pin there. As soon as the
pointer moves (a drag, or sliding while holding), `moved` becomes true and the pin is acquired again, so
the ghost returned — because the pin handle was owned by the **item itself**:

```kotlin
DisposableEffect(isDragged) {
    val handle = if (isDragged) pinnableContainer?.pin() else null
    onDispose { handle?.release() }   // never runs: the pin prevents this disposal
}
```

An item retained by its own pin is never disposed, so the `onDispose` that releases the pin never runs,
and the drag key in the interaction state was never cleared either. The item stays frozen at its last
frame, detached from the Lazy layout.

This release moves ownership of the pin handle into the interaction state (new `setItemPin`) and
releases it from both `resetImmediately()` and `resetState()`. Even when an item is already retained by
its own pin and can no longer release itself, a change to the displayed items
(`resetForItemChange()`) now forces the release, the item is disposed, and the ghost is gone. Both the
list and the grid are handled.

#### Release and validation

- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- The full `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.tabgroups.*` suites pass with 0
  failures.
- `fenix:spotlessKotlinCheck` passes.
- Note: acquiring and releasing the pin does not appear in the semantics tree and cannot be observed in
  the test harness, so this fix has **no automated test coverage** and needs on-device verification.
- APK: `Fenix-156.0.1-r6-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `765862F429F5DF1F47D9214B99C7EC2CCEB62589918FDBD26545AB0DA8D33569`.
- Complete corresponding source: [fenix-156.0.1-r6](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r6). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r5

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r4` 相同）。本版本修复标签页列表下方的
幽灵标签页，其余内容与 `156.0.1-r4` 相同。

复现：在多选状态下把选中的标签页加入**已有**群组后，列表下方会残留一张标签页卡片。

现象（用户确认）：不随滚动移动、点击无反应、只有一个、重新进入标签页界面即消失、标签页计数器不把它
算进去——即数据是对的，纯属绘制残留。

原因：`LocalPinnableContainer` 的 pin。列表项在 `isDragged` 为真时就 `pin()` 自己：

```kotlin
DisposableEffect(isDragged) {
    val handle = if (isDragged) pinnableContainer?.pin() else null
    onDispose { handle?.release() }
}
```

进入多选的那次**长按**就会置 `draggedItem`，于是该项被 pin。被 pin 的项离开列表后不会被销毁，而是
保留在最后一帧的位置上继续绘制；而释放 pin 的 `onDispose` 永远不会执行——因为 pin 正是阻止销毁的东西
（自锁）。上面标签页收进群组、列表向上收紧后，它那份冻结的旧位置就落在列表内容的下方。它已脱离
Lazy 布局，所以不跟滚动、也没有触摸目标。

修复：只在**真正开始拖动之后**才 pin。长按本身不 pin——没有移动就不可能需要「滚出屏幕仍继续绘制」，
因此不需要 pin。列表用拖拽状态的 `moved` 标志判定，网格用 `cumulatedOffset` 非零判定。

同时修正上一版对此 bug 的判断：r4 的 `resetForItemChange()` 清理的是交互状态里的拖拽 key，它确实是
真实缺陷（已保留），但**不是**这个幽灵的原因——被 pin 保留的项不再重组，观察不到那个状态变化。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- `org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败。
- `fenix:spotlessKotlinCheck` 通过。
- 说明：pin 的获取/释放无法在现有测试框架里观测（它不进入语义树），因此本条修复**没有自动化测试覆盖**，
  需实机验证。
- APK：`Fenix-156.0.1-r5-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`8745620AF7EE02A092C64F35C7CFB3F97DB4A649857CF84AE6ED4404FDEFEE0F`。
- 对应完整源码：[fenix-156.0.1-r5](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r5)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r4`). This
release fixes a ghost tab left below the tab list; everything else is identical to `156.0.1-r4`.

Reproduction: with several tabs selected, add them to an **existing** group; a tab card is left behind
below the list.

Observed (confirmed by the reporter): it does not move when scrolling, taps do nothing, only one is
left, it disappears when the tab tray is re-entered, and the tab counter does not include it — so the
data is correct and this is purely a rendering leftover.

Cause: the `LocalPinnableContainer` pin. A list item pins itself as soon as `isDragged` is true:

```kotlin
DisposableEffect(isDragged) {
    val handle = if (isDragged) pinnableContainer?.pin() else null
    onDispose { handle?.release() }
}
```

The long press that starts multi-select already sets `draggedItem`, so the item gets pinned. A pinned
item that leaves the list is not disposed; it keeps being drawn at its last frame, and the `onDispose`
that would release the pin never runs, because the pin itself is what prevents that disposal. Once the
tabs above it collapse into the group, that frozen position sits below the list's real content. It is
detached from the Lazy layout, so it neither follows the scroll nor has a touch target.

Fix: pin only once the item is actually being dragged. A bare long press does not pin — without
movement the item can never be scrolled away, so no pin is needed. The list gates on the drag state's
`moved` flag and the grid on a non-zero `cumulatedOffset`.

This also corrects the diagnosis behind the previous release: `resetForItemChange()` from r4 clears the
drag key in the interaction state, which is a real defect and is kept, but it is **not** the cause of
this ghost — a retained, pinned item is no longer recomposed, so it never observes that state change.

#### Release and validation

- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- The full `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.tabgroups.*` suites pass with 0
  failures.
- `fenix:spotlessKotlinCheck` passes.
- Note: acquiring and releasing the pin cannot be observed in the test harness (it does not appear in
  the semantics tree), so this fix has **no automated test coverage** and needs on-device verification.
- APK: `Fenix-156.0.1-r5-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `8745620AF7EE02A092C64F35C7CFB3F97DB4A649857CF84AE6ED4404FDEFEE0F`.
- Complete corresponding source: [fenix-156.0.1-r5](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r5). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r4

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r3` 相同）。本版本修复标签页列表的拖拽残留
问题，其余内容与 `156.0.1-r3` 相同。

复现：在标签页列表中长按选中多个标签页，再按住拖拽一下，然后把选中的标签页加入群组。此时被拖拽的那个
标签页不会随列表重排，而是停留在原来的屏幕位置。

原因：列表项的拖拽偏移是按**旧布局**计算的（`初始偏移 + 累计偏移 − 当前布局偏移`），渲染时只要状态里
还留着该标签页的 key，就会把它钉在原来的屏幕位置。而清理函数只在 key **从列表中消失**时才重置：

```kotlin
if (draggingItemKey?.let { it !in itemKeys } == true) {
    resetImmediately()
}
```

被拖拽的标签页在加入群组后仍留在列表中（进入群组的是其他标签页），key 没有消失，于是残留的拖拽状态一直
生效，该项就停在原位。

修复：显示项集合一旦变化就重置交互状态，不再要求 key 必须消失。偏移本来就描述旧布局，集合变化后已无意义。
`resetIfItemMissing` 改名并改为无条件重置的 `resetForItemChange()`，列表与网格两种交互状态都同步修改。

这个无条件重置是安全的：实时重排只改顺序、不改集合（HashSet 比较相等，不会触发重置）；拖放放入群组在
释放时才提交，提交完成后集合才变化。

#### 发布与验证

- 新增 4 项回归测试，先确认在修复前失败（被拖拽项残留为 `Active` / key 非空），修复后通过。
- `ReorderableListTest`、`InteractableListTest`、`ReorderableGridTest`、`InteractableGridTest`
  全部通过；`org.mozilla.fenix.tabstray.*` 与 `org.mozilla.fenix.tabgroups.*` 全量通过，0 失败。
- `fenix:spotlessKotlinCheck` 通过。
- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- APK：`Fenix-156.0.1-r4-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`5DAA5ACDA617F67B05C87BF11E106F691E3C8548ED860F91905D4C2EC1A56EDD`。
- 对应完整源码：[fenix-156.0.1-r4](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r4)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r3`). This
release fixes stale drag state in the tab list; everything else is identical to `156.0.1-r3`.

Reproduction: long-press in the tab list to select several tabs, then press and drag briefly, then add
the selected tabs to a group. The dragged tab does not follow the reflow and stays at its original
screen position.

Cause: an item's drag offset is computed against the **previous** layout
(`initialOffset + cumulatedOffset - currentLayoutOffset`), so the renderer pins the item at its old
screen position for as long as the interaction state still holds its key. The reset ran only when a key
**disappeared from the list**:

```kotlin
if (draggingItemKey?.let { it !in itemKeys } == true) {
    resetImmediately()
}
```

The dragged tab survives the grouping (it is other tabs that enter the group), so its key never
disappears and the stale drag state kept pinning it.

Fix: reset the interaction state whenever the displayed item set changes, instead of requiring the key
to disappear. The offsets describe the previous layout and are meaningless afterwards.
`resetIfItemMissing` is renamed to `resetForItemChange` and resets unconditionally, in both the list
and the grid interaction states.

The unconditional reset is safe: a live reorder only changes the order, not the set (equal as a
HashSet, so it does not trigger a reset), and drag-and-drop commits its drop before the store updates
the set.

#### Release and validation

- 4 new regression tests were confirmed to fail before the fix (the dragged item stayed `Active` / the
  key stayed non-null) and pass after it.
- `ReorderableListTest`, `InteractableListTest`, `ReorderableGridTest`, and `InteractableGridTest` all
  pass; the full `org.mozilla.fenix.tabstray.*` and `org.mozilla.fenix.tabgroups.*` suites pass with 0
  failures.
- `fenix:spotlessKotlinCheck` passes.
- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- APK: `Fenix-156.0.1-r4-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `5DAA5ACDA617F67B05C87BF11E106F691E3C8548ED860F91905D4C2EC1A56EDD`.
- Complete corresponding source: [fenix-156.0.1-r4](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r4). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r3

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r2` 相同）。本版本移除盾牌面板其余两个
横幅状态中的狐狸美术资源，其余内容与 `156.0.1-r2` 相同。

盾牌面板横幅共有三种状态，此前全部显示上游的 Mozilla 狐狸插图：

- “%s 正在防护”（已防护）—— 橙色狐狸头 `kit_head_protection_blocker_banner`，已在 `156.0.1-r2` 移除；
- “谨慎使用此网站”（非 HTTPS）—— 橙色狐狸＋紫衣人物＋文件 `protection_panel_not_secure`；
- “已关闭保护”（已关闭跟踪保护）—— 灰色狐狸 `protection_panel_not_protected`。

后两者本次一并移除，插图位置改为纯文本并左对齐。三处插图均为独立 vector，不是底板的一部分；已防护
状态的紫→橙渐变底板由 Compose 绘制，予以保留。

三种状态的图片均已移除后，横幅组件中的 `imageId` 字段与相关图片代码已无任何使用，一并删除，同时删掉
两个已无引用的 drawable。

#### 发布与验证

- `fenix:spotlessKotlinCheck` 通过。
- `ProtectionPanelTest` 8 项全部通过，其中新增 2 项分别覆盖“非 HTTPS”与“已关闭保护”分支（此前这两个
  分支无测试覆盖）。
- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- 已确认签名 APK 的资源表中不再包含 `kit_head_protection_blocker_banner`、
  `protection_panel_not_secure`、`protection_panel_not_protected`。
- APK：`Fenix-156.0.1-r3-arm64-v8a-release.apk`，大小 `131218869` 字节，SHA-256：`B98B3DAB2209699EBE8296DCB4F3680E1372B581A6F420AF9AA6B17E676AAD1E`。
- 对应完整源码：[fenix-156.0.1-r3](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r3)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r2`). This
release removes the fox artwork from the remaining two shield panel banner states; everything else is
identical to `156.0.1-r2`.

The shield panel banner has three states, all of which previously rendered an upstream Mozilla fox
illustration:

- `%s is on guard` (protected) — the orange fox head `kit_head_protection_blocker_banner`, already
  removed in `156.0.1-r2`;
- "Be careful on this site" (not HTTPS) — an orange fox with a purple figure and documents,
  `protection_panel_not_secure`;
- "You turned off protections" — a grey fox, `protection_panel_not_protected`.

The latter two are removed here; their artwork slot becomes plain left-aligned text. All three
illustrations are standalone vectors rather than part of a plate; the protected state's
purple-to-orange gradient plate is drawn by Compose and is kept.

With the images gone from every state, the banner's `imageId` field and the related image code have no
remaining users and are removed, along with the two now-unreferenced drawables.

#### Release and validation

- `fenix:spotlessKotlinCheck` passes.
- All 8 `ProtectionPanelTest` cases pass, including 2 new ones covering the not-HTTPS and
  protections-off branches, which previously had no test coverage.
- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- The signed APK resource table was confirmed to no longer contain
  `kit_head_protection_blocker_banner`, `protection_panel_not_secure`, or
  `protection_panel_not_protected`.
- APK: `Fenix-156.0.1-r3-arm64-v8a-release.apk`, size `131218869` bytes, SHA-256: `B98B3DAB2209699EBE8296DCB4F3680E1372B581A6F420AF9AA6B17E676AAD1E`.
- Complete corresponding source: [fenix-156.0.1-r3](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r3). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r2

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`（与 `156.0.1-r1` 相同）。本版本移除盾牌面板
“Fenix 正在防护”横幅中的小狐狸美术资源，其余内容与 `156.0.1-r1` 相同。

点击地址栏盾牌图标弹出的面板中，“%s 正在防护”横幅会在文案右侧显示上游的 Firefox 狐狸头矢量图
（`kit_head_protection_blocker_banner`）。可见的 Mozilla 狐狸资源不允许出现在 Fenix 面向用户的
界面上。

狐狸是独立的 vector（透明背景，仅狐狸头），横幅底板由 Compose 绘制紫→橙渐变，两者不是同一个美术
资产，因此只移除狐狸，底板保留。该 drawable 已无任何引用，一并删除。

#### 发布与验证

- `fenix:spotlessKotlinCheck` 通过。
- `ProtectionPanelTest` 6 项全部通过，覆盖横幅文案、复数与点击回调，确认移除图片未影响横幅行为与
  无障碍描述。
- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- 已确认签名 APK 的资源表中不再包含 `kit_head_protection_blocker_banner`。
- APK：`Fenix-156.0.1-r2-arm64-v8a-release.apk`，大小 `131247654` 字节，SHA-256：`FACBDC52C7FCF00AD0C7E1C1DDC6D8CD3FEE7E5DEDFC9D977B0688A2743AECB6`。
- 对应完整源码：[fenix-156.0.1-r2](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r2)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE` (unchanged from `156.0.1-r1`). This
release removes the small fox artwork from the shield panel's "is on guard" banner; everything else is
identical to `156.0.1-r1`.

In the panel opened from the shield icon next to the URL, the `%s is on guard` banner rendered the
upstream Firefox fox head vector (`kit_head_protection_blocker_banner`) to the right of the text.
Visible Mozilla fox assets are not allowed on Fenix user-facing surfaces.

The fox is a standalone vector (transparent background, fox head only) while the banner plate is a
purple-to-orange gradient drawn by Compose, so the two are not a single artwork asset. Only the fox is
removed and the plate is kept. The drawable had no remaining references and is deleted as well.

#### Release and validation

- `fenix:spotlessKotlinCheck` passes.
- All 6 `ProtectionPanelTest` cases pass, covering the banner text, plurals, and click callback, which
  confirms that removing the image did not affect the banner behavior or its accessibility description.
- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact
  official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation
  or packaging was performed.
- The signed APK resource table was confirmed to no longer contain `kit_head_protection_blocker_banner`.
- APK: `Fenix-156.0.1-r2-arm64-v8a-release.apk`, size `131247654` bytes, SHA-256: `FACBDC52C7FCF00AD0C7E1C1DDC6D8CD3FEE7E5DEDFC9D977B0688A2743AECB6`.
- Complete corresponding source: [fenix-156.0.1-r2](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r2). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0.1-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_1_RELEASE`。本版本将上游基线从 156.0 更新到 Firefox Android
156.0.1，并把 Fenix 的全部有效改动重新落位到 156.0.1 代码之上。

上游 156.0 到 156.0.1 的增量为 306 个文件、约 1.5 万行新增。合并以 `git apply --3way` 应用上游树
增量，43 个冲突全部集中在 Fenix 的本地化资源 `values-*/strings.xml`，已逐文件解决。候选相对于
Fenix 父提交实际改动 309 个文件，与上游增量规模一致，确认增量已完整落地，而非只改基线标记。

#### 有效 Fenix 改动

- 使用 `github.aenerv7.fenix` application ID、Fenix 名称和兔子品牌；保留必要的 Mozilla/Firefox
  上游与许可证说明；Focus 不在构建范围内。
- 主页、关于页和关于弹层使用透明背景的 Fenix 兔子 wordmark，替换上游的 Firefox wordmark 组件；
  私人浏览解锁页与生物识别解锁页使用 Fenix wordmark 资源。启动器透明前景缩放至 80%。
- 标签页群组：始终以完全展开方式打开群组面板；展开群组复用全部标签页的选择工具栏样式与内容宽度；
  长按群组内标签页派发群组作用域的选择动作，不改变全局标签栏导航行为。
- 展开群组界面自行消费系统返回：有选择时先清空选择，浏览器当前标签页属于该群组时显示该标签页，
  否则折叠群组。手动关闭面板（拖拽、遮罩或把手）始终折叠群组并清空选择，绝不打开标签页。
- 关闭最后一个未分组标签页时，同步从不可变快照和 Lazy 列表交互状态中移除该项，并重置缺失的拖拽键，
  避免残留的标签页仍可见、可选中或可交互。
- 保留上游长按手势序列：不在长按回调中同步切换 `pointerInput` 模式，以免取消进行中的手势。
- 地址栏与搜索建议点击使用当前 `AppStore.searchState.sourceTabId`，保留既有标签页/群组归属、隐私
  模式，以及搜索来源缺失时的新建标签页回退。
- IP Protection 入口保留。已移除密码、自动填充、同步与 Play 商店评分入口；自定义标签页
  “Powered by Fenix” 菜单项使用 Fenix 品牌。
- 已按限时活动政策移除 Sports/世界杯活动；名称恰好重叠的搜索优化设置保留。
- 简体中文为本地维护语言：`values-zh-rCN` 覆盖 `values/strings.xml` 的全部 1789 条字符串与
  `values/arrays.xml` 的全部 5 个数组，缺失数为 0。

#### 本次基线的界面变化

- 新增“无法在此设备上打开文件夹选择器”提示的简体中文翻译（`preferences_downloads_no_folder_picker_available`）。
- 上游移除 `customize_toggle_jump_back_in` 与 `ip_protection_menu_auth_required`，本地化文件同步删除。
- 上游新增 VPN 位置相关的 5 条字符串（最快位置说明、位置不可用说明与错误、推荐位置提示、位置列表
  不可用标题），已全部翻译，品牌名沿用 Fenix。
- 隐私报告通知与最近标签页标题改用上游重组后的注释格式与措辞，去除本地重复条目。
- 保留 Fenix 品牌：凡上游写 Firefox 而本fork写 Fenix 的字符串（fa、hi-rIN、hr、is、sl、sr 六种
  语言），一律沿用 Fenix 文案。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 156.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016185922`
  和上游 `versionName 156.0.1`；未进行本地 GeckoView 编译或打包。
- 发布流程校验官方基线、ABI、99 个 Gecko locale（含 `zh-CN`）、`assets/omni.ja`、Gecko 原生库、
  application ID、版本、签名和校验和。
- `fenix:spotlessKotlinCheck` 通过；`fenix:testDebugUnitTest` 完成 6061 项测试，失败 252 项、
  跳过 1339 项。失败的 27 个测试类全部是 156.0 基线上已失败的同一批（其中 228 项为 Windows
  Glean/JNA 原生库限制），相对上一基线新增失败数为 0。
- 已从签名 APK 的资源表确认新增中文串解析为 `zh-rCN` 中文值（如“无法在此设备上打开文件夹选择器。”）。
- APK：`Fenix-156.0.1-r1-arm64-v8a-release.apk`，大小 `131256412` 字节，SHA-256：`4F7736FE3988107EF0A29E962F67C89BD70731DC62FB9AACF8CFB2361E1174E0`。
- 对应完整源码：[fenix-156.0.1-r1](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r1)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_1_RELEASE`. This release updates the baseline from
156.0 to Firefox Android 156.0.1 and re-applies the complete Fenix change set on top of the 156.0.1
sources.

The upstream 156.0 to 156.0.1 delta spans 306 files and roughly 15k added lines. The upstream tree
delta was applied with `git apply --3way`; all 43 conflicts were confined to the Fenix localization
resources `values-*/strings.xml` and were resolved file by file. The candidate changes 309 files
against its Fenix parent, matching the upstream delta size, which confirms the delta landed in full
rather than only the baseline marker.

#### Effective Fenix changes

- Uses the `github.aenerv7.fenix` application ID, the Fenix name, and the rabbit branding; retains the
  required Mozilla/Firefox upstream and license notices; Focus is out of build scope.
- The home screen, About screen, and About sheet use the transparent-background Fenix rabbit wordmark
  instead of the upstream Firefox wordmark component; the private-browsing unlock and biometric unlock
  screens use Fenix wordmark resources. The launcher foreground is scaled to 80%.
- Tab groups: the group sheet always opens fully expanded; expanded groups reuse the All Tabs selection
  toolbar styling and content width; long-pressing a group tab dispatches the group-scoped selection
  action without changing the global tab-tray navigation behavior.
- The expanded-group screen consumes system Back itself: it clears a non-empty selection first, shows
  the browser tab when the focused tab belongs to the displayed group, and otherwise collapses the
  group. Manual sheet dismissal (drag, scrim, or handle) always collapses the group and clears its
  selection; it never opens a tab.
- Closing the last ungrouped tab removes the item from both the immutable snapshot and the Lazy
  list/grid interaction state immediately and resets missing drag keys, so the removed tab cannot
  remain visible, selected, or interactable.
- The upstream long-press gesture sequence is preserved: the `pointerInput` mode is not switched
  synchronously from the long-press callback, which would cancel the active gesture.
- URL and search suggestion clicks use the current `AppStore.searchState.sourceTabId`, preserving
  existing tab/group membership, private mode, and the new-tab fallback when the search source is
  absent.
- The IP Protection entry point is retained. Password, autofill, sync, and Play Store rating entry
  points are removed; the Custom Tab "Powered by Fenix" menu item uses Fenix branding.
- The Sports/World Cup activity was removed under the limited-time activity policy; search-optimization
  settings whose names merely overlap are retained.
- Simplified Chinese is fork-maintained: `values-zh-rCN` covers all 1789 strings in
  `values/strings.xml` and all 5 arrays in `values/arrays.xml`, with zero missing.

#### User-visible changes from this baseline

- Adds the Simplified Chinese translation for the new "Unable to open the folder picker on this
  device." message (`preferences_downloads_no_folder_picker_available`).
- Upstream removed `customize_toggle_jump_back_in` and `ip_protection_menu_auth_required`; the
  localization files drop them as well.
- Upstream added 5 VPN location strings (fastest-location description, unavailable-location
  description and error, recommended-location notice, and locations-unavailable title); all are
  translated, using the Fenix brand name.
- The privacy report notification and recent tabs header adopt the upstream reorganized comment format
  and wording, removing local duplicates.
- Fenix branding is preserved: where upstream writes Firefox and this fork writes Fenix (the fa, hi-rIN,
  hr, is, sl, and sr locales), the Fenix wording is kept.

#### Release and validation

- Publishes only the `arm64-v8a` APK using the official 156.0.1 multi-locale GeckoView and the exact official `versionCode 2016185922` with upstream `versionName 156.0.1`; no local GeckoView compilation or packaging was performed.
- The release process verifies the official baseline, ABI, all 99 Gecko locales (including `zh-CN`), `assets/omni.ja`, Gecko native libraries, application ID, version, signature, and checksums.
- `fenix:spotlessKotlinCheck` passes; `fenix:testDebugUnitTest` completed 6061 tests with 252 failures and 1339 skipped. All 27 failing test classes are the same set that already failed on the 156.0 baseline (228 of the failures are the Windows Glean/JNA native-library limitation), so there are zero new failures relative to the previous baseline.
- The new Chinese string was confirmed to resolve to a `zh-rCN` Chinese value directly from the signed APK resource table (for example 无法在此设备上打开文件夹选择器。).
- APK: `Fenix-156.0.1-r1-arm64-v8a-release.apk`, size `131256412` bytes, SHA-256: `4F7736FE3988107EF0A29E962F67C89BD70731DC62FB9AACF8CFB2361E1174E0`.
- Complete corresponding source: [fenix-156.0.1-r1](https://github.com/aenerv7/fenix/tree/fenix-156.0.1-r1). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0-r2

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_RELEASE`。本版本补全简体中文，其余内容与 `156.0-r1` 相同。

`156.0-r1` 使用的资源已包含上游 156.0 新增的 38 条面向用户的字符串，但 `values-zh-rCN` 尚无对应
翻译。Android 在缺少翻译时按字符串回退到英文，因此这些条目在中文界面中显示为英文，例如设置中标签页
选项里的 “Enable Tab Groups”。

本次为全部 38 条补齐简体中文翻译，沿用文件既有术语（标签页群组、取消群组、跟踪器、隐私报告、收藏集、
重试）。改动为纯新增，未修改任何现有翻译，并已按 `values/strings.xml` 的顺序插入对应位置。

#### 补齐的界面

- 标签页群组：设置中的启用开关、三点菜单的取消群组、取消群组的确认对话框标题、正文与按钮。
- 标签页操作的无障碍自定义操作：上移、下移、左移、右移标签页。
- PDF 工具：签名、下载、打印、分享的内容描述，以及添加签名对话框的标题、关闭说明、输入提示、清除与添加按钮。
- 隐私报告通知：通知渠道名称与说明，以及有/无跟踪器时的通知标题与正文。
- IP Protection：VPN 关闭状态的标签与说明、位置不可用提示、位置重置提示、位置列表不可用标题、返回按钮说明、免费试用入口。
- 收藏集迁移：主页迁移卡片标题、正文与链接。
- 其他：最近标签页标题、定制主页“继续”、扩展操作失败重试、最深主题、无可用同步设备说明、Firefox Labs 网站隔离说明。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 156.0 多语言 GeckoView，严格沿用官方 `versionCode 2016183650` 和上游 `versionName 156.0`；未进行本地 GeckoView 编译或打包。
- 发布流程校验官方基线、ABI、99 个 Gecko locale（含 `zh-CN`）、`assets/omni.ja`、Gecko 原生库、application ID、版本、签名和校验和。
- `fenix:assembleDebug` 与 `fenix:spotlessKotlinCheck` 通过。
- 资源审计确认 `values/strings.xml` 的 1788 条字符串与 `values/arrays.xml` 的 5 个数组在 `values-zh-rCN` 中均有对应条目，缺失数为 0；复数资源 15 条亦全部覆盖。
- 已将该 APK 安装到 Android 34 x86_64 模拟器并将系统语言设为简体中文：应用正常启动，无 `FATAL EXCEPTION`；从已安装 APK 的资源表逐条确认 38 条字符串均解析为 `zh-rCN` 中文值；界面确认真实显示“搜索”“添加快捷方式”“一起抓跟踪器”“免费试用”等中文文案。
- APK：`Fenix-156.0-r2-arm64-v8a-release.apk`，大小 `131010652` 字节，SHA-256：`C8D3E79B6D307AC219457B70D21419368814F790DEBDD532070DE54105A0FC94`。
- 对应完整源码：[fenix-156.0-r2](https://github.com/aenerv7/fenix/tree/fenix-156.0-r2)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_RELEASE`. This release completes the Simplified
Chinese localization; everything else is identical to `156.0-r1`.

The resources shipped in `156.0-r1` already included 38 new user-visible strings from the 156.0
baseline, but `values-zh-rCN` had no translation for them. Android falls back to English per string
when a translation is missing, so those entries appeared in English in the Chinese UI, for example
"Enable Tab Groups" in the tab settings.

All 38 strings are now translated, reusing the terminology already established in the file
(标签页群组, 取消群组, 跟踪器, 隐私报告, 收藏集, 重试). The change is additive: no existing translation
is modified, and each string is inserted at the position matching its counterpart in
`values/strings.xml`.

#### Surfaces completed

- Tab groups: the settings enable toggle, the three-dot menu ungroup action, and the ungroup confirmation dialog title, body, and button.
- Custom accessibility actions for reordering a tab up, down, left, and right.
- PDF tools: the sign, download, print, and share content descriptions, plus the add-signature dialog title, close description, input placeholder, and clear and add buttons.
- Privacy report notifications: the channel name and description, and the notification headline and body for when trackers have and have not been blocked.
- IP Protection: the VPN-off label and description, the unavailable-location label, the location-reset snackbar, the locations-unavailable title, the back button description, and the free-trial entry point.
- Collections migration: the homepage migration card title, message, and link.
- Miscellaneous: the recent tabs header, the customize-homepage continue toggle, the add-on failure retry action, the darkest theme name, the no-sync-devices description, and the Firefox Labs website isolation description.

#### Release and validation

- Publishes only the `arm64-v8a` APK using the official 156.0 multi-locale GeckoView and the exact official `versionCode 2016183650` with upstream `versionName 156.0`; no local GeckoView compilation or packaging was performed.
- The release process verifies the official baseline, ABI, all 99 Gecko locales (including `zh-CN`), `assets/omni.ja`, Gecko native libraries, application ID, version, signature, and checksums.
- `fenix:assembleDebug` and `fenix:spotlessKotlinCheck` pass.
- A resource audit confirms that all 1788 strings in `values/strings.xml` and all 5 arrays in `values/arrays.xml` now have a `values-zh-rCN` entry, with zero missing; all 15 plurals are covered as well.
- The APK was installed on an Android 34 x86_64 emulator with the system language set to Simplified Chinese: the app launched with no `FATAL EXCEPTION`, all 38 strings were confirmed to resolve to `zh-rCN` Chinese values directly from the installed APK resource table, and the UI was confirmed to display Chinese text such as 搜索, 添加快捷方式, 一起抓跟踪器, and 免费试用.
- APK: `Fenix-156.0-r2-arm64-v8a-release.apk`, size `131010652` bytes, SHA-256: `C8D3E79B6D307AC219457B70D21419368814F790DEBDD532070DE54105A0FC94`.
- Complete corresponding source: [fenix-156.0-r2](https://github.com/aenerv7/fenix/tree/fenix-156.0-r2). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 156.0-r1

### 中文

官方上游基线：`FIREFOX-ANDROID_156_0_RELEASE`。本版本将上游基线更新到 Firefox Android 156.0，并把
Fenix 的全部有效产品改动重新落位到 156.0 代码之上。

上游 155.0.1 到 156.0 的增量为约 1.67 万个文件。此前一次 156.0-r1 候选版本必须撤回：它的合并提交
只改动了基线标记文件，源码仍停留在 155.0.1，而版本说明与 GeckoView 二进制却按 156.0 声明，导致打开即
崩溃。本次重新合并后，候选相对于 Fenix 父提交实际改动约 1.67 万个文件，并已逐项校验。

#### 有效 Fenix 改动

- 使用 `github.aenerv7.fenix` application ID、Fenix 名称和兔子品牌，保留必要的 Mozilla/Firefox
  上游与许可证说明；Focus 不在构建范围内。
- 主页、关于页和关于弹层使用透明背景的 Fenix 兔子 wordmark，替换上游的 Firefox wordmark 组件；
  私人浏览解锁页与生物识别解锁页使用 Fenix wordmark 资源。启动器透明前景缩放至 80%，圆形与
  monochrome 图标沿用同一兔子前景。
- 补全简体中文和官方 Android Gecko 多语言资源；关于页、更新链接、搜索组件、启动器和 Fenix Labs
  使用 Fenix 品牌；关于页保留本地化的维护者及上游署名，显示第 1 次修改，但不改变 Android 包版本。
- 搜索小组件保持横向预览并独立预留图标、文字和麦克风区域，新建标签按钮使用兔子图标而非动态应用图标。
- 移除密码、地址、信用卡等个人信息管理入口、自动填充服务、自动填充配置和默认同步范围；同步设置只保留
  书签、历史和标签页。
- 移除 Google Play 评分集成、评分提示中间件、自定义评分弹层及其遥测，移除 Play 商店相关依赖与设置项；
  设置搜索索引相应移除自动填充和登录条目。
- 移除自定义标签页菜单与主菜单中的密码入口；移除主页 Firefox wordmark 组件及其测试。
- 保留已结束的 Sports/World Cup 活动移除结果；限时活动的状态、逻辑、测试、字符串和专用资源保持移除，
  保留无关的同名搜索设置。
- 保留 IP Protection 入口，设置、主菜单、引导、状态与位置选择保持接通，并采用 156.0 的代理激活动画状态。
- 群组标签页打开链接默认留在原群组，支持群组范围多选、移出、删除撤销和空群组恢复；群组工具栏、菜单、
  返回行为和拖拽状态保持正确。
- 链接菜单支持在当前群组或新群组打开；可配置工具栏快捷方式创建的新标签保留群组关系，部分删除撤销恢复
  成员关系，全部删除撤销恢复空群组。
- 从群组标签页进入“全部标签页”时自动展开并定位到当前标签；群组弹层始终跳过半高状态直接全高打开。
- 系统返回优先取消标签页或群组的长按选择并关闭对应工具栏；无选择时，若聚焦标签属于当前展开群组则显示
  该标签，否则收起群组；手动收起群组只关闭群组并清除选择，不打开标签页。
- 关闭最后一个非群组标签页时清理快照、列表固定项和拖拽状态；新建标签页工具栏和搜索组件在手机、平板、
  横竖屏保持可用。
- URL 和搜索建议点击沿用当前搜索来源标签，来源仍存在时保留群组关系，来源缺失或已关闭时才新建标签。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 156.0 多语言 GeckoView，严格沿用官方 `versionCode 2016183650`
  和上游 `versionName 156.0`；未进行本地 GeckoView 编译或打包。
- 发布流程校验官方基线、ABI、99 个 Gecko locale（含 `zh-CN`）、`assets/omni.ja`、Gecko 原生库、
  application ID、版本、签名和校验和；APK Signature Scheme v2 与 v3 均通过。
- `fenix:compileDebugKotlin`、`fenix:spotlessKotlinCheck`、`fenix:testDebugUnitTest` 的测试源码编译与
  `fenix:assembleDebug` 通过。156.0 用 Spotless/ktfmt 取代 ktlint，全树已按新格式化规则统一。
- `fenix:testDebugUnitTest` 执行 6057 项测试，253 项失败。其中 229 项为已记录的 Windows Glean/JNA
  原生库限制，其余为 Windows 环境的 Robolectric DataStore 重命名、SQLite 路径与路径分隔符差异。设置搜索
  索引回归已修复，相关测试通过。无失败项可归因于本次合并。
- 已将该 Release APK 安装到 Android 34 x86_64 模拟器（arm64-v8a 转译）并实际启动：`HomeActivity`
  处于 resumed 且可见，进程持续存活，无 `FATAL EXCEPTION`；GeckoView 引擎正常初始化并上报遥测。
  界面确认显示兔子 wordmark、“Fenix”名称、搜索栏、“You're protected”保护状态与标签计数，Fenix
  品牌与 156.0 代码均生效。
- 全量文档 gate 通过：`Failures: 0`、`Known Failures: 443`、`build succeeded`，未新增警告屏蔽规则。
- APK：`Fenix-156.0-r1-arm64-v8a-release.apk`，大小 `131010652` 字节，SHA-256：`4435B8708E934F136853B5BF5D5A67AFC07B3BB27372448D069D306DFBAA7980`。
- 对应完整源码：[fenix-156.0-r1](https://github.com/aenerv7/fenix/tree/fenix-156.0-r1)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_156_0_RELEASE`. This release updates the baseline to
Firefox Android 156.0 and re-applies every effective Fenix product change on top of the 156.0 sources.

The 155.0.1 to 156.0 upstream delta spans about 16.7k files. An earlier 156.0-r1 candidate had to be
withdrawn: its merge commit changed only the baseline marker, leaving the sources on 155.0.1 while the
release notes and GeckoView binaries declared 156.0. That mismatch crashed the app on startup. The
replacement merge changes about 16.7k files relative to the Fenix parent and each item was verified.

#### Effective Fenix changes

- Uses the `github.aenerv7.fenix` application ID, Fenix name, and rabbit branding while retaining
  required Mozilla/Firefox upstream and licensing references; Focus is outside the build scope.
- Home, About, and the About dialog use the transparent Fenix rabbit wordmark in place of upstream's
  Firefox wordmark composables; the private-browsing unlock screen and biometric unlock screen use
  Fenix wordmark resources. The transparent launcher foreground is scaled to 80%, and the round and
  monochrome icons reuse the same rabbit foreground.
- Completes Simplified Chinese and official Android Gecko locale resources; the About screen, update
  links, search widget, launcher, and Fenix Labs use Fenix branding. About retains localized
  maintainer/upstream attribution and displays modification number 1 without changing Android package
  versions.
- The search widget keeps a horizontal preview with separate icon, text, and microphone areas, and its
  new-tab button uses the rabbit icon instead of the dynamic app icon.
- Removes management entry points, the autofill service, autofill configuration, and default sync
  scope for passwords, addresses, credit cards, and other personal data; sync settings retain only
  bookmarks, history, and tabs.
- Removes Google Play rating integration, the review-prompt middleware, the custom review-prompt
  bottom sheet and its telemetry, the Play Store dependency and settings entries; the settings search
  index consequently drops the autofill and logins entries.
- Removes the passwords entry points from the Custom Tab menu and the main menu, and removes the home
  Firefox wordmark component and its tests.
- Keeps the retired Sports/World Cup activity removed: its state, logic, tests, strings, and dedicated
  assets stay out, while unrelated similarly named search settings remain.
- Keeps the IP Protection entry point, with settings, main menu, onboarding, state, and location
  selection wired, and adopts the 156.0 proxy-activation animation state.
- Keeps grouped-tab links in their group by default and supports group-scoped selection, remove,
  delete undo, and empty-group restoration; group toolbars, menus, Back behavior, and drag state
  remain consistent.
- Link menus support opening in the current or a new group. New tabs from the configurable toolbar
  shortcut retain their group relationship; partial-delete undo restores membership, and undo after
  deleting all members restores the group.
- Opening All Tabs from a grouped tab expands and locates the current tab; group sheets always skip
  the half-expanded state and open fully.
- System Back first clears non-empty tab/group selection and its toolbar. With no selection, it shows
  the focused tab if that tab belongs to the expanded group, or collapses the group otherwise; manual
  dismissal only collapses the group and clears selection, without opening a tab.
- Clearing the last ungrouped tab removes its snapshot, pinned list item, and drag state; the group
  new-tab toolbar and search widget remain usable on phones, tablets, portrait, and landscape.
- URL and search suggestion clicks use the current search source tab, preserving its group when the
  source still exists and only creating a new tab when the source is missing or closed.

#### Release and validation

- Publishes only the `arm64-v8a` APK using the official 156.0 multi-locale GeckoView and the exact
  official `versionCode 2016183650` with upstream `versionName 156.0`; no local GeckoView compilation
  or packaging was performed.
- The release process verifies the official baseline, ABI, all 99 Gecko locales (including `zh-CN`),
  `assets/omni.ja`, Gecko native libraries, application ID, version, signature, and checksums; APK
  Signature Scheme v2 and v3 both pass.
- `fenix:compileDebugKotlin`, `fenix:spotlessKotlinCheck`, the `fenix:testDebugUnitTest` test-source
  compilation, and `fenix:assembleDebug` pass. Version 156.0 replaces ktlint with Spotless/ktfmt, and
  the whole tree was normalized to the new formatting rules.
- `fenix:testDebugUnitTest` ran 6057 tests with 253 failures. 229 are the documented Windows
  Glean/JNA native-library limitation; the remainder are Windows-environment Robolectric DataStore
  rename, SQLite path, and path-separator differences. The settings search index regression was fixed
  and its tests now pass. No failure is attributable to this merge.
- The release APK was installed on an Android 34 x86_64 emulator (arm64-v8a translation) and actually
  launched: `HomeActivity` was resumed and visible, the process stayed alive with no
  `FATAL EXCEPTION`, and the GeckoView engine initialized and reported telemetry normally. The UI was
  confirmed to show the rabbit wordmark, the "Fenix" name, the search bar, the "You're protected"
  status, and the tab counter, so both Fenix branding and 156.0 code are in effect.
- The full documentation gate passes: `Failures: 0`, `Known Failures: 443`, `build succeeded`, with no
  new warning suppression rules.
- APK: `Fenix-156.0-r1-arm64-v8a-release.apk`, size `131010652` bytes, SHA-256: `4435B8708E934F136853B5BF5D5A67AFC07B3BB27372448D069D306DFBAA7980`.
- Complete corresponding source: [fenix-156.0-r1](https://github.com/aenerv7/fenix/tree/fenix-156.0-r1). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 155.0.1-r8

### 中文

官方上游基线：`FIREFOX-ANDROID_155_0_1_RELEASE`。本版本修复自定义标签页菜单的品牌图标，沿用 Firefox Android 155.0.1
上游修订，并保留 Fenix 相对于该基线的全部有效产品改动。

#### 有效 Fenix 改动

- 将自定义标签页菜单中「由 Fenix 驱动」左侧的 Firefox 图标替换为现有透明背景 Fenix 兔子图标；顶部和底部工具栏布局均使用相同资源，保留原有尺寸、间距和本地化文字。

- 修复点击地址栏网址或搜索建议时在群组外新建标签的问题：改用本次搜索的实时来源标签，来源仍存在时在原标签加载并保留群组关系；来源缺失或已关闭时才按原规则新建，保留隐私模式和主页作为新标签的设置行为。

- 使用 `github.aenerv7.fenix` application ID、Fenix 名称和兔子品牌，保留必要的 Mozilla/Firefox 上游与许可证说明；Focus 不在构建范围内。
- 补全简体中文和官方 Android Gecko 多语言资源；关于页、更新链接、搜索组件、启动器和 Fenix Labs 使用 Fenix 品牌。
- 启动器透明前景缩放至 80%；应用内徽标无背景，主页和关于页显示 Fenix wordmark。搜索小组件保持横向预览并独立预留图标、文字和麦克风区域；默认浏览器提示移除 Mozilla 图片及占位，关闭按钮右侧居中；Labs 欢迎横幅仅保留文字，空状态保留独立徽标。
- 关于页保留本地化的维护者及上游署名，支持、隐私与权利、更新链接指向 Fenix 项目；显示第 8 次修改，但不改变 Android 包版本。移动书签根目录显示为“移动收藏夹”。
- 移除密码、地址、信用卡等个人信息管理入口、自动填充服务和默认同步范围；移除 Google Play 评分集成及已结束的 Sports/World Cup 活动。
- 同时移除相关快捷方式、Intent、设置索引、后台初始化和维护，禁用登录自动填充；移除评分提示、SDK、回退及相关遥测。限时活动的状态、逻辑、测试、字符串和专用资源一并移除，保留无关的同名搜索设置。
- 保留 IP Protection 入口，默认完成首次引导，并维持 Fenix 的隐私、商店和设置裁剪策略。
- IP Protection 的设置、主菜单、引导、状态与位置选择保持接通；移除已无生产引用的旧 PWA 第三次访问安装引导。
- 群组标签页打开链接默认留在原群组，支持群组范围多选、移出、删除撤销和空群组恢复；群组工具栏、菜单、返回行为和拖拽状态保持正确。
- 链接菜单支持在当前群组或新群组打开；可配置工具栏快捷方式创建的新标签及后续网址或搜索保留群组关系，主页提交在当前标签页完成。部分删除撤销恢复成员关系，全部删除撤销恢复空群组。
- 群组多选工具栏与内容宽度对齐，处理系统栏内边距、明暗主题、菜单方向、层级和动画；保留上游持续长按拖拽时序，不在手势回调中同步切换交互模式。使用上游顶部新建标签按钮，移除重复浮动按钮。
- 从群组标签页进入“全部标签页”时自动展开并定位到当前标签；群组弹层始终跳过半高状态直接全高打开，不再依据窗口尺寸或标签数量计算初始高度。
- 自动展开不播放打开动画，手动打开保留动画；把独立标签加入群组后保持目标群组可见且正确选中。
- 系统返回优先取消标签页或群组的长按选择并关闭对应工具栏；无选择时，若聚焦标签属于当前展开群组则显示该标签，否则收起群组；全部标签页根页直接显示聚焦标签。手动收起群组只关闭群组并清除选择，不打开标签页。群组内部在无选择时也接收系统返回事件。
- 关闭最后一个非群组标签页时清理快照、列表固定项和拖拽状态；新建标签页工具栏和搜索组件在手机、平板、横竖屏保持可用。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 155.0.1 多语言 GeckoView，严格沿用官方 `versionCode 2016182530`；未进行本地 GeckoView 编译或打包。
- 发布流程校验官方基线、ABI、99 个 Gecko locale（含 `zh-CN`）、`assets/omni.ja`、Gecko 原生库、application ID、版本、签名和校验和。
- `fenix:ktlint`、Release 构建及 lintVital 通过。已核对 Release 编译产物中两种工具栏布局均调用 Fenix 品牌组件，并检查最终 APK 的兔子资源、包名、版本、ABI、签名及校验和。本次仅替换图标，未新增或重跑单元测试；当前未连接 Android 设备，未做真机或模拟器界面验证。`mach try auto` 因缺少 Mozilla Auth0 登录授权未启动远端 CI，不计为通过。
- 本次不变更上游基线，沿用既有全量文档基线检查；本次启用 autodoc 的 Fenix 文档构建退出码 0、`Failures: 0`、`Known Failures: 15`，未新增警告屏蔽规则。
- APK：`Fenix-155.0.1-r8-arm64-v8a-release.apk`，大小 `130793410` 字节，SHA-256：`A722C2D351086A9572E0E641BCDE7BA334B039587E4B66F4C85936B63EC89A7D`。
- 对应完整源码：[fenix-155.0.1-r8](https://github.com/aenerv7/fenix/tree/fenix-155.0.1-r8)。Fenix 是非官方独立修改版，不受 Mozilla 赞助或背书；维护与支持由本项目提供。保留 MPL 2.0 和第三方许可；Firefox 是 Mozilla Foundation 的商标。
- `.idsig` 仅保留本地校验和重签名使用，不作为 GitHub Release 资产；Windows Glean 原生库限制仍需 Linux 或 CI 覆盖。

### English

Official upstream baseline: `FIREFOX-ANDROID_155_0_1_RELEASE`. This release fixes Custom Tab menu
branding while retaining the Firefox Android 155.0.1 baseline and every effective Fenix product
change relative to that baseline.

#### Effective Fenix changes

- Replaces the Firefox icon beside Powered by Fenix in the Custom Tab menu with the existing transparent Fenix rabbit. Top and bottom toolbar layouts share the same resource and retain the existing size, spacing, and localized text.

- Fixes URL/search suggestion clicks creating an ungrouped tab by using the current search source. Suggestions load in the existing source tab and preserve its group when the source still exists; missing or closed sources retain the new-tab fallback, with private mode and homepage-as-new-tab behavior preserved.

- Uses the `github.aenerv7.fenix` application ID, Fenix name, and rabbit branding while retaining required Mozilla/Firefox upstream and licensing references; Focus is outside the build scope.
- Completes Simplified Chinese and official Android Gecko locale resources; the About screen, What's New link, search widget, launcher, and Fenix Labs use Fenix branding.
- Scales the transparent launcher foreground to 80%; in-app marks are background-free, and home/About show the Fenix wordmark. The search widget keeps a horizontal preview with separate icon, text, and microphone areas. The default-browser prompt removes Mozilla artwork and its reserved space and centers the close button on the right. The Labs welcome banner is text-only, with a dedicated mark in its empty state.
- About retains localized maintainer/upstream attribution and points support, privacy/rights, and update links to Fenix. It displays modification number 8 without changing Android package versions. The mobile bookmarks root uses the Simplified Chinese label "移动收藏夹".
- Removes management entry points, autofill service, and default sync scope for passwords, addresses, credit cards, and other personal data; removes Google Play rating integration and the finished Sports/World Cup activity.
- Also removes related shortcuts, intents, settings indexing, background initialization and maintenance, and disables login autofill. Removes review prompts, SDK, fallbacks, and related telemetry. The retired activity's state, logic, tests, strings, and dedicated assets are removed while unrelated similarly named search settings remain.
- Keeps the IP Protection entry point, marks new installations onboarding-complete, and preserves Fenix privacy, store, and settings reductions.
- IP Protection settings, main menu, onboarding, status, and location picker remain connected. Removes the obsolete, unreferenced third-visit PWA installation onboarding.
- Keeps grouped-tab links in their group by default and supports group-scoped selection, remove, delete undo, and empty-group restoration; group toolbars, menus, Back behavior, and drag state remain consistent.
- Link menus support opening in the current or a new group. New tabs from the configurable toolbar shortcut and subsequent URLs/searches retain their group relationship; homepage submissions stay in the current tab. Partial-delete undo restores membership, and undo after deleting all members restores the group.
- The group selection toolbar matches content width and handles system-bar insets, light/dark themes, menu direction, layering, and animation. Preserves upstream continued long-press dragging without switching interaction mode synchronously in gesture callbacks. Uses the upstream top-toolbar new-tab action and removes the duplicate floating button.
- Opening All Tabs from a grouped tab expands and locates the current tab; group sheets always skip the half-expanded state and open fully, with no window-size or tab-count height calculation.
- Automatic group expansion skips the opening animation, while manual opening retains it. Moving a standalone tab into a group keeps the destination visible and correctly selected.
- System Back first clears non-empty tab/group selection and its toolbar. With no selection, it shows the focused tab if that tab belongs to the expanded group, or collapses the group otherwise; root Back shows the focused tab. Manual dismissal only collapses the group and clears selection, without opening a tab. Group content handles system Back even with no selection.
- Clearing the last ungrouped tab removes its snapshot, pinned list item, and drag state; the group new-tab toolbar and search widget remain usable on phones, tablets, portrait, and landscape.

#### Release and validation

- Publishes only the `arm64-v8a` APK using the official 155.0.1 multi-locale GeckoView and exact official `versionCode 2016182530`; no local GeckoView compilation or packaging was performed.
- The release process verifies the official baseline, ABI, all 99 Gecko locales (including `zh-CN`), `assets/omni.ja`, Gecko native libraries, application ID, version, signature, and checksums.
- `fenix:ktlint`, the Release build, and lintVital passed. Release bytecode confirms both toolbar layouts call the Fenix-branded component; the final APK rabbit resource, package name, version, ABI, signature, and checksum were checked. This icon-only change adds no tests and does not rerun unit tests. No Android device was connected, so no physical-device or emulator UI verification was performed. `mach try auto` could not start remote CI without Mozilla Auth0 authorization and is not counted as passing.
- The upstream baseline is unchanged and retains the existing full documentation baseline gate. The autodoc-enabled Fenix documentation build for this revision exited 0 with `Failures: 0` and `Known Failures: 15`; no warning suppression rules were added.
- APK: `Fenix-155.0.1-r8-arm64-v8a-release.apk`, size `130793410` bytes, SHA-256: `A722C2D351086A9572E0E641BCDE7BA334B039587E4B66F4C85936B63EC89A7D`.
- Complete corresponding source: [fenix-155.0.1-r8](https://github.com/aenerv7/fenix/tree/fenix-155.0.1-r8). Fenix is an independent unofficial modified build, not sponsored or endorsed by Mozilla; this project provides maintenance and support. MPL 2.0 and third-party licenses are retained; Firefox is a trademark of the Mozilla Foundation.
- `.idsig` is retained locally for verification and re-signing and is not a GitHub Release asset; the Windows Glean native-library limitation still requires Linux or CI coverage.

## 155.0-r14

### 中文

官方上游基线：`FIREFOX-ANDROID_155_0_RELEASE`

以下为 r14 最终版本相对于该官方基线的全部有效 Fenix 修改；不包含后来已撤销的中间实现。

#### 品牌、版本与项目链接

- 将 Android 应用 ID 改为 `github.aenerv7.fenix`，产品名称改为 Fenix，并移除上游版本名称中的 `-default` 后缀；Focus 不在本项目的构建和发布范围内。
- 在启动器、启动画面、主页、关于页面、Gecko About 页面和 favicon 中使用 Fenix 兔子品牌；启动器前景采用透明画布并缩放至原尺寸的 80%，避免图标过大。
- 将打包 Android 语言中面向用户的 Firefox 产品名称替换为 Fenix，同时保留上游来源、许可证和兼容性说明中的必要 Mozilla/Firefox 引用。
- “关于 Fenix”保留对 aenerv7@GitHub、Mozilla 和 Firefox 上游源码的本地化署名；支持链接指向项目 GitHub，隐私声明与权利链接指向 Fenix 项目文档，“更新内容”使用 Fenix 名称。
- “关于 Fenix”在上游版本信息后显示当前第 14 次修改。`r14` 仅作为显示和发布元数据，不改变上游 `versionName 155.0` 或 arm64-v8a 的 `versionCode 2016180970`。

#### 本地化与隐私裁剪

- 补全稳定版使用的简体中文资源，包括标签页群组操作和标签，以及将移动端书签根目录显示为“移动收藏夹”。
- 打包完整的官方 Android Gecko 语言集，使 WebExtension 和 Gecko 界面使用所选应用语言而不是回退到 `en-US`；本次 APK 已验证 99 个 Gecko locale，包括 `zh-CN`。
- 移除密码、地址和信用卡等个人信息的管理入口、快捷方式、Intent、设置索引、后台初始化与维护，以及 Android 自动填充服务和相关活动。
- 禁用登录信息自动填充，并从默认同步范围中移除密码、地址和信用卡数据及其设置项。
- 保留并接通内置 VPN（IP Protection）的设置、主菜单、引导提示、状态反馈和位置选择入口，确保上游布局更新后 Fenix 的入口仍可用。

#### 首次使用、商店与限时功能

- 新安装默认视为已完成首次引导，直接使用默认配置启动；移除已无生产引用的旧 PWA 第三次访问安装引导对话框。
- 移除 Google Play 评分入口、自动评价提示、Play Review SDK、商店回退逻辑及相关评分遥测。
- 按限时活动策略完整移除已结束的 Sports/World Cup 功能，包括入口、状态、业务逻辑、测试、字符串、旗帜和专用图片，同时保留名称相似但无关的搜索设置。

#### 标签页与群组

- 群组标签页打开的链接默认留在原群组；链接菜单可选择在当前群组打开或新建群组。
- 可配置工具栏快捷方式创建的新标签页保留在当前群组，随后提交的网址或搜索也保留群组关系；主页中的网址和搜索在当前标签页提交。
- 群组展开页支持群组范围的多选和“移出群组”，部分删除撤销可恢复成员关系，删除全部标签页后的撤销可恢复被清空的群组。
- 群组选择工具栏与内容宽度对齐，并正确处理层级、系统栏内边距、明暗主题、菜单位置和返回操作；第一次返回只退出选择状态，不会同时收起群组。
- 使用上游群组顶部工具栏的新建标签页按钮并保证其在手机、平板和横竖屏均可见，移除重复的 Fenix 浮动按钮。
- 将独立标签页加入群组后保持目标群组可见并正确选中；进入“全部标签页”时自动展开所选标签页所在群组并滚动到所选标签页，自动展开不播放打开动画。
- 关闭最后一个非群组标签页时同步清理数据快照、Lazy 列表固定项和拖拽状态，避免残留不可操作的旧条目。
- 修复群组内及“全部标签页”中的长按拖拽状态，在持续拖动期间保留正确的选择与重排状态，不再因同步切换交互模式而取消手势。
- 修复从群组内标签页打开“全部标签页”时群组弹层错误回弹到半高的问题；现在会根据最新群组内容保持正确的全展开状态。
- 群组弹层现在始终跳过半高状态并直接全高打开；移除按窗口尺寸和标签数量决定初始高度的无效逻辑。

#### 界面与兔子资源

- 搜索小组件的运行时图标、布局和系统添加预览统一使用无背景 Fenix 兔子；添加预览恢复为横向长条搜索框，左侧兔子放大且不遮挡搜索文字或麦克风区域。
- 移除默认浏览器提示中的 Mozilla 图片及其占位，将关闭按钮调整到右侧垂直居中。
- Fenix 实验室空状态使用无背景兔子资源；顶部欢迎提示仅保留文字，移除右侧兔子图标。

#### 发布与验证

- 仅发布 `arm64-v8a` APK，使用官方 155.0 多语言 GeckoView 组装，并严格沿用官方 arm64-v8a `versionCode 2016180970`。
- 发布流程校验官方基线、ABI、99 个 locale、`assets/omni.ja`、`libmozglue.so`、`libxul.so`、应用 ID、版本、APK Signature Scheme v2/v3、文件大小和 SHA-256。
- 定向标签页群组、标签页托盘、搜索小组件和 Fenix 实验室回归覆盖已在相应修订中通过；r14 另通过 `fenix:ktlintFormat`、`fenix:ktlint`、`fenix:compileDebugKotlin` 和目标单元测试任务。受 Windows Application Services 原生库限制的 Glean 测试会在本机跳过，仍需由 Linux 或 CI 覆盖。
- 发布资产为 `Fenix-155.0-r14-arm64-v8a-release.apk`，大小 `130818099` 字节，SHA-256 为 `E1AD8C6BC0A49B8417230748569285C01E50C13B06F3096F818E2425503237F5`。
- `.idsig` 仅保留本地用于校验，不作为 GitHub Release 资产发布。

### English

Official upstream baseline: `FIREFOX-ANDROID_155_0_RELEASE`

The following is the complete set of effective Fenix changes in the final r14 build relative to that official baseline; intermediate implementations that were later reverted are excluded.

#### Branding, version, and project links

- Changed the Android application ID to `github.aenerv7.fenix`, renamed the product to Fenix, and removed the upstream `-default` version-name suffix. Focus is outside this project's build and release scope.
- Uses Fenix rabbit branding for the launcher, splash screen, homepage, About screen, Gecko About page, and favicons. The launcher foreground uses a transparent canvas with the rabbit scaled to 80% to avoid an oversized icon.
- Replaced user-facing Firefox product-name text in packaged Android locales with Fenix while preserving required Mozilla/Firefox references in upstream-source, licensing, and compatibility text.
- The About Fenix screen keeps localized attribution to aenerv7@GitHub, Mozilla, and the upstream Firefox source. Support links to the project GitHub repository, privacy and rights link to the Fenix project documentation, and What's New uses the Fenix name.
- About Fenix displays modification number 14 after the upstream version. `r14` is display and release metadata only and does not change upstream `versionName 155.0` or the arm64-v8a `versionCode 2016180970`.

#### Localization and privacy reductions

- Filled missing Simplified Chinese resources used by the stable build, including tab-group actions and labels, and displays the mobile bookmarks root as “移动收藏夹”.
- Packages the complete official Android Gecko locale set so WebExtension and Gecko UI follow the selected application language instead of falling back to `en-US`; this APK verifies 99 Gecko locales, including `zh-CN`.
- Removed management entry points, shortcuts, intents, settings indexing, background initialization and maintenance for passwords, addresses, credit cards, and other personal information, along with the Android autofill service and its activities.
- Disabled login autofill and removed passwords, addresses, and credit cards plus their settings from the default sync scope.
- Kept and reconnected the built-in VPN (IP Protection) settings, main-menu entry, onboarding prompt, status feedback, and location picker so the Fenix entry points remain available after the upstream layout update.

#### First use, store integration, and limited-time features

- New installations default to onboarding complete and start with the default configuration. The obsolete, unreferenced third-visit PWA installation onboarding dialog was also removed.
- Removed the Google Play rating entry, automatic review prompts, Play Review SDK, store fallbacks, and related rating telemetry.
- Fully removed the finished Sports/World Cup feature under the limited-time activity policy, including entry points, state, business logic, tests, strings, flags, and dedicated artwork, while retaining unrelated search settings with similar names.

#### Tabs and tab groups

- Links opened from a grouped tab remain in that group by default; link menus can open in the current group or create a new group.
- New tabs created by the configurable toolbar shortcut remain in the current group, and subsequent URL or search submissions retain that group relationship; homepage URL and search submissions stay in the current tab.
- Expanded groups support group-scoped multi-selection and Remove from group. Undo restores membership after partial deletion and restores an emptied group after all its tabs are deleted.
- The group selection toolbar matches the content width and correctly handles layering, system-bar insets, light/dark themes, menu placement, and Back. The first Back exits selection without also collapsing the group.
- Uses the upstream group-toolbar new-tab action and keeps it visible on phones, tablets, portrait, and landscape, with the duplicate Fenix floating action removed.
- After moving a standalone tab into a group, the target group remains visible and correctly selected. Entering All Tabs automatically expands the selected tab's group and scrolls to the selected tab without playing the opening animation.
- Closing the last ungrouped tab clears the data snapshot, pinned Lazy-list item, and drag state together so no stale, non-interactive row remains.
- Fixed long-press drag state in expanded groups and All Tabs so selection and reordering remain valid during continued dragging instead of the gesture being cancelled by a synchronous interaction-mode change.
- Fixed the group sheet snapping back to half-expanded when All Tabs is opened from a grouped tab; the latest group contents now determine whether the sheet stays fully expanded.
- Group sheets now always skip the half-expanded state and open fully; the obsolete window-size and tab-count height policy has been removed.

#### UI and rabbit assets

- The search widget runtime icon, layouts, and system add-widget preview consistently use the background-free Fenix rabbit. The add preview is a horizontal search bar with a larger rabbit on the left that does not cover the search text or microphone area.
- Removed Mozilla artwork and its reserved space from the default-browser prompt, with the close button vertically centered at the right edge.
- Fenix Labs uses the background-free rabbit for its empty state; the top welcome banner keeps only its text and no longer shows a rabbit on the right.

#### Release and validation

- Publishes only the `arm64-v8a` APK, assembled with the official 155.0 multi-locale GeckoView, and strictly preserves official arm64-v8a `versionCode 2016180970`.
- The release process verifies the official baseline, ABI, all 99 locales, `assets/omni.ja`, `libmozglue.so`, `libxul.so`, application ID, version, APK Signature Schemes v2/v3, file size, and SHA-256.
- Focused tab-group, tab-tray, search-widget, and Fenix Labs regression coverage passed in the relevant revisions. r14 also passed `fenix:ktlintFormat`, `fenix:ktlint`, `fenix:compileDebugKotlin`, and the targeted unit-test tasks. Glean tests affected by missing Windows Application Services native libraries are skipped locally and still require Linux or CI coverage.
- The release asset is `Fenix-155.0-r14-arm64-v8a-release.apk`, size `130818099` bytes, SHA-256 `E1AD8C6BC0A49B8417230748569285C01E50C13B06F3096F818E2425503237F5`.
- `.idsig` is retained locally for verification and is not published as a GitHub Release asset.

## 155.0-r11

### 中文

上游基线：`FIREFOX-ANDROID_155_0_RELEASE`

#### 标签页与群组

- 修复标签页长按拖拽过程中选择模式被同步清除的问题，长按后继续拖拽时保持正确的选择和重排状态。
- 保留上游长按手势序列，避免在手势回调中同步切换交互模式导致拖拽被取消。

#### 发布与验证

- 仅发布 `arm64-v8a` 架构 APK，严格沿用上游 `versionCode 2016180970`。
- 使用官方 155.0 多语言 GeckoView 组装，校验基线、ABI、完整 locale 集、`omni.ja`、Gecko 原生库、应用 ID、签名和校验和后再发布。
- `.idsig` 仅保留本地用于校验，不作为 GitHub Release 资产发布。

### English

Upstream baseline: `FIREFOX-ANDROID_155_0_RELEASE`

#### Tabs and groups

- Fixed selection mode being cleared while dragging a tab after a long press; selection and reordering now remain in the correct state throughout the gesture.
- Preserved the upstream long-press gesture sequence so changing interaction mode from a gesture callback cannot cancel the active drag.

#### Release and validation

- Publishes only the `arm64-v8a` APK and strictly preserves upstream `versionCode 2016180970`.
- Assembles the release with the official 155.0 multi-locale GeckoView and verifies the baseline, ABI, complete locale set, `omni.ja`, Gecko native libraries, application ID, signature, and checksums before publishing.
- `.idsig` is retained locally for verification and is not published as a GitHub Release asset.

## 155.0-r10

### 中文

上游基线：`FIREFOX-ANDROID_155_0_RELEASE`

#### 标签页与群组

- 修复在“全部标签页”中关闭最后一个非群组标签页后的网格残留，移除不可操作的旧条目。
- 修复群组内标签页长按后拖拽立即退出选择模式的问题，保留拖拽期间的选中状态。

#### 发布与 GeckoView

- 仅发布 `arm64-v8a` 架构 APK，严格沿用上游 `versionCode 2016180970`。
- 使用官方 155.0 多语言 GeckoView 二进制组装，清理本地自编译 GeckoView 产物；校验基线、ABI、99 个 locale、`omni.ja` 和 Gecko 原生库后再打包。
- `.idsig` 仅保留本地用于校验，不作为 GitHub Release 资产发布。

### English

Upstream baseline: `FIREFOX-ANDROID_155_0_RELEASE`

#### Tabs and groups

- Fixed the non-interactive grid residue left after closing the last ungrouped tab in All Tabs.
- Fixed long-press drag immediately leaving selection mode inside a tab group; selection now remains active throughout the drag.

#### Release and GeckoView

- Publishes only the `arm64-v8a` APK and strictly preserves upstream `versionCode 2016180970`.
- Packages the official Firefox Android 155.0 multi-locale GeckoView binaries after cleaning locally compiled GeckoView output; baseline, ABI, all 99 locales, `omni.ja`, and Gecko native libraries are verified before assembly.
- `.idsig` is retained locally for verification and is not published as a GitHub Release asset.

## 155.0-r9

### 中文

上游基线：`FIREFOX-ANDROID_155_0_RELEASE`

#### 标签页与群组

- 群组内长按标签页进入选择模式后，返回操作由群组弹层优先处理，并立即清理工具栏、选中状态和本地拖拽状态，不再收起群组或残留选择界面。
- 关闭最后一个非群组标签页时立即清除 Lazy 列表固定项与拖拽状态，并对浏览器标签页数据建立不可变快照，避免旧条目停留到下一次操作才消失。

#### 品牌资产

- 桌面搜索小组件的运行时图标、布局预览和系统小组件预览统一改用无背景 Fenix 兔子徽标。
- 移除默认浏览器提示图片后，将关闭按钮调整为右侧垂直居中。

#### 发布

- 仅发布 `arm64-v8a` 架构 APK，严格沿用上游 `versionCode 2016180970`。
- `.idsig` 仅保留本地用于校验，不作为 GitHub Release 资产发布。

### English

Upstream baseline: `FIREFOX-ANDROID_155_0_RELEASE`

#### Tabs and groups

- Back is now consumed by the expanded-group sheet while tab selection is active, immediately clearing the toolbar, selection, and local drag state without collapsing the group or leaving stale selection UI.
- Closing the last ungrouped tab now clears pinned Lazy-list and drag state immediately and uses an immutable browser-tab snapshot, preventing the removed row from lingering until another action refreshes the tray.

#### Brand assets

- The home-screen search widget now uses the background-free Fenix rabbit for its runtime icon, layout previews, and system widget preview.
- After removing the default-browser prompt artwork, its close button is now vertically centered at the right edge.

#### Release

- Publishes only the `arm64-v8a` APK and strictly preserves upstream `versionCode 2016180970`.
- `.idsig` is retained locally for verification and is not published as a GitHub Release asset.

## 155.0-r8

### 中文

上游基线：`FIREFOX-ANDROID_155_0_RELEASE`

#### 标签页群组

- 修复关闭最后一个非群组标签页后旧条目仍残留在“全部标签页”界面的显示状态；数据源和列表交互状态都会同步清理。
- 修复群组内标签页长按工具栏返回时重复触发导航，第一次返回只关闭选择工具栏，不会同时收起群组。

#### 品牌与发布

- 发布图标使用透明画布上缩小至原尺寸 80% 的兔子徽标，修复启动器图标资源缺失问题；应用内不带背景的兔子资源保持不变。
- 仅发布 `arm64-v8a` 架构 APK，严格沿用上游 `versionCode 2016180970`。
- `.idsig` 仅保留本地用于校验，不作为 GitHub Release 资产发布。
- 本次仅改动 Fenix Kotlin、资源和构建校验逻辑，复用已验证的 155.0 多语言 GeckoView。现行发布约定要求上游包匹配基线、Gecko 修订、ABI、完整语言集和原生库 SHA-256；校验失败必须停止，禁止回退本地编译或打包。

### English

Upstream baseline: `FIREFOX-ANDROID_155_0_RELEASE`

#### Tab groups

- Fixed stale display state after closing the last ungrouped tab while an open group remains; both the data source and list interaction state are now cleared.
- Fixed duplicate navigation from the expanded-group long-press toolbar: the first Back press closes only the selection toolbar and does not collapse the group.

#### Branding and release

- The launcher now uses a transparent rabbit foreground scaled to 80% of its original size, fixing the missing launcher icon; the background-free in-app rabbit resource is unchanged.
- Published the `arm64-v8a` APK only and kept the upstream `versionCode 2016180970`.
- `.idsig` is retained locally for verification and is not published as a GitHub Release asset.
- This revision changes only Fenix Kotlin, resources, and build validation logic, so it reuses the validated 155.0 multi-locale GeckoView package. Current release policy requires the upstream package to match the baseline, Gecko revision, ABI, complete locale set, and native-library SHA-256. Failed validation must stop the release; falling back to local compilation or packaging is prohibited.

## 155.0-r4

### 中文

上游基线：`FIREFOX-ANDROID_155_0_RELEASE`

#### 标签页群组

- 移除我们后来添加的、与上游功能重复的群组内浮动新建标签页按钮，保留顶部工具栏中的新建标签页按钮。
- 顶部工具栏新建标签页按钮在手机、平板及横竖屏布局中始终显示，用于替代已移除的浮动按钮。
- 将群组内标签页长按后的选择工具栏宽度与群组视图内容对齐，避免工具栏铺满整个窗口。
- 修复仅剩一个独立标签页且存在标签页群组时关闭该标签页后仍显示并保持选中的问题。

#### 发布与验证

- 仅发布 `arm64-v8a` 架构 APK。
- 严格沿用上游 arm64-v8a 基线 `versionCode 2016180970`，不因 r4 修订改变。
- `.idsig` 仅保留本地用于校验，不作为 GitHub Release 资产发布。

### English

Upstream baseline: `FIREFOX-ANDROID_155_0_RELEASE`

#### Tab groups

- Removed the fork-added floating new-tab button from the expanded group because it duplicated the toolbar action; the top-toolbar new-tab button remains available.
- The top-toolbar new-tab button is always shown across phone, tablet, portrait, and landscape layouts, replacing the removed floating action.
- Matched the long-press selection toolbar width to the expanded group's content width instead of the full window.
- Fixed the last ungrouped tab remaining visible and selected after it was closed while an open tab group remained.

#### Release and validation

- Published the `arm64-v8a` APK only.
- Keeps the upstream arm64-v8a baseline `versionCode 2016180970`; the r4 revision never changes it.
- `.idsig` is retained locally for verification and is not published as a GitHub Release asset.

## 155.0-r3

### 中文

上游基线：`FIREFOX-ANDROID_155_0_RELEASE`

#### 实验室徽标

- 使用独立的透明背景兔子资源，并按横幅原有尺寸显示，避免回退到 Firefox 徽标或被布局裁切。

#### 标签页群组

- 展开群组中的新建标签页按钮不再依赖“主页作为新标签页”实验开关。
- 保持与“全部标签页”一致的浮动按钮样式、选择模式隐藏逻辑和底部滚动空间。

#### 版本信息

- 在“关于 Fenix”的上游版本信息后显示“当前版本第 3 次修改”。
- 修订号使用 Android 本地化资源，不改变上游基线的 versionName 或 versionCode。

#### 验证

- `ExpandedTabGroupTest` 定向测试通过。
- APK 使用已验证的多语言 GeckoView 构建，并完成 arm64-v8a、签名和资源校验。
- 严格沿用上游基线对应 ABI 的 Android versionCode（arm64-v8a 为 `2016180970`），确保 fork 包仍可按正常方式覆盖或降回对应上游版本。

### English

Upstream baseline: `FIREFOX-ANDROID_155_0_RELEASE`

#### Labs badge

- Uses a dedicated transparent-background rabbit resource at the original banner dimensions, preventing fallback to the Firefox badge or layout clipping.

#### Tab groups

- The expanded group new-tab action no longer depends on the “homepage as new tab” experiment switch.
- Preserved the All Tabs floating-button style, selection-mode visibility logic, and bottom scroll space.

#### Version information

- Shows “Current version modification #3” below the upstream version line on the About Fenix screen.
- Uses Android localized resources for the revision without changing the upstream baseline versionName or versionCode.

#### Validation

- The focused `ExpandedTabGroupTest` suite passed.
- The APK reuses the validated multi-locale GeckoView build and passed arm64-v8a, signature, and resource checks.
- Keeps the upstream baseline ABI-specific Android versionCode (`2016180970` for arm64-v8a) so the fork remains replaceable and can be normally downgraded to the corresponding upstream build.

## 155.0-r2

### 中文

上游基线：`FIREFOX-ANDROID_155_0_RELEASE`

#### 品牌

- 将 Fenix 实验室横幅徽标替换为透明背景的 Fenix 兔子徽标。

#### 标签页群组

- 在展开的标签页群组视图中使用与“全部标签页”相同的控件增加新建标签页浮动操作。
- 保持选择模式下隐藏操作，并预留底部滚动空间，确保最后一个标签页完全可见。

#### 验证

- 定向 `ExpandedTabGroupTest` 测试套件通过，覆盖新建标签页激活、选择模式可见性和列表底部遮挡检查。
- Debug 单元测试编译以及 Release Kotlin/Java 编译通过。

### English

Upstream baseline: `FIREFOX-ANDROID_155_0_RELEASE`

#### Branding

- Replaced the Firefox Labs banner badge with the backgroundless Fenix rabbit mark.

#### Tab groups

- Added a floating new-tab action to the expanded tab-group view using the same control as All Tabs.
- Kept the action hidden during tab selection mode and reserved bottom scroll space so the last tab
  remains fully visible.

#### Validation

- The focused `ExpandedTabGroupTest` suite passed, including new-tab activation, selection-mode
  visibility, and bottom-of-list overlap coverage.
- Debug unit-test compilation and release Kotlin/Java compilation passed.

## 154.0.1-r8

Upstream baseline: `FIREFOX-ANDROID_154_0_1_RELEASE`

### Tab groups

- Removed the opening animation when the selected tab's group is opened automatically from All Tabs.
- Preserved the opening animation when a user opens a tab group directly.

## 154.0.1-r7

Upstream baseline: `FIREFOX-ANDROID_154_0_1_RELEASE`

### Tab groups

- Opened the selected tab's group automatically when entering All Tabs and scrolled the expanded
  group to the selected tab.
- Added reducer and Compose regression coverage for the automatic navigation and nested scroll
  position.

## 154.0.1-r6

Upstream baseline: `FIREFOX-ANDROID_154_0_1_RELEASE`

### Tab groups

- Corrected the selected All Tabs item index to point to the containing group card instead of the
  tab's former standalone position when grouped tabs are not contiguous in storage order.
- Strengthened data transformation and Compose regression coverage for moving a selected tab from
  the end of the list into an earlier group.

## 154.0.1-r5

Upstream baseline: `FIREFOX-ANDROID_154_0_1_RELEASE`

### Tab groups

- Kept the selected tab group visible in All Tabs after moving a selected standalone tab into that
  group instead of retaining the tab's previous standalone scroll position.
- Added Compose regression coverage for scrolling the newly selected group into view.

## 154.0.1-r4

Upstream baseline: `FIREFOX-ANDROID_154_0_1_RELEASE`

### First-run experience

- Skipped the initial onboarding flow for new installations so Fenix starts with the default
  configuration.
- Replaced the Firefox splash-screen artwork with the Fenix rabbit launcher artwork.
- Added unit coverage for the default completed onboarding state.

## 154.0.1-r3

Upstream baseline: `FIREFOX-ANDROID_154_0_1_RELEASE`

### Crash fix

- Fixed the dark-theme startup crash caused by passing an Android inset drawable to Compose's
  `painterResource` API for the homepage wordmark.
- Kept the same white-rabbit `Fenix` wordmark in light, dark, normal, and private contexts through a
  drawable resource alias that Compose supports.

### Branding

- Added a dedicated Gecko `Fenix` brand package with rabbit About artwork and favicons.
- Replaced remaining user-facing `Firefox` product-name text with `Fenix` across all packaged Android
  locales while preserving upstream-source, licensing, and compatibility references.
- Preserved the localized About attribution that credits aenerv7@GitHub, Mozilla, and the upstream
  Firefox source while using `Fenix` for the app itself.

### Release packaging

- Built arm64-v8a, armeabi-v7a, and x86_64 releases from separate Gecko target object directories.
- Added release checks that require the full Gecko locale set plus matching `libmozglue.so` and
  `libxul.so` native libraries in every ABI APK before signing.
- Added post-signature verification and separated unsigned and signed release artifacts.

## 154.0.1-r2

Upstream baseline: `FIREFOX-ANDROID_154_0_1_RELEASE`

### Branding and packaging

- Replaced the release launcher icon with the centered white Dwarf Hotot rabbit branding.
- Restored the new-tab homepage and About page wordmarks with the rabbit logo and `Fenix` name.
- Replaced the About page's Firefox attribution with localized fork attribution.

### App-store integration

- Removed the settings entry for rating the app on Google Play.
- Removed automatic review prompts, Play Review SDK integration, store fallbacks, and rating
  telemetry.

### Tab groups

- Kept tabs opened with the configurable toolbar shortcut in the current group, while leaving other
  new-tab buttons ungrouped.
- Kept URL and search submissions in tabs created by the grouped new-tab shortcut.
- Kept homepage URL and search submissions in the current tab so grouped shortcuts retain their
  parent tab.

## 154.0.1-r1

Upstream baseline: `FIREFOX-ANDROID_154_0_1_RELEASE`

### Branding and packaging

- Changed the Android application ID to `github.aenerv7.fenix`.
- Changed the user-facing application name to `Fenix`.
- Removed the upstream `-default` suffix from the displayed version.
- Kept Focus outside the supported build and release scope.

### Simplified Chinese localization

- Filled missing `zh-rCN` resources used by the stable Android build.
- Added localized tab-group actions and labels.
- Displayed the mobile bookmarks root as “移动收藏夹”.
- Packaged the full official Android Gecko locale set into release APKs so WebExtensions and Gecko
  UI use the selected application language instead of falling back to `en-US`.

### Passwords, personal information, and autofill

- Removed password and personal-information management entry points from the UI.
- Removed the Android autofill service and its configuration activities.
- Removed password, address, and credit-card data from the default sync scope.
- Removed related shortcuts, intents, background initialization, and settings indexing.

### Tab groups

- Kept links opened by a grouped tab in that tab group by default.
- Added context-menu actions for opening a link in the current group or creating a new group.
- Scoped group selection mode to tabs in the expanded group.
- Added group multi-select actions, including “Remove from group”.
- Restored group membership when undoing partial tab deletion.
- Restored an emptied tab group when undoing deletion of all its tabs.
- Fixed the group selection toolbar layering, navigation-bar insets, light/dark colors, dismissal,
  and empty-group behavior.
- Positioned the overflow menu above the toolbar and matched the Material dropdown direction and
  timing while keeping the toolbar stationary.

### Validation performed

- Fenix debug and release variants compile successfully.
- Relevant tab-group unit and Compose tests pass. On Windows, 193 selected JVM tests passed; the 95
  tests in `DefaultTabManagerControllerTest` require the Windows native Application Services test
  libraries that are absent from the upstream 154.0.1 artifact, as documented in
  `FENIX_DEVELOPMENT.md`.
- Debug builds were installed and visually checked with gesture and three-button navigation.
- Release APKs were locally signed and checked for package name, version, ABI, and signature.

Release APKs and signing material are intentionally not stored in this source repository.


