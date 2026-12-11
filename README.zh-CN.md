<p align="center">
  <a href="README.md">English</a> | <b>简体中文</b> | <a href="README.ja.md">日本語</a> | <a href="README.ko.md">한국어</a>
</p>

# <p align="center">视界频道 · LiveTelly</p>
<p align="center"><strong>从 B视机 (BTelly) 独立分离的 Android TV 电视直播软件 | Media3 全原生硬解 · 内置精选 IPTV 与自定义 M3U | 深度遥控器 & Leanback 适配 | 3.5 MB · 无广告</strong></p>
<p align="center">
    <a href="https://github.com/qaqmin/livetelly/releases/latest">
        <img alt="Latest Release" src="https://img.shields.io/github/v/release/qaqmin/livetelly?style=flat&color=blue">
    </a>
    <a href="https://codeberg.org/min09577/livetelly/releases">
        <img alt="Codeberg Mirror" src="https://img.shields.io/badge/Codeberg-镜像-2185D0?logo=codeberg&logoColor=white">
    </a>
    <img alt="API" src="https://img.shields.io/badge/API-23%2B-brightgreen">
    <img alt="Android TV" src="https://img.shields.io/badge/Android%20TV-Leanback%20就绪-blue">
    <img alt="APK Size" src="https://img.shields.io/badge/APK-3.5%20MB-informational">
</p>

---

> ### 📌 项目来源声明 — 从 B视机 (BTelly) 独立分离的「频道」板块
> **视界频道（LiveTelly）** 是从 **[B视机（BTelly）](https://github.com/qaqmin/btelly)（`v4.0.24`）** 项目中完整抽离出来的独立「频道」板块应用。
>
> 本项目保留了 B视机经过真机验证的全部电视直播核心能力——原生 Media3 ExoPlayer 硬件解码、官方央视无头嗅探与纯净直连回退、内置精选 IPTV 与虎牙 WUP 官方直连、本地限速死链过滤，以及完整的 Android TV 遥控器交互适配；同时彻底移除了 B 站业务、X5 TBS 内核与 IjkPlayer 等重型依赖。采用独立包名 `com.livetelly.tv`，可与 B视机（`com.btelly`）在电视盒子上无缝并存安装。

> ### 👤 维护者小记
> 当你发现本仓库有一阵子没发新版本或修 Bug 时，维护者大概率正在 **旅游、送外卖、打游戏、写小说**，
> 或者穿梭在 **美/韩/日股与外汇市场** 之间——也可能正在领失业金。人生剧本从不单调。
>
> 但请放心：**每一个反馈的 Bug 都会被逐一排查并修复。**
>
> - 📺 **适配设备**：Android TV 电视盒子与智能电视（支持 `arm64-v8a` + `armeabi-v7a`，兼容当贝盒子 H5 等 32 位/64 位设备）
> - 🌐 **双平台同步**：主仓库 [GitHub (`qaqmin/livetelly`)](https://github.com/qaqmin/livetelly)，镜像仓库 [Codeberg (`min09577/livetelly`)](https://codeberg.org/min09577/livetelly)

---

## ☕ 自愿赞赏

本项目完全利用业余时间用爱发电，如果它恰好帮你省去了折腾电视直播源的时间，欢迎随缘打赏，你的支持是持续维护的最大动力。

当然完全自愿，无需有任何压力——觉得好用的话，点一个 **Star** 就是莫大的鼓励。

<p align="center">
    <img src="docs/images/sponsor_qr.png" alt="Sponsor QR (Binance · BEP-20)" width="360">
</p>

<p align="center"><i>Binance 钱包二维码 · USDT · BNB Smart Chain / BEP-20</i></p>

---

## ✨ 为什么选择视界频道

| 特性 | 说明 |
|------|------|
| 🧩 **源自 B视机独立板块** | 从 [B视机 (BTelly)](https://github.com/qaqmin/btelly) `v4.0.24`「频道」模块完整抽离，独立包名 `com.livetelly.tv` 可与 B视机并存 |
| 🎬 **全原生 Media3 硬件解码** | 基于 Media3 ExoPlayer `1.9.3` + IPv4 优先 OkHttp 连接池，彻底告别 X5 WebView 假死与转圈 |
| 📡 **央视官方 + 精选 IPTV + 虎牙直连** | 1×1 无头系统 WebView 瞬时嗅探央视官方 HLS + 纯净直连回退 + 内置精选 M3U + 虎牙 WUP 官方直连 |
| 🔗 **内置 M3U 订阅管理** | 在电视 `MENU` 菜单即可直接配置自定义 M3U 订阅链接或恢复内置精选源，保存后立即生效 |
| 🧹 **本地限速死链过滤** | `ChannelHealthFilter` 按主机去重（每主机仅 1 次轻量探测、24 小时缓存、纯 IPv4 自动跳过 IPv6）+ 断流自动跳台 |
| ⭐ **收藏夹与上次频道续播** | 持久化 `★ 我的收藏` 分组，冷启动自动跨分组恢复上次观看频道 |
| 🎮 **B视机同级 TV 遥控适配** | 双栏 `FocusLockRecyclerView` 防长按焦点飞出；完整支持 `OK`、方向键、`CH+/CH-`、`MENU`、`收藏键` 与双击返回退出 |
| 📐 **画面比例 & 多分辨率适配** | 新增记忆式「适配 / 拉伸 / 裁剪」画面比例切换，完整沿用 720p / 1080p / 2K / 4K 多档 `dimens` |
| ⚡ **极致轻量（仅 3.5 MB）** | R8 混淆压缩与资源精简，开屏直进直播画面，无冗余启动页 |
| 🚫 **纯净无广告** | 无开屏广告、无统计追踪、无需登录账号 |

---

## 🎮 电视遥控器快捷键

| 按键 | 功能 |
|------|------|
| `OK / 确认键` | 弹出双栏频道抽屉（左侧分组 + 右侧频道列表） |
| `上 / 下` 或 `CH+ / CH-` | 同分组内切换上/下一个频道（600ms 防抖连按切台） |
| `左 / 右` | 快速切换上/下一个频道分组 |
| `MENU / 设置 / 信息键` | 弹出底部快捷菜单（画质/多线路切换、收藏、画面比例、过滤失效频道、字幕开关、M3U 订阅管理、刷新频道源） |
| `收藏键 (BOOKMARK)` | 一键收藏 / 取消收藏当前频道 |
| `返回键` | 关闭浮层，或 2 秒内双击退出应用 |

---

## 🆕 v1.7.2 — 修复全志盒子影院点播绿屏花屏 & 优化遥控器焦点体验

> - **全志硬解绿屏根治**：修复 `decoder_soft_preferred` 启动读取顺序，并在全志 CedarC 设备播放视界影院多 slice H.264 片源（如《航拍中国》）时自动切换 `c2.android.avc.decoder` 软解防绿屏，退出影院自动恢复。
> - **影院遥控器交互优化**：片单列表新增青色电视焦点高亮框，`🔍 搜片` 前置至顶部最左侧，播放态 `MENU` 保留 `🎬 影院换片` 入口。
> - **发布产物**：`LiveTelly-v1.7.2-release.apk`（`3.56 MB`，SHA-256：`75033a38749b7c2640382dc07f0a2cad10a41dac0c923c7e72bc964d25328468`）。

## 🆕 v1.7.1 — 修复手机 `:8989` 搜片推电视 Release 混淆问题

> - **R8 混淆修复 (`proguard-rules.pro`)**：保留 `LanM3uServer$RemoteCinemaItem` 等全部局域网控制台 DTO 字段名，修复 Release 包 `/api/cinema/search` 返回字段被混淆为 `a~f` 的实机问题。
> - **发布产物**：`LiveTelly-v1.7.1-release.apk`（`3.56 MB`，SHA-256：`4c354862ead754e7c2a3cbf89406bb70485b8c6b241bcec9344d93c4a30f9fdc`）。

## 🆕 v1.7.0 — 视界影院 2.0（追剧历史 / 自动连播 / 倍速）、手机搜片推电视与按频道记忆软解

> - **视界影院 2.0 (`VodHistoryStore`)**：新增 **🕒 最近观看** 分类、选集播完自动连播下一集、播放中 `↑/↓` 切集，以及点播 `MENU` **⏩ 播放倍速**（`1.0x / 1.25x / 1.5x / 2.0x`）。
> - **手机 `:8989` 搜片推电视 (`LanM3uServer`)**：手机浏览器打开局域网控制台即可直接中文搜片并一键推送到电视播放。
> - **按频道记忆软解 (`ChannelDecoderMemory`)**：曾触发硬件解码异常自动降级软解的频道会被记住，下次切回直接软解秒开。
> - **发布产物**：`LiveTelly-v1.7.0-release.apk`（`3.56 MB`，SHA-256：`8481735294a71ffabc771b90d0879fd6e966bded0872d1d3faca66b2e07ef942`）。

## 🆕 v1.6.2 — 修复央视网视界影院 HLS 子分片 404（优先 `hls_h5e_url` 1080p/720p）

> - **央视网高清直连修复 (`PublicDomainMovieRepository`)**：真机实测定位到央视网旧字段 `hls_url` 的 `2000.m3u8` 子列表返回 HTTP 404，现改为优先解析 `manifest.hls_h5e_url`（`dh5.cntv.cdn20.com/asp/h5e/hls/main/...` 标准未加密 720p/1080p VOD HLS），国内宽带直连秒播。
> - **发布产物**：`LiveTelly-v1.6.2-release.apk`（`3.56 MB`，SHA-256：`b960887d1331b1c323b218901c5c6e85d0f2f875599e6b98deb2928ca7bac8ee`）。

## 🆕 v1.6.1 — 视界影院国内直连央视官方片库与 OTA 镜像加速

> - **国内宽带免翻秒播（「🎬 视界影院」）**：新增 **国内精选**（10 部实测可播的央视官方高清纪录片与四大名著剧集：《航拍中国》《舌尖上的中国》《河西走廊》《大国重器》《如果国宝会说话》《三国演义》《红楼梦》等）、**央视热剧 / 经典动画**（支持选集点播）、**纪录片库**、**影视专题** 与 **🔍 中文搜片**，直连央视网国内 CDN 高清 HLS；原有 Internet Archive 保留为 **海外公版** 分区。
> - **电视端 OTA 国内加速 (`OtaApkDownloader`)**：内置更新下载器自动为 GitHub Release 链接启用国内加速镜像兜底，大幅缩短国内宽带升级下载耗时。
> - **发布产物**：`LiveTelly-v1.6.1-release.apk`（`3.56 MB`，SHA-256：`bc1fc727a4f8b298491e9ab0df6bb05da6bfdea4eb5604f29abff97153d0511f`）。

## 🆕 v1.6.0 — 内置公版经典电影点播「🎬 视界影院」

> - **内置公版免费电影库 (`PublicDomainMovieRepository`)**：按 `MENU` 选择 **「🎬 视界影院」** 即可秒开 13 部实测可播的公版经典电影（《将军号》《卓别林经典喜剧合集》《女友礼拜五》《福尔摩斯》《活死人之夜》《大都会》等），并支持 7 大分类浏览与关键词在线搜片，全部基于合法公开的 Internet Archive (`archive.org`) 官方接口自动解析直连 MP4。
> - **遥控器点播播控与断点续播 (`VodProgressStore`)**：点播影片支持 `←/→` 快退/快进 15 秒、`OK` 暂停/继续、影院级进度 OSD、自动记录观影断点下次续播，按 `BACK` 一键返回电视直播；同时内置 `iptv-org` 公开电影/经典/纪录片/动画 M3U 轮播源一键订阅。
> - **发布产物**：`LiveTelly-v1.6.0-release.apk`（`3.56 MB`，SHA-256：`3b87010ce7c8b6dc829ca3758e979e83d8d3919ab8e7581cbac3d6d207327763`）。

## 🆕 v1.5.2 — 根治硬解花屏绿屏与解码异常自动恢复

> - **修复 TS/HLS 帧边界切分**：为 `DefaultHlsExtractorFactory` 与 `DefaultExtractorsFactory` 注入 `FLAG_DETECT_ACCESS_UNITS | FLAG_ALLOW_NON_IDR_KEYFRAMES`，彻底解决全志 `cedarc`（`OMX.allwinner.video.decoder.avc`）因多 Slice / 隔行场切分异常导致的花屏、绿屏问题（当贝 DBBOX-A2 实测 `CCTV-13` 报错从 `184 次/3秒` 降至 `0`）。
> - **解码器健康看门狗 (`AnalyticsListener`)**：实时监测连续异常丢帧与 `onVideoCodecError`，异常时自动重建解码器或降级至软解兼容模式（`c2.android.avc.decoder`）。
> - **发布产物**：`LiveTelly-v1.5.2-release.apk`（`3.5 MB`，SHA-256：`c01d790dc191d209da03cda94b32e3c9cc89921cd2ce46138d95c6fa64b23642`）。

## 🆕 v1.5.1 — 真机实测 EPG 源高可用修复与全功能实机验证

> - **EPG 源优先级与强制重试修复 (`EpgRepository`)**：针对当贝盒子真机实测中 `112114.xyz` 超时的问题，优先切换至高速稳定的 `epg.51zmt.top` 接口作为主源并保留多源兜底；自动清理节目名尾部的 `--免费使用` 水印；手动触发 `GUIDE` / 今日节目单时强制穿透失败冷却期。
> - **当贝 DBBOX-A2 真机全功能通过**：实测硬解直播、频道抽屉、遥控器 `GUIDE` 全天节目表、分组管理、`:8989` 手机控制台全部 API 及正版签名校验全部通过，零崩溃。
> - **发布产物**：`LiveTelly-v1.5.1-release.apk`（`3.5 MB`，SHA-256：`205ad1e239da8344df497e63cc085e5a0ffafdb80286c7471a4ba40bf5902d20`）。

## 🆕 v1.5.0 — 今日 EPG 节目表与回看、分组置顶/隐藏、配置一键备份与自动化 CI

> - **今日完整 EPG 节目单与回看 (`CatchupProtocol`)**：支持遥控器 `GUIDE` 键或 MENU 内 **📅 今日节目单 / 回看** 查看全天节目表并高亮正在播出节目，对支持 `catchup` / `playseek` 协议的 IPTV 源可直接点击回看已播节目。
> - **频道分组置顶与隐藏管理 (`GroupPreferenceStore`)**：支持在电视 MENU **📂 分组管理** 或手机局域网控制台自由隐藏不看的轮播组、置顶常用分组（并自带防全隐藏兜底保护）。
> - **全量配置 JSON 备份恢复与 GitHub Actions CI**：手机局域网控制台新增 **导出配置备份 (JSON)** 与 **导入配置恢复**（`AppConfigBackup`），换机秒还原；新增 `.github/workflows/android-ci.yml` 自动运行全套单元测试与编译校验。
> - **发布产物**：`LiveTelly-v1.5.0-release.apk`（`3.5 MB`，SHA-256：`84ac7d891a346d43c35aa4e89dddd8d875cd6e242606635ba3d56950e055ed03`）。

## 🆕 v1.4.0 — 电视一键 OTA 升级、抽屉内嵌 EPG、硬/软解切换与手机局域网控制台

> - **电视端一键 OTA 下载安装**：检查更新发现新版本后支持电视内直接流式下载（带实时进度条）并通过 `FileProvider` 自动拉起系统安装器，同时保留扫码下载兜底。
> - **抽屉内嵌 EPG、解码模式与回看上一台**：双栏频道抽屉在频道名下方即时显示当前正在播出的节目名；MENU 新增持久化 **解码模式（硬解优先 / 软解兼容）** 与 **↩ 返回上一台**（支持遥控器 `LAST_CHANNEL` 键）。
> - **手机局域网控制台（搜台 / 遥控 / 多源管理）**：复用内置局域网服务（`:8989`），手机扫码即可用手机键盘实时搜索全部频道并点击让电视切台、远程遥控换台/收藏，并支持保存、切换和删除多条 M3U 订阅源。
> - **发布产物**：`LiveTelly-v1.4.0-release.apk`（`3.5 MB`，SHA-256：`fc839288f16a71e085876235d4381eb659efc96fd13718e54c17097e405a7040`）。

## 🆕 v1.3.0 — 关于与双渠道检查更新、代码级防盗校验 (`SignatureMark`)

> - **关于页面与双渠道检查更新**：MENU 菜单新增 **关于与更新** 弹窗，展示当前版本、维护作者（`qaqmin / min09577`）、官方 GitHub / Codeberg 仓库地址、官方签名校验状态、仓库二维码，支持一键 **检查更新**（GitHub 主渠道 + Codeberg 备用镜像，发现新版本自动生成安装包下载二维码）。
> - **代码级防盗校验（参考 TiebaLite 架构）**：内置 `SignatureMark`（AES-128-CTR 加密作者与官方仓库水印 + 运行时包名与官方签名证书 SHA-256 校验）、`BuildConfig` 与 `AndroidManifest.xml` `<meta-data>` 原创声明，以及 `SignatureMarkTest` / `UpdateCheckerTest` 单元测试。
> - **发布产物**：`LiveTelly-v1.3.0-release.apk`（`3.5 MB`，SHA-256：`4e23517f360b5b9d0a7421afc972406637b22efc7c634055afc30e0b84eaf814`）。

## 🆕 v1.2.0 — EPG 电子节目单、多线并发测速、开机自启与局域网扫码传源

> - **EPG 电子节目单**：自动规范化频道名称（央视 / 卫视 / 4K / 高清后缀），在影院级底部 OSD 中实时展示**正在播出、下一档节目与青色播放进度条**，按天缓存且在无 EPG 源时优雅隐藏。
> - **多线路测速优选与卡顿自动切源**：MENU 新增 **⚡ 测速优选线路**（多线路并发 TTFB 测速并一键切换至最低延迟线路）及持久化 **卡顿自动切源（开 / 关）** 开关。
> - **开机自启与局域网扫码传源**：MENU 新增持久化 **开机自启（关 / 开）** 开关；内置轻量级局域网 HTTP 服务与大屏二维码弹窗（**📱 扫码传源**），手机同 Wi-Fi 扫码即可推送 M3U 链接、上传本地 `.m3u/.m3u8` 文件或一键恢复内置精选源。
> - **发布产物**：`LiveTelly-v1.2.0-release.apk`（`3.5 MB`，SHA-256：`6223ce1a692ebb869d225a7de3e1d55953cf28dd3f607c6bbc0a5c477ec39a3e`）。

## 🆕 v1.1.0 — 影院级大屏 UI 重构、本地缓存秒开与 0-9 数字直达换台

> - **影院级大屏 UI**：全新黑曜石玻璃底部 OSD 信息条（频道编号徽章、实时时钟、分辨率/编码角标、按键提示条）、双栏玻璃频道抽屉（分组计数、两位序号、青色发光焦点胶囊、焦点实时预览分组）、底部悬浮玻璃 MENU 菜单栏、半透明缓冲胶囊与右上角数字换台浮层。
> - **冷启动与切台加速**：新增 `IptvCacheStore`（6 小时本地磁盘缓存，重启秒出列表）、云端更新后置不阻塞首帧、Media3 直播低延迟缓冲调优（`800ms` 起播），连续切台防抖压缩至 `350ms`（当贝 DBBOX-A2 实测冷启至硬解出画约 2.5 秒）。
> - **电视遥控器增强**：新增 `0–9` 数字键直达换台（`1.4s` 自动确认或 `OK` 立即跳转）、`INFO` 键唤出/隐藏信息条、MENU 内持久化 **切台方向（正序 / 反转）**，并全面适配 Android 13–15 预测性返回手势（`OnBackPressedCallback`）。
> - **发布产物**：`LiveTelly-v1.1.0-release.apk`（`3.5 MB`，SHA-256：`107c5a3c8ece166fb362fe08e24669027dbfbe31792b89294ef0d2a3af6c21a6`）。

## 🆕 v1.0.1 — 央视嗅探精准过滤与防过期回调抢占

> ### 🛡️ 根治真机播放中途被埋点请求打断
> - **路径级 HLS 过滤器（`CctvSniffFilter`）**：严格校验 URL 路径（而非查询参数）以 `.m3u8` 结尾，拦截 `p.data.cctv.com` 等统计埋点域名，杜绝误判导致的 `ERROR_CODE_PARSING_MANIFEST_MALFORMED`。
> - **代数锁隔离（`sniffTargetGeneration`）**：切入直连硬解或切换频道后，自动屏蔽旧 WebView 卸载期残留回调，确保硬解画面持续稳定播放。
> - **真机实测通过**：已在当贝盒子 DBBOX-A2（`OMX.allwinner.video.decoder.avc`）全自动复测，CCTV-13 / CCTV-1 / CCTV-2 实现 0.8–1.1 秒秒开 720p/1080p 硬解无中断。
> - **发布产物**：`LiveTelly-v1.0.1-release.apk`（`3.5 MB`，SHA-256：`3c2b6d97156258daf5320f37708be4c2cc950cf36a35a861b17c42bb27be2ded`）。

## 🆕 v1.0.0 — 独立首发版（分离自 B视机 v4.0.24）

> ### 🚀 轻量化独立电视直播体验
> - **完整抽离频道引擎**：从 B视机 `v4.0.24` 独立分离 `MarmotLiveActivity`、`MarmotLiveData`、`IptvSourceRepository`、`IptvM3uParser`、`ChannelHealthFilter`、`FavoriteChannelStore`、`HuyaDirectProvider` 与 `FocusLockRecyclerView`，打造仅 `3.5 MB` 的纯电视直播应用。
> - **独立版菜单增强**：在底部 `MENU` 快捷栏内置「频道源订阅 (M3U)」TV 弹窗（保存即刷新）与「画面比例（适配 / 拉伸 / 裁剪）」持久化切换。
> - **独立签名体系**：启用专属私有签名密钥（`livetelly_qaqmin`）。
> - **发布产物**：`LiveTelly-v1.0.0-release.apk`（`3.5 MB`，SHA-256：`11b3f22608f9eda5b3bd323d88d4752fbed99c66607f0ac44a34a3625a8f5972`）。

---

## 📖 免责声明

> **⚠️ 声明：** 本软件及源代码仅限技术学习与交流使用，严禁用于任何商业用途。应用内频道流均来自公开网络或用户自定义 M3U 订阅。
