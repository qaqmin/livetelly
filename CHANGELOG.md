# Changelog

## v1.7.2 (2026-12-11)
- **修复全志 CedarC 硬解播放《航拍中国》等 CNTV 影院片源直接绿屏/花屏 (`MainActivity`)**:
  - 根因：全志 H616 `OMX.allwinner.video.decoder.avc`（CedarC v1.3.0）解码 CNTV 多 slice H.264 流时每帧报 `H264CheckNewFrame: bDecSecondFieldError=1 / the first slice of the frame is not 0`，输出全绿 YUV 画面；且 `initNativePlayer()` 原先在构建 ExoPlayer 之后才读取 `decoder_soft_preferred`，导致已开启软解兼容模式重启后不生效。
  - 修复：将 `decoderSoftPreferred` 读取提前至 `initNativePlayer()` 最顶部；在检测到全志 `OMX.allwinner.video.decoder.avc` 设备上播放视界影院点播时自动启用 `c2.android.avc.decoder` 软解防绿屏（退出影院回直播后自动恢复）；修复影院态切换软硬解误跳回直播台及日志残留直播频道名问题。
- **视界影院遥控器交互优化 (`MainActivity`)**:
  - 为影院片单列表增加高对比度青色电视焦点高亮框；将 `🔍 搜片` 按钮前置至顶部栏最左侧；影院播放态 `MENU` 保留 `🎬 影院换片` 入口。
- **Release Artifact**: `LiveTelly-v1.7.2-release.apk` (`3.56 MB`, SHA-256 `75033a38749b7c2640382dc07f0a2cad10a41dac0c923c7e72bc964d25328468`).

## v1.7.1 (2026-12-11)
- **手机 `:8989` 控制台「搜片推电视」Release 混淆修复 (`proguard-rules.pro`)**:
  - 在 R8 混淆规则中保留 `LanM3uServer$RemoteCinemaItem` 及 `LanM3uServer` 全部嵌套 DTO，修复 Release 包经 R8 混淆后 `/api/cinema/search` 返回 JSON 字段名被压缩为 `a~f` 导致手机端无法显示影片标题与推送播放的问题（实机测试发现并即时修复）。
- **Release Artifact**: `LiveTelly-v1.7.1-release.apk` (`3.56 MB`, SHA-256 `4c354862ead754e7c2a3cbf89406bb70485b8c6b241bcec9344d93c4a30f9fdc`).

## v1.7.0 (2026-12-11)
- **视界影院 2.0 (`VodHistoryStore`, `MainActivity`)**:
  - **🕒 最近观看 / 追剧历史**：新增「🕒 最近观看」独立分类标签，自动记录最近播放的 20 部影片/剧集（自动去重置顶），一键接着上次继续看。
  - **选集自动连播 & `↑/↓` 播控切集**：观看《央视热剧》或《经典动画》分集时，本集播完自动连播下一集；播放中按遥控器 `↑/↓` 键直接切换上一集/下一集。
  - **点播播放倍速**：影院点播状态下按 `MENU` 新增「⏩ 播放倍速」快捷项，支持 `1.0x / 1.25x / 1.5x / 2.0x` 一键循环切换。
- **手机 `:8989` 控制台联动「搜片推电视」(`LanM3uServer`)**:
  - 新增 `/api/cinema/search` 与 `/api/cinema/play` 局域网接口及手机网页端「🎬 视界影院搜片推电视」卡片，手机端输入中文搜索纪录片/剧集/老电影后点击即可推送到电视直接开播。
- **按频道记住软解策略 (`ChannelDecoderMemory`)**:
  - 当某频道在硬解模式下触发花屏/丢帧看门狗自动降级软解时，按频道记住该策略，下次切回该台直接启用软解秒开；手动切回硬解优先时自动清除记忆。
- **Unit Tests**: Added `CinemaV2AndDecoderMemoryTest` covering `VodHistoryStore`, `ChannelDecoderMemory`, and loopback HTTP tests for `LanM3uServer` cinema search/push endpoints (36/36 passing).
- **Release Artifact**: `LiveTelly-v1.7.0-release.apk` (`3.56 MB`, SHA-256 `8481735294a71ffabc771b90d0879fd6e966bded0872d1d3faca66b2e07ef942`).

## v1.6.2 (2026-12-11)
- **Fix CNTV Cinema HLS Sub-Playlist 404 (`PublicDomainMovieRepository`)**: Switched CNTV stream resolution to prioritize `manifest.hls_h5e_url` (`dh5.cntv.cdn20.com/asp/h5e/hls/main/...`, supporting unencrypted 720p & 1080p VOD `.ts` segments) over the deprecated legacy `hls_url` (`hls.cntv.cdn20.com/asp/hls/main/...` whose `2000.m3u8` sub-playlist returns HTTP 404).
- **Release Artifact**: `LiveTelly-v1.6.2-release.apk` (`3.56 MB`, SHA-256 `b960887d1331b1c323b218901c5c6e85d0f2f875599e6b98deb2928ca7bac8ee`).

## v1.6.1 (2026-12-11)
- **Domestic Direct-Play Official Cinema Library (`PublicDomainMovieRepository`, `MainActivity`)**:
  - Upgraded **🎬 视界影院** to prioritize direct China-CDN official free content from **CCTV / CNTV** (`api.cntv.cn` + `search.cctv.com` + `vdn.apps.cntv.cn` HLS `.m3u8`), fixing the real-device China broadband timeout on `archive.org`.
  - Ships with **国内精选** (10 live-verified CCTV documentaries & classic dramas like *Aerial China*, *A Bite of China*, *Hexi Corridor*, *Three Kingdoms*, *Dream of the Red Chamber* with 0ms instant open), **央视热剧** & **经典动画** (with built-in episode selector), **纪录片库**, **影视专题**, **🔍 中文搜片**, and retains **海外公版** (Internet Archive) with a clear domestic-network hint on timeout.
- **Faster Domestic In-App OTA Updates (`OtaApkDownloader`)**:
  - Added automatic domestic GitHub acceleration mirror fallback (`gh-proxy.com`, `ghproxy.net`, `ghfast.top`) before direct GitHub fallback, reducing TV OTA download time on China broadband from ~5 KB/s timeouts to ~10–15 seconds.
- **Unit Tests**: Expanded `PublicDomainMovieRepositoryTest` with CNTV `guid` extraction, `vdn.apps.cntv.cn` HLS parsing, album/episode parsing, and OTA mirror candidate tests (33/33 passing).
- **Release Artifact**: `LiveTelly-v1.6.1-release.apk` (`3.56 MB`, SHA-256 `bc1fc727a4f8b298491e9ab0df6bb05da6bfdea4eb5604f29abff97153d0511f`).

## v1.6.0 (2026-12-11)
- **Built-in Public-Domain Classic Cinema — 🎬 视界影院 (`PublicDomainMovieRepository`, `VodProgressStore`, `MainActivity`)**:
  - Added an embedded classic movie VOD hub accessible directly from the TV MENU (**「🎬 视界影院」** / **「📺 返回电视直播」**), powered by official keyless **Internet Archive** (`archive.org`) APIs (`advancedsearch.php` + `metadata/{id}/files`) with family-safe filtering and automatic playable MP4 stream resolution.
  - Ships with **7 categories** (`精选经典`, `热门电影`, `黑白悬疑`, `经典科幻`, `经典喜剧`, `经典动画`, `历史纪录片`), **13 live-verified curated classics** for instant 0ms loading (including *The General*, *Charlie Chaplin Festival*, *His Girl Friday*, *Sherlock Holmes*, *Night of the Living Dead*, *Plan 9 from Outer Space*, *Nosferatu*, *The Phantom of the Opera*, *Metropolis*, etc.), plus live keyword search (`🔍 搜片`).
  - Added full TV remote VOD playback controls: `←/→` ±15s seek, `OK` play/pause, Cinema VOD OSD progress bar, per-movie resume position persistence (`VodProgressStore`), and `BACK` to return directly to live TV.
  - Added one-click subscription presets for legitimate public `iptv-org` movie/classic/documentary/animation M3U playlists (`公开影视轮播源`).
- **Unit Tests & ProGuard**: Added `PublicDomainMovieRepositoryTest` and R8 keep rules for `com.livetelly.tv.feature.marmot.cinema.**`.
- **Release Artifact**: `LiveTelly-v1.6.0-release.apk` (`3.56 MB`, SHA-256 `3b87010ce7c8b6dc829ca3758e979e83d8d3919ab8e7581cbac3d6d207327763`).

## v1.5.2 (2026-12-11)
- **Fix Corrupted / Green Screen on Hardware H.264 Decoders (`MainActivity`)**: Enabled `DefaultTsPayloadReaderFactory.FLAG_DETECT_ACCESS_UNITS | FLAG_ALLOW_NON_IDR_KEYFRAMES` on both `DefaultHlsExtractorFactory` and `DefaultExtractorsFactory`, fixing frame-boundary splitting errors (`H264CheckNewFrame: bDecSecondFieldError=1 / the first slice of the frame is not 0`) on Allwinner `cedarc` (`OMX.allwinner.video.decoder.avc`) that caused macroblocking and green-screen artifacts on long-running live channels (Dangbei DBBOX-A2 verified: `cedarc` errors dropped from `184 / 3s` to `0 / 15s` on CCTV-13).
- **Decoder Health & Auto-Fallback Watchdog (`AnalyticsListener`)**: Added live video decoder tracking (`onVideoDecoderInitialized`), a 6-second dropped-frame spike monitor (`onDroppedVideoFrames`), and `onVideoCodecError` recovery that automatically resets the decoder or switches to software compatibility mode (`c2.android.avc.decoder`) when abnormal decoding occurs.
- **Release Artifact**: `LiveTelly-v1.5.2-release.apk` (`3.5 MB`, SHA-256 `c01d790dc191d209da03cda94b32e3c9cc89921cd2ce46138d95c6fa64b23642`).

## v1.5.1 (2026-12-11)
- **Real-Device EPG Reliability Fix (`EpgRepository`)**: Prioritized the fast `epg.51zmt.top:8001/api/diyp/` endpoint ahead of `diyp.112114.xyz` / `epg.112114.xyz` (which timed out during Dangbei DBBOX-A2 live testing), stripped trailing `--免费使用` suffix watermarks from EPG program titles, and added `forceRetry = true` for explicit `KEYCODE_GUIDE` / **📅 今日节目单 / 回看** requests so stale failure cooldowns never block manual lookups.
- **Full Real-Device Verification (Dangbei DBBOX-A2)**: Verified hardware H.264 playback, dual-column drawer, `KEYCODE_GUIDE` full-day EPG schedule, group pin/hide manager, `:8989` LAN phone console (`/`, `/api/groups`, `/api/backup`, `/api/remote`), and About & Update signature integrity (`✓ 官方正版签名校验通过`) with zero crashes.
- **Release Artifact**: `LiveTelly-v1.5.1-release.apk` (`3.5 MB`, SHA-256 `205ad1e239da8344df497e63cc085e5a0ffafdb80286c7471a4ba40bf5902d20`).

## v1.5.0 (2026-12-11)
- **Full-Day EPG Schedule & Catch-Up / Time-Shift Replay (`CatchupProtocol`)**: Added **📅 今日节目单 / 回看** in MENU and bound remote `KEYCODE_GUIDE` to display today's full EPG program list with live `[正在播出]` highlighting; supports `catchup="append"`, `catchup="default"`, and `playseek` replay URLs for catch-up enabled IPTV streams.
- **Channel Group Management (`GroupPreferenceStore`)**: Added **📂 分组管理** in MENU (plus `/api/groups` & `/api/groups/toggle` in the LAN phone console) to hide unwanted groups or pin favorite groups right below My Favorites, with automatic safety fallback if all groups are hidden.
- **One-Click JSON Config Backup & Restore (`AppConfigBackup`)**: Added `/api/backup` and `/api/restore` to the LAN phone console (`:8989`) to export or restore all personal settings (active & saved M3U sources, hidden/pinned groups, decoder mode, auto-switch, invert up/down, boot auto-start) in a single `livetelly-backup.json` file.
- **Automated CI Pipeline**: Added `.github/workflows/android-ci.yml` running `./gradlew testDebugUnitTest assembleDebug` automatically on JDK 17 for every push and PR.
- **Tests & Release Verification**: Added `CatchupProtocolTest`, `GroupPreferenceStoreTest`, and `AppConfigBackupTest`; verified R8-shrunk release APK (`3.5 MB`) on Android 14 emulator with zero crashes.
- **Release Artifact**: `LiveTelly-v1.5.0-release.apk` (`3.5 MB`, SHA-256 `84ac7d891a346d43c35aa4e89dddd8d875cd6e242606635ba3d56950e055ed03`).

## v1.4.0 (2026-12-11)
- **TV-Native One-Click OTA Download & Install (`OtaApkDownloader` + `FileProvider`)**: Added in-app streaming APK download with live progress bar and automatic system package-installer launch directly from the **检查更新** dialog (while retaining QR code download as fallback).
- **Drawer Inline EPG Preview (`ChannelAdapter` + `EpgRepository`)**: Channel drawer rows now display the currently airing EPG program directly beneath each channel title via instant memory cache lookup + background group prefetch.
- **Decoder Mode Switch & Previous-Channel Recall**: Added persisted **解码模式：硬解优先 / 软解兼容** toggle in MENU (custom `MediaCodecSelector` preferring software decoders when enabled for problematic 10-bit/HEVC streams), plus **↩ 返回上一台** recall via MENU or remote `KEYCODE_LAST_CHANNEL`.
- **LAN Phone Web Console — Search, Remote Control & Multi-Source M3U Manager (`LanM3uServer` + `IptvSourceRepository`)**: Upgraded the embedded `:8989` web console into a full TV companion supporting instant phone-keyboard channel search (`/api/channels?q=`), one-tap play (`/api/play`), remote control (`/api/remote`), and multi-source M3U profile management (`/api/sources`, switch/delete/upload/reset).
- **Tests & Release Verification**: Added `OtaApkDownloaderTest` and expanded `LanM3uServerTest` covering all new endpoints; verified R8-shrunk release APK (`3.5 MB`) on Android 14 emulator with zero crashes.
- **Release Artifact**: `LiveTelly-v1.4.0-release.apk` (`3.5 MB`, SHA-256 `fc839288f16a71e085876235d4381eb659efc96fd13718e54c17097e405a7040`).

## v1.3.0 (2026-12-11)
- **Code-Level Anti-Tamper & Provenance (`SignatureMark`, TiebaLite Standard)**: Embedded AES-128-CTR encrypted author/repository watermark (`qaqmin|https://github.com/qaqmin/livetelly`) and official signing-certificate SHA-256 verification (`SignatureMark.verifyRuntimeIntegrity`), paired with `BuildConfig` provenance fields, `AndroidManifest.xml` `<meta-data>`, ProGuard keep rules, and `SignatureMarkTest`.
- **About & Dual-Channel Update Checker (`UpdateChecker`)**: Added **关于与更新** in the MENU dock displaying version info, maintainer (`qaqmin / min09577`), official GitHub & Codeberg repository URLs, live official-signature verification badge, official repository QR code, and one-click **检查更新** (GitHub Releases primary + Codeberg mirror fallback with SemVer comparison and direct APK download QR code).
- **Dedicated Keystore Archived**: Dedicated LiveTelly release keystore (`livetelly_qaqmin`, cert SHA-256 `eada962c...`) verified via `apksigner` and archived to private cloud storage.
- **Release Artifact**: `LiveTelly-v1.3.0-release.apk` (`3.5 MB`, SHA-256 `4e23517f360b5b9d0a7421afc972406637b22efc7c634055afc30e0b84eaf814`).

## v1.2.0 (2026-12-11)
- **EPG Electronic Program Guide (`EpgRepository`)**: Automatically normalizes channel names (CCTV / satellite / 4K / HD variants), fetches daily TV EPG with in-memory caching, and displays the current program, next program, and a live cyan progress bar directly inside the Cinema OSD Info Bar (gracefully hidden on non-EPG streams).
- **Multi-Line Speed Test & Auto-Switch on Stall (`StreamSpeedTester`)**: Added **⚡ 测速优选线路** in the MENU dock to probe all backup lines in parallel (`1.8s` timeout) and switch to the lowest-latency stream, plus a persisted **卡顿自动切源：开 / 关** toggle governing automatic failover on buffering timeout or playback stall.
- **Boot Auto-Start & LAN QR Code M3U Upload (`BootReceiver`, `LanM3uServer`, `QrCodeGenerator`)**: Added a persisted **开机自启：关 / 开** toggle in the MENU dock and a zero-dependency embedded LAN HTTP server + TV QR code dialog (**📱 扫码传源**) so users can scan from their phone on the same Wi-Fi to push M3U subscription URLs, upload local `.m3u` / `.m3u8` files, or reset to built-in sources.
- **Unit Tests & Release Verification**: Added `EpgRepositoryTest`, `StreamSpeedTesterTest`, and `LanM3uServerTest`; verified R8-shrunk release APK on Android 14 emulator.
- **Release Artifact**: `LiveTelly-v1.2.0-release.apk` (`3.5 MB`, SHA-256 `6223ce1a692ebb869d225a7de3e1d55953cf28dd3f607c6bbc0a5c477ec39a3e`).

## v1.1.0 (2026-12-11)
- **TV Cinema UI Overhaul**: Redesigned the full TV interface with an obsidian-glass Cinema bottom OSD Info Bar (`osd_bar` with cyan 3-digit channel badge, group/favorite status, live `HH:mm` clock, resolution/codec/fps tech badges, and remote shortcut hints), layered dual-column glass channel drawer (with group channel counts, 2-digit channel indices, glowing cyan focus pills, and focus-driven live group preview), floating obsidian-glass MENU dock, translucent buffering pill, and top-right numeric zapping overlay.
- **Performance & Cold-Start Acceleration**: Added `IptvCacheStore` (6-hour local disk JSON snapshot) for instant 0ms cold-start channel lists, moved `MarmotCloudUpdate` checks to background after initial playback, tuned Media3 `DefaultLoadControl` (`4000/20000/800/1500ms`) for faster live lock-on, and tightened channel zap debounce to `350ms`.
- **Standalone TV Features & Android 14 Back Fix**: Added `ChannelNumberIndex` + TV remote `0–9` direct numeric channel zapping (`1.4s` auto-commit or instant `OK`), `INFO` key Cinema OSD toggle, persisted **Up/Down Channel Direction (Normal / Inverted)** toggle in the MENU dock, unified `OnBackPressedCallback` handling across Android 6–15 (preventing Back from exiting when closing drawers/menus), and added `ChannelNumberIndexTest` unit tests.
- **Hardware & Emulator Verified**: Verified on both Android 14 emulator and physical Dangbei DBBOX-A2 (Android 12, `armeabi-v7a`, `OMX.allwinner.video.decoder.avc`, warm start to hardware video/audio decode in ~2.5s).
- **Release Artifact**: `LiveTelly-v1.1.0-release.apk` (`3.5 MB`, SHA-256 `107c5a3c8ece166fb362fe08e24669027dbfbe31792b89294ef0d2a3af6c21a6`).

## v1.0.1 (2026-12-11)
- **Fix CCTV Sniffer Telemetry Hijack**: Added `CctvSniffFilter` (verifying `.m3u8` strictly on URL path and blocking `p.data.cctv.com` / analytics / ad hosts) and `sniffTargetGeneration` guard so stale WebView teardown beacons can never interrupt active Media3 hardware playback.
- **Real TV-Box Verified**: Tested on Dangbei DBBOX-A2 (Android 12, `armeabi-v7a`, `OMX.allwinner.video.decoder.avc`): CCTV-13 (`1280×720` in `1.11s`), CCTV-1 (`1280×720` in `0.81s`), and CCTV-2 (`1920×1080` in `1.07s`) with zero interruptions.
- **Release Artifact**: `LiveTelly-v1.0.1-release.apk` (`3.5 MB`, SHA-256 `3c2b6d97156258daf5320f37708be4c2cc950cf36a35a861b17c42bb27be2ded`).

## v1.0.0 (2026-12-10)
- **Standalone Extraction from BTelly (`v4.0.24`)**: Separated BTelly's live channel module (`MarmotLiveActivity`, `MarmotLiveData`, `IptvSourceRepository`, `IptvM3uParser`, `ChannelHealthFilter`, `FavoriteChannelStore`, `HuyaDirectProvider`, `FocusLockRecyclerView`) into an independent Android TV app (`com.livetelly.tv`).
- **Android TV Adaptation**: Added `LEANBACK_LAUNCHER`, `320x180dp` TV banner, adaptive dark cinema icon, multi-resolution `dimens` (720p–4K), `CH+/CH-`, `SETTINGS`, `INFO`, and `BOOKMARK` remote shortcuts.
- **Standalone Menu Additions**: Added in-menu **M3U Source Subscription** dialog with instant refresh and persisted **Aspect Ratio (Fit / Fill / Zoom)** cycling.
- **Lightweight Release**: Removed all Bilibili, X5 TBS, and IjkPlayer dependencies; R8-shrunk signed APK is `3.5 MB` (`LiveTelly-v1.0.0-release.apk`, SHA-256 `11b3f22608f9eda5b3bd323d88d4752fbed99c66607f0ac44a34a3625a8f5972`).
