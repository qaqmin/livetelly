# Changelog

## v1.0.1 (2026-12-11)
- **Fix CCTV Sniffer Telemetry Hijack**: Added `CctvSniffFilter` (verifying `.m3u8` strictly on URL path and blocking `p.data.cctv.com` / analytics / ad hosts) and `sniffTargetGeneration` guard so stale WebView teardown beacons can never interrupt active Media3 hardware playback.
- **Real TV-Box Verified**: Tested on Dangbei DBBOX-A2 (Android 12, `armeabi-v7a`, `OMX.allwinner.video.decoder.avc`): CCTV-13 (`1280×720` in `1.11s`), CCTV-1 (`1280×720` in `0.81s`), and CCTV-2 (`1920×1080` in `1.07s`) with zero interruptions.
- **Release Artifact**: `LiveTelly-v1.0.1-release.apk` (`3.5 MB`, SHA-256 `3c2b6d97156258daf5320f37708be4c2cc950cf36a35a861b17c42bb27be2ded`).

## v1.0.0 (2026-12-10)
- **Standalone Extraction from BTelly (`v4.0.24`)**: Separated BTelly's live channel module (`MarmotLiveActivity`, `MarmotLiveData`, `IptvSourceRepository`, `IptvM3uParser`, `ChannelHealthFilter`, `FavoriteChannelStore`, `HuyaDirectProvider`, `FocusLockRecyclerView`) into an independent Android TV app (`com.livetelly.tv`).
- **Android TV Adaptation**: Added `LEANBACK_LAUNCHER`, `320x180dp` TV banner, adaptive dark cinema icon, multi-resolution `dimens` (720p–4K), `CH+/CH-`, `SETTINGS`, `INFO`, and `BOOKMARK` remote shortcuts.
- **Standalone Menu Additions**: Added in-menu **M3U Source Subscription** dialog with instant refresh and persisted **Aspect Ratio (Fit / Fill / Zoom)** cycling.
- **Lightweight Release**: Removed all Bilibili, X5 TBS, and IjkPlayer dependencies; R8-shrunk signed APK is `3.5 MB` (`LiveTelly-v1.0.0-release.apk`, SHA-256 `11b3f22608f9eda5b3bd323d88d4752fbed99c66607f0ac44a34a3625a8f5972`).
