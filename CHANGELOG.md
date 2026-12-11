# Changelog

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
