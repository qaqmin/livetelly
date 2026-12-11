// LiveTelly (视界频道) - Copyright (C) 2026 qaqmin <https://github.com/qaqmin/livetelly>
package com.livetelly.tv.feature.marmot.update

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.TimeUnit

/**
 * 电视端应用内一键 OTA 下载与安装器（v1.6.1：支持国内 GitHub 镜像自动加速兜底）。
 */
object OtaApkDownloader {

    private val GITHUB_MIRROR_PREFIXES = listOf(
        "https://gh-proxy.com/",
        "https://ghproxy.net/",
        "https://ghfast.top/"
    )

    private val client: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(25, TimeUnit.SECONDS)
            .followRedirects(true)
            .followSslRedirects(true)
            .build()
    }

    fun updateApkFile(context: Context): File {
        val dir = File(context.cacheDir, "updates").apply { mkdirs() }
        return File(dir, "LiveTelly-update.apk")
    }

    /** 为 GitHub Release 下载链接生成「国内镜像优先 + 官方直连兜底」候选列表。 */
    fun buildCandidateDownloadUrls(downloadUrl: String): List<String> {
        val clean = downloadUrl.trim()
        if (!isValidDownloadUrl(clean)) return emptyList()
        if (!clean.startsWith("https://github.com/", ignoreCase = true)) {
            return listOf(clean)
        }
        return GITHUB_MIRROR_PREFIXES.map { "$it$clean" } + clean
    }

    /**
     * 流式下载 APK 到 cacheDir/updates/LiveTelly-update.apk，并回调 0..100 进度。
     */
    fun downloadSync(
        context: Context,
        downloadUrl: String,
        onProgress: (percent: Int, downloadedBytes: Long, totalBytes: Long) -> Unit
    ): File? {
        val candidates = buildCandidateDownloadUrls(downloadUrl)
        if (candidates.isEmpty()) return null
        val target = updateApkFile(context)
        val tmp = File(target.parentFile, "LiveTelly-update.apk.part")

        for (candidateUrl in candidates) {
            val file = downloadSingleUrl(candidateUrl, tmp, target, onProgress)
            if (file != null) return file
        }
        return null
    }

    private fun downloadSingleUrl(
        url: String,
        tmp: File,
        target: File,
        onProgress: (percent: Int, downloadedBytes: Long, totalBytes: Long) -> Unit
    ): File? {
        return runCatching {
            if (tmp.exists()) tmp.delete()
            val req = Request.Builder()
                .url(url)
                .header("User-Agent", "LiveTelly/${com.livetelly.tv.BuildConfig.VERSION_NAME} (Android TV)")
                .build()
            client.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return null
                val body = resp.body ?: return null
                val total = body.contentLength()
                var downloaded = 0L
                var lastReported = -1
                body.byteStream().use { input ->
                    FileOutputStream(tmp).use { output ->
                        val buf = ByteArray(16 * 1024)
                        while (true) {
                            val n = input.read(buf)
                            if (n <= 0) break
                            output.write(buf, 0, n)
                            downloaded += n
                            val pct = if (total > 0) ((downloaded * 100) / total).toInt().coerceIn(0, 100) else 0
                            if (pct != lastReported) {
                                lastReported = pct
                                onProgress(pct, downloaded, total)
                            }
                        }
                        output.flush()
                    }
                }
            }
            if (tmp.length() < 100_000L) {
                tmp.delete()
                return null
            }
            if (target.exists()) target.delete()
            tmp.renameTo(target)
            target
        }.onFailure {
            runCatching { tmp.delete() }
        }.getOrNull()
    }

    fun isValidDownloadUrl(url: String): Boolean =
        url.startsWith("https://", ignoreCase = true) || url.startsWith("http://", ignoreCase = true)

    /** 调用系统包安装器安装已下载的新版 APK。 */
    fun launchInstaller(context: Context, apkFile: File): Boolean {
        return runCatching {
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", apkFile)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }
}
