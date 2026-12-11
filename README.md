<p align="center">
  <b>English</b> | <a href="README.zh-CN.md">简体中文</a> | <a href="README.ja.md">日本語</a> | <a href="README.ko.md">한국어</a>
</p>

# <p align="center">LiveTelly · 视界频道</p>
<p align="center"><strong>Standalone Android TV Live Channel App Split from BTelly | Native Media3 Hardware Decoding · Built-In Curated IPTV & Custom M3U | Full D-Pad & Leanback Adaptation | 3.5 MB · Zero Ads</strong></p>
<p align="center">
    <a href="https://github.com/qaqmin/livetelly/releases/latest">
        <img alt="Latest Release" src="https://img.shields.io/github/v/release/qaqmin/livetelly?style=flat&color=blue">
    </a>
    <a href="https://codeberg.org/min09577/livetelly/releases">
        <img alt="Codeberg Mirror" src="https://img.shields.io/badge/Codeberg-Mirror-2185D0?logo=codeberg&logoColor=white">
    </a>
    <img alt="API" src="https://img.shields.io/badge/API-23%2B-brightgreen">
    <img alt="Android TV" src="https://img.shields.io/badge/Android%20TV-Leanback%20Ready-blue">
    <img alt="APK Size" src="https://img.shields.io/badge/APK-3.5%20MB-informational">
</p>

---

> ### 📌 Project Origin — Split Out from BTelly (B视机)
> **LiveTelly (视界频道)** is an **independent, standalone live TV module separated directly from [BTelly (B视机)](https://github.com/qaqmin/btelly) (`v4.0.24`)**.
>
> It extracts BTelly's battle-tested **Channels (频道)** engine — native Media3 ExoPlayer hardware decoding, CCTV official stream sniffing, curated IPTV & Huya WUP direct playback, on-device dead-link filtering, and full Android TV D-Pad ergonomics — while stripping out all Bilibili, X5 TBS, and IjkPlayer dependencies. It uses an independent package ID (`com.livetelly.tv`) so it installs cleanly side-by-side with BTelly on any Android TV box.

> ### 👤 Maintainer's Corner
> When you notice this repo hasn't shipped a new version or fixed bugs for a while, the maintainer is most likely **traveling, delivering food, gaming, or writing novels**,
> or shuttling between the **US / Korea / Japan stock and forex markets** — or perhaps claiming unemployment benefits. Life's script is never monotonous.
>
> But rest assured: **every reported bug will be investigated and fixed, one by one.**
>
> - 📺 **Target Devices**: Android TV boxes & smart TVs (`arm64-v8a` + `armeabi-v7a`, tested on Android 14 TV container & Dangbei TV Box series)
> - 🌐 **Dual-Platform Mirror**: Primary on [GitHub (`qaqmin/livetelly`)](https://github.com/qaqmin/livetelly), mirrored on [Codeberg (`min09577/livetelly`)](https://codeberg.org/min09577/livetelly)

---

## ☕ Optional Sponsorship

This project is written in spare time, powered purely by passion. I'm glad if it helps you. If this project happens to solve a problem for you or saves you some tinkering time, feel free to tip as you wish.

Of course, it is entirely voluntary — please don't feel any pressure. If you find it useful, a **Star** alone is a huge encouragement.

<p align="center">
    <img src="docs/images/sponsor_qr.png" alt="Sponsor QR (Binance · BEP-20)" width="360">
</p>

<p align="center"><i>Binance Wallet QR · USDT · BNB Smart Chain / BEP-20</i></p>

---

## ✨ Why LiveTelly

| Feature | Description |
|------|------|
| 🧩 **Pure Split from BTelly** | Extracted cleanly from [BTelly](https://github.com/qaqmin/btelly) `v4.0.24`'s Channel module; independent package `com.livetelly.tv` installs side-by-side |
| 🎬 **Native Media3 Hardware Decoding** | Powered by Media3 ExoPlayer `1.9.3` + IPv4-first OkHttp pool; zero X5 TBS WebView freezes |
| 📡 **Official CCTV + Curated IPTV + Huya** | Headless system WebView sniffer for official CCTV HLS + built-in curated IPTV M3U + Huya WUP direct resolution |
| 🔗 **Custom M3U Subscription** | Manage custom M3U playlist URLs directly from the TV `MENU` bar with instant live reload |
| 🧹 **On-Device Dead-Link Filter** | Rate-limited `ChannelHealthFilter` (1 probe/host, 24h cache, auto IPv6 skip on IPv4-only networks) + auto-skip on broken channels |
| ⭐ **Favorites & Cross-Group Resume** | Persistent `★ Favorites` list and automatic resume of your last watched channel on cold start |
| 🎮 **Full Android TV D-Pad Ergonomics** | Dual-column `FocusLockRecyclerView` prevents focus escape; supports `OK`, `UP/DOWN`, `CH+/CH-`, `LEFT/RIGHT`, `MENU`, `BOOKMARK`, and double-Back exit |
| 📐 **Aspect Ratio & Multi-Resolution TV UI** | Persisted Fit / Fill / Zoom aspect ratio toggle + responsive `dimens` buckets from 720p to 4K |
| ⚡ **Ultra-Lightweight (3.5 MB)** | R8-minified & resource-shrunk Release APK, cold-starts straight into live playback |
| 🚫 **Zero Ads & Privacy First** | No ads, no tracking, no accounts required |

---

## 🎮 TV Remote Controls

| Key | Action |
|------|------|
| `OK` / `Enter` | Open dual-column channel drawer (left: groups, right: channels) |
| `Up` / `Down` or `CH+` / `CH-` | Switch previous / next channel within current group (600ms debounce) |
| `Left` / `Right` | Switch previous / next channel group |
| `Menu` / `Settings` / `Info` | Open bottom quick menu (quality/line switch, favorite, aspect ratio, dead-link filter, subtitles, M3U source, refresh) |
| `Bookmark` | Toggle favorite on current channel |
| `Back` | Close overlay, or press twice within 2s to exit |

---

## 🆕 v1.7.2 — Fix Allwinner H616 Green Screen on Cinema VOD & TV Remote Focus UX

> - **Allwinner CedarC Green-Screen Fix**: Auto-uses `c2.android.avc.decoder` for CNTV multi-slice H.264 Cinema VOD on Allwinner `OMX.allwinner.video.decoder.avc` devices (eliminating `H264CheckNewFrame` green screen) and fixes `decoder_soft_preferred` startup load order.
> - **Cinema TV Remote UX**: Added high-contrast cyan focus selector to the Cinema list, moved `🔍 搜片` to the front of the tab bar, and kept `🎬 影院换片` in MENU while playing VOD.
> - **Release Artifact**: `LiveTelly-v1.7.2-release.apk` (`3.56 MB`, SHA-256 `75033a38749b7c2640382dc07f0a2cad10a41dac0c923c7e72bc964d25328468`).

## 🆕 v1.7.1 — Fix R8 Obfuscation on Mobile `:8989` Cinema Search & Push

> - **Release ProGuard Fix**: Added `LanM3uServer$RemoteCinemaItem` (and all `LanM3uServer` nested DTOs) to `proguard-rules.pro` so `/api/cinema/search` and `/api/cinema/play` preserve full JSON field names in R8-minified release APKs.
> - **Release Artifact**: `LiveTelly-v1.7.1-release.apk` (`3.56 MB`, SHA-256 `4c354862ead754e7c2a3cbf89406bb70485b8c6b241bcec9344d93c4a30f9fdc`).

## 🆕 v1.7.0 — Cinema 2.0 (History, Auto-Next, Speed), Mobile Cinema Push & Per-Channel Soft-Decode Memory

> - **Cinema 2.0**: Added **🕒 最近观看** (recent watch history), auto-next episode playback + `↑/↓` episode switching, and `1.0x / 1.25x / 1.5x / 2.0x` playback speed in MENU.
> - **Mobile `:8989` Cinema Search & Push**: Search CNTV documentaries, dramas, and classics on your phone and push them straight to your TV via `/api/cinema/search` and `/api/cinema/play`.
> - **Per-Channel Decoder Memory (`ChannelDecoderMemory`)**: Remembers channels that triggered hardware-decoder watchdog fallback so returning to them opens directly in software mode without momentary artifacts.
> - **Release Artifact**: `LiveTelly-v1.7.0-release.apk` (`3.56 MB`, SHA-256 `8481735294a71ffabc771b90d0879fd6e966bded0872d1d3faca66b2e07ef942`).

## 🆕 v1.6.2 — Fix CNTV Cinema 1080p/720p HLS Playback (`hls_h5e_url`)

> - **CNTV Direct HLS Fix**: Prioritizes `manifest.hls_h5e_url` (`dh5.cntv.cdn20.com/asp/h5e/hls/main/...`) for 720p/1080p China-CDN playback, resolving the HTTP 404 sub-playlist error on legacy `hls_url` caught during Dangbei DBBOX-A2 testing.
> - **Release Artifact**: `LiveTelly-v1.6.2-release.apk` (`3.56 MB`, SHA-256 `b960887d1331b1c323b218901c5c6e85d0f2f875599e6b98deb2928ca7bac8ee`).

## 🆕 v1.6.1 — Direct-Play CNTV Official Cinema Library & Faster Domestic OTA

> - **China-Direct Official Cinema (`🎬 视界影院`)**: Prioritizes official free CCTV/CNTV documentaries, classic dramas, animations (with episode selector), and Chinese keyword search via direct China-CDN HLS (`vdn.apps.cntv.cn`), while keeping Internet Archive under **海外公版**.
> - **Domestic OTA Mirror Acceleration (`OtaApkDownloader`)**: Automatically accelerates GitHub Release APK downloads on China broadband via `gh-proxy.com` / `ghproxy.net` / `ghfast.top` with direct fallback.
> - **Release Artifact**: `LiveTelly-v1.6.1-release.apk` (`3.56 MB`, SHA-256 `bc1fc727a4f8b298491e9ab0df6bb05da6bfdea4eb5604f29abff97153d0511f`).

## 🆕 v1.6.0 — Built-in Public-Domain Classic Cinema (🎬 视界影院)

> - **Public-Domain Classic Cinema VOD**: Open **MENU -> 🎬 视界影院** to browse 7 categories (`精选经典`, `热门电影`, `黑白悬疑`, `经典科幻`, `经典喜剧`, `经典动画`, `历史纪录片`), 13 instant-load curated classics, and live Internet Archive (`archive.org`) search with automatic MP4 playback.
> - **TV Remote VOD Controls & Resume**: Supports `←/→` ±15s seek, `OK` play/pause, VOD progress OSD, automatic per-movie resume (`VodProgressStore`), and `BACK` to return to live TV, plus one-click `iptv-org` public movie/classic/doc/animation M3U presets.
> - **Release Artifact**: `LiveTelly-v1.6.0-release.apk` (`3.56 MB`, SHA-256 `3b87010ce7c8b6dc829ca3758e979e83d8d3919ab8e7581cbac3d6d207327763`).

## 🆕 v1.5.2 — Hardware H.264 Green-Screen Fix & Decoder Recovery Watchdog

> - **TS/HLS Frame Boundary Fix**: Enabled `FLAG_DETECT_ACCESS_UNITS | FLAG_ALLOW_NON_IDR_KEYFRAMES` in `DefaultHlsExtractorFactory` & `DefaultExtractorsFactory`, eliminating Allwinner `cedarc` H.264 slice/field corruption and green-screen artifacts.
> - **Auto-Fallback Decoder Watchdog**: Added `AnalyticsListener` dropped-frame & codec-error recovery to automatically reset or fall back to software decoding (`c2.android.avc.decoder`) on problematic streams.
> - **Release Artifact**: `LiveTelly-v1.5.2-release.apk` (`3.5 MB`, SHA-256 `c01d790dc191d209da03cda94b32e3c9cc89921cd2ce46138d95c6fa64b23642`).

## 🆕 v1.5.1 — Real-Device EPG Reliability Fix & Full TV-Box Verification

> - **Fast EPG Failover & Clean Titles**: Prioritized `epg.51zmt.top:8001/api/diyp/` as the primary EPG source, stripped noisy `--免费使用` title suffixes, and bypassed failure cooldowns on explicit `GUIDE` / schedule lookups.
> - **Verified on Dangbei DBBOX-A2**: Full end-to-end real hardware verification of playback, EPG full-day schedule, group manager, `:8989` LAN console APIs, and anti-tamper signature check.
> - **Release Artifact**: `LiveTelly-v1.5.1-release.apk` (`3.5 MB`, SHA-256 `205ad1e239da8344df497e63cc085e5a0ffafdb80286c7471a4ba40bf5902d20`).

## 🆕 v1.5.0 — EPG Schedule & Catch-Up Replay, Group Management, Config Backup & CI

> - **Full-Day EPG Schedule & Catch-Up Replay**: Press `GUIDE` or open **📅 今日节目单 / 回看** in MENU to browse today's full schedule and replay past shows on `catchup` / `playseek`-enabled IPTV streams (`CatchupProtocol`).
> - **Group Hide & Pin Management**: Hide unwanted groups or pin favorite groups via **📂 分组管理** on TV or remotely via the LAN phone console (`GroupPreferenceStore`).
> - **One-Click JSON Backup & Restore + GitHub Actions CI**: Export/restore all settings & M3U sources via `livetelly-backup.json` in the LAN console (`AppConfigBackup`), plus automated `.github/workflows/android-ci.yml` unit-test & build CI.
> - **Release Artifact**: `LiveTelly-v1.5.0-release.apk` (`3.5 MB`, SHA-256 `84ac7d891a346d43c35aa4e89dddd8d875cd6e242606635ba3d56950e055ed03`).

## 🆕 v1.4.0 — One-Click TV OTA, Drawer EPG, Decoder Switch & LAN Phone Remote Console

> - **One-Click TV OTA Install**: In-app streaming APK download with progress bar and automatic system installer launch (`OtaApkDownloader` + `FileProvider`), plus QR download fallback.
> - **Drawer Inline EPG & Playback Power-Ups**: Channel drawer shows currently airing EPG titles inline; MENU adds persisted **HW / SW Decoder Mode** switching and **Previous-Channel Recall** (`KEYCODE_LAST_CHANNEL`).
> - **LAN Phone Remote & Multi-Source Manager**: Scan the TV QR code to search all channels from your phone keyboard, tap to switch channels on TV, use remote buttons, and manage multiple saved M3U subscription profiles.
> - **Release Artifact**: `LiveTelly-v1.4.0-release.apk` (`3.5 MB`, SHA-256 `fc839288f16a71e085876235d4381eb659efc96fd13718e54c17097e405a7040`).

## 🆕 v1.3.0 — About & Update Checker + Code-Level Anti-Tamper (`SignatureMark`)

> - **About & Dual-Channel Update Check**: New **关于与更新** dialog in MENU showing version, maintainer (`qaqmin / min09577`), official GitHub/Codeberg URLs, repo QR code, live signature status, and one-click **检查更新** (GitHub primary + Codeberg fallback with QR APK download).
> - **Code-Level Provenance & Anti-Tamper**: TiebaLite-style `SignatureMark` with AES-128-CTR encrypted authorship watermark, runtime package & signing-cert SHA-256 verification, `BuildConfig` fields, and `AndroidManifest.xml` `<meta-data>`.
> - **Release Artifact**: `LiveTelly-v1.3.0-release.apk` (`3.5 MB`, SHA-256 `4e23517f360b5b9d0a7421afc972406637b22efc7c634055afc30e0b84eaf814`).

## 🆕 v1.2.0 — EPG Program Guide, Multi-Line Speed Test, Boot Auto-Start & LAN QR M3U Upload

> - **EPG Program Guide**: Live current/next program info and cyan progress bar in the Cinema OSD with smart channel name normalization (`CCTV1`–`CCTV17`, satellite channels) and per-day caching.
> - **Multi-Line Speed Test & Auto-Switch**: Parallel TTFB latency probing (**⚡ 测速优选线路**) to lock onto the fastest live line, plus a persisted **卡顿自动切源** toggle in MENU.
> - **Boot Auto-Start & LAN QR Push**: Persisted **开机自启** toggle (`BootReceiver`) and built-in **📱 扫码传源** LAN HTTP server + QR code dialog for pushing M3U URLs or uploading local `.m3u` files directly from a phone.
> - **Release Artifact**: `LiveTelly-v1.2.0-release.apk` (`3.5 MB`, SHA-256 `6223ce1a692ebb869d225a7de3e1d55953cf28dd3f607c6bbc0a5c477ec39a3e`).

## 🆕 v1.1.0 — Cinema TV UI Overhaul, Disk Cache & 0–9 Numeric Zapping

> - **Cinema TV UI**: New obsidian-glass Cinema OSD Info Bar (channel number, live clock, resolution/codec badges, remote hints), dual-column glass channel drawer with focus-driven group preview, floating MENU dock, translucent buffering pill, and numeric zap overlay.
> - **Faster Startup & Zapping**: New 6-hour local `IptvCacheStore` disk snapshot for instant cold-start channel lists, non-blocking cloud update check, tuned Media3 `DefaultLoadControl` (`800ms` playback buffer), and snappier `350ms` zap debounce.
> - **TV Remote Power Features**: `0–9` direct numeric channel zapping, `INFO` key OSD toggle, persisted **Up/Down Direction (Normal / Inverted)** toggle in MENU, and unified Android 6–15 `OnBackPressedCallback` back navigation.
> - **Release Artifact**: `LiveTelly-v1.1.0-release.apk` (`3.5 MB`, SHA-256 `107c5a3c8ece166fb362fe08e24669027dbfbe31792b89294ef0d2a3af6c21a6`).

## 🆕 v1.0.1 — CCTV Sniffer Precision & Stale Callback Guard

> ### 🛡️ Zero Telemetry Hijack on Physical TV Boxes
> - **Strict Path-Based HLS Filter (`CctvSniffFilter`)**: Requires the URL path (not query params) to end with `.m3u8` and blocks CCTV telemetry/analytics hosts (`p.data.cctv.com`, `data.cctv.com`, etc.), preventing false manifest errors.
> - **Generation-Locked Sniffer (`sniffTargetGeneration`)**: Stale WebView callbacks from previous channels are strictly ignored once a channel switches to direct hardware decoding.
> - **Real Hardware Verified**: Passed full automated testing on Dangbei DBBOX-A2 (`OMX.allwinner.video.decoder.avc`, 0.8–1.1s channel zap to 720p/1080p).
> - **Release Artifact**: `LiveTelly-v1.0.1-release.apk` (`3.5 MB`, SHA-256 `3c2b6d97156258daf5320f37708be4c2cc950cf36a35a861b17c42bb27be2ded`).

## 🆕 v1.0.0 — Initial Standalone Release (Split from BTelly v4.0.24)

> ### 🚀 Independent TV Live Channel Experience
> - **Clean Module Extraction**: Separated BTelly `v4.0.24`'s live channel engine (`MarmotLiveActivity`, `MarmotLiveData`, `IptvSourceRepository`, `IptvM3uParser`, `ChannelHealthFilter`, `FavoriteChannelStore`, `HuyaDirectProvider`, `FocusLockRecyclerView`) into a standalone `3.5 MB` Android TV app.
> - **Standalone Menu Enhancements**: Added in-menu **M3U Source Subscription** dialog (ported from BTelly settings with instant reload) and persistent **Aspect Ratio (Fit / Fill / Zoom)** cycling.
> - **Dedicated Release Signing**: Signed with a dedicated private keystore (`livetelly_qaqmin`).
> - **Release Artifact**: `LiveTelly-v1.0.0-release.apk` (`3.5 MB`, SHA-256 `11b3f22608f9eda5b3bd323d88d4752fbed99c66607f0ac44a34a3625a8f5972`).

---

## 📖 Disclaimer

> **⚠️ Notice:** This software and its source code are for learning and communication only. Commercial use is strictly prohibited. All live streams come from public networks or user-supplied M3U subscriptions.
