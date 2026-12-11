<p align="center">
  <a href="README.md">English</a> | <a href="README.zh-CN.md">简体中文</a> | <b>日本語</b> | <a href="README.ko.md">한국어</a>
</p>

# <p align="center">LiveTelly · 视界频道</p>
<p align="center"><strong>BTelly (B视机) から独立分離された Android TV ライブチャンネルアプリ | Media3 ネイティブハードウェアデコード · IPTV & カスタム M3U 対応 | リモコン完全対応 | 3.5 MB · 広告なし</strong></p>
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

> ### 📌 プロジェクトの由来 — BTelly (B视机) からの分離モジュール
> **LiveTelly (视界频道)** は、**[BTelly (B视机)](https://github.com/qaqmin/btelly)（`v4.0.24`）** の「チャンネル（频道）」機能を独立した Android TV 専用アプリとして分離・再構築したプロジェクトです。
>
> Media3 ExoPlayer ネイティブ再生、公式 CCTV ストリーム取得、厳選 IPTV / Huya WUP 直接再生、死活フィルタリング、D-Pad リモコン操作など BTelly のライブ視聴体験をそのまま継承しつつ、Bilibili 関連コードや X5 TBS・IjkPlayer を完全に除去しました。独立パッケージ名 `com.livetelly.tv` により BTelly と共存インストール可能です。

---

## ✨ 主な特徴

| 機能 | 説明 |
|------|------|
| 🧩 **BTelly からの純粋分離** | [BTelly](https://github.com/qaqmin/btelly) `v4.0.24` のチャンネル機能を抽出、`com.livetelly.tv` で共存可能 |
| 🎬 **Media3 ハードウェアデコード** | Media3 ExoPlayer `1.9.3` + IPv4 優先 OkHttp 接続プールによる高速・安定再生 |
| 🔗 **カスタム M3U 購読管理** | TV の `MENU` バーから直接 M3U URL を登録・即時リロード可能 |
| 🧹 **端末内デッドリンク除去** | `ChannelHealthFilter`（ホスト単位 1 リクエスト・24 時間キャッシュ・自動スキップ） |
| 🎮 **Android TV 完全対応** | `FocusLockRecyclerView`、`LEANBACK_LAUNCHER`、`CH+/CH-`・`OK`・`MENU`・画面比率切替（フィット / フル / ズーム） |
| ⚡ **超軽量 3.5 MB** | R8 最適化済み、`LiveTelly-v1.7.1-release.apk`（SHA-256: `4c354862ead754e7c2a3cbf89406bb70485b8c6b241bcec9344d93c4a30f9fdc`） |

---

## ☕ 任意スポンサー

<p align="center">
    <img src="docs/images/sponsor_qr.png" alt="Sponsor QR (Binance · BEP-20)" width="360">
</p>
<p align="center"><i>Binance Wallet QR · USDT · BNB Smart Chain / BEP-20</i></p>
