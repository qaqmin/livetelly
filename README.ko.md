<p align="center">
  <a href="README.md">English</a> | <a href="README.zh-CN.md">简体中文</a> | <a href="README.ja.md">日本語</a> | <b>한국어</b>
</p>

# <p align="center">LiveTelly · 视界频道</p>
<p align="center"><strong>BTelly (B视机) 에서 독립 분리된 Android TV 라이브 채널 앱 | Media3 네이티브 하드웨어 디코딩 · IPTV & 커스텀 M3U 지원 | TV 리모컨 완벽 대응 | 3.5 MB · 광고 없음</strong></p>
<p align="center">
    <a href="https://github.com/qaqmin/livetelly/releases/latest">
        <img alt="Latest Release" src="https://img.shields.io/github/v/release/qaqmin/livetelly?style=flat&color=blue">
    </a>
    <a href="https://codeberg.org/min09577/livetelly/releases">
        <img alt="Codeberg Mirror" src="https://img.shields.io/badge/Codeberg-Mirror-2185D0?logo=codeberg&logoColor=white">
    </a>
    <img alt="API" src="https://img.shields.io/badge/API-23%2B-brightgreen">
    <img alt="Android TV" src="https://img.shields.io/badge/Android%20TV-Leanback%20Ready-blue">
</p>

---

> ### 📌 프로젝트 출처 — BTelly (B视机) 에서 분리된 독립 모듈
> **LiveTelly (视界频道)** 는 **[BTelly (B视机)](https://github.com/qaqmin/btelly) (`v4.0.24`)** 의 「채널(频道)」 모듈을 독립된 Android TV 앱으로 분리한 프로젝트입니다.
>
> Media3 ExoPlayer 하드웨어 디코딩, 공식 CCTV 스트림 재생, 기본 IPTV / Huya WUP 직결, 로컬 데드링크 필터링 및 TV 리모컨 최적화 경험을 그대로 유지하면서 Bilibili / X5 TBS / IjkPlayer 의존성을 모두 제거했습니다. 독립 패키지명(`com.livetelly.tv`)으로 BTelly와 함께 설치할 수 있습니다.

---

## ✨ 주요 기능

| 기능 | 설명 |
|------|------|
| 🧩 **BTelly 채널 모듈 독립 분리** | [BTelly](https://github.com/qaqmin/btelly) `v4.0.24` 기반, `com.livetelly.tv` 독립 패키지 |
| 🎬 **Media3 네이티브 하드웨어 디코딩** | Media3 ExoPlayer `1.9.3` + IPv4 우선 OkHttp 풀 기반 안정 재생 |
| 🔗 **커스텀 M3U 구독 관리** | TV `MENU` 바에서 바로 M3U URL 입력 및 즉시 새로고침 지원 |
| 🧹 **로컬 데드링크 필터링** | `ChannelHealthFilter` (호스트당 1회 프로브, 24시간 캐시, 끊긴 채널 자동 건너뛰기) |
| 🎮 **Android TV 완벽 대응** | `FocusLockRecyclerView`, `LEANBACK_LAUNCHER`, `CH+/CH-`·`OK`·`MENU`, 화면 비율 전환(맞춤/채움/확대) |
| ⚡ **초경량 3.5 MB** | R8 최적화 완료, `LiveTelly-v1.7.0-release.apk` (SHA-256: `8481735294a71ffabc771b90d0879fd6e966bded0872d1d3faca66b2e07ef942`) |

---

## ☕ 자율 후원

<p align="center">
    <img src="docs/images/sponsor_qr.png" alt="Sponsor QR (Binance · BEP-20)" width="360">
</p>
<p align="center"><i>Binance Wallet QR · USDT · BNB Smart Chain / BEP-20</i></p>
