// LiveTelly (视界频道) - Copyright (C) 2026 qaqmin <https://github.com/qaqmin/livetelly>
package com.livetelly.tv.feature.marmot.update

import com.google.gson.JsonParser
import com.livetelly.tv.SignatureMark
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

/**
 * 双渠道版本更新检测器（主渠道 GitHub，备用镜像 Codeberg，参考 TiebaLite UpdateDownloader）。
 */
object UpdateChecker {

    private const val GITHUB_LATEST_API = "https://api.github.com/repos/qaqmin/livetelly/releases/latest"
    private const val CODEBERG_RELEASES_API = "https://codeberg.org/api/v1/repos/min09577/livetelly/releases?limit=1"

    data class ReleaseInfo(
        val tagName: String,
        val notes: String,
        val pageUrl: String,
        val apkDownloadUrl: String?,
        val sourceChannel: String
    )

    private val client: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(6, TimeUnit.SECONDS)
            .followRedirects(true)
            .build()
    }

    /** 比较 SemVer 版本号，判断 remoteTag 是否高于 currentVersion。 */
    fun isNewerVersion(remoteTag: String, currentVersion: String): Boolean {
        val remote = parseSemVer(remoteTag)
        val current = parseSemVer(currentVersion)
        val len = maxOf(remote.size, current.size)
        for (i in 0 until len) {
            val r = remote.getOrElse(i) { 0 }
            val c = current.getOrElse(i) { 0 }
            if (r != c) return r > c
        }
        return false
    }

    internal fun parseSemVer(raw: String): List<Int> {
        val cleaned = raw.trim().removePrefix("v").removePrefix("V").substringBefore("-")
        return cleaned.split(".").mapNotNull { it.toIntOrNull() }
    }

    fun parseReleaseJson(json: String, sourceChannel: String): ReleaseInfo? {
        if (json.isBlank()) return null
        return runCatching {
            val root = JsonParser.parseString(json)
            val obj = when {
                root.isJsonArray && root.asJsonArray.size() > 0 -> root.asJsonArray[0].asJsonObject
                root.isJsonObject -> root.asJsonObject
                else -> return null
            }
            val tag = obj.get("tag_name")?.asString?.trim().orEmpty()
            if (tag.isEmpty()) return null
            val body = obj.get("body")?.asString?.trim().orEmpty()
            val htmlUrl = obj.get("html_url")?.asString?.trim()
                ?.takeIf { it.isNotEmpty() }
                ?: "${SignatureMark.REPO_URL}/releases"
            var apkUrl: String? = null
            val assets = obj.getAsJsonArray("assets")
            if (assets != null) {
                for (el in assets) {
                    val a = el.asJsonObject
                    val name = a.get("name")?.asString.orEmpty()
                    if (name.endsWith(".apk", ignoreCase = true)) {
                        apkUrl = a.get("browser_download_url")?.asString?.takeIf { it.isNotBlank() }
                        if (apkUrl != null) break
                    }
                }
            }
            ReleaseInfo(
                tagName = tag,
                notes = body,
                pageUrl = htmlUrl,
                apkDownloadUrl = apkUrl,
                sourceChannel = sourceChannel
            )
        }.getOrNull()
    }

    /** 依次请求 GitHub 与 Codeberg 检测最新 Release。 */
    fun checkLatestSync(): ReleaseInfo? {
        fetchJson(GITHUB_LATEST_API)?.let { json ->
            parseReleaseJson(json, "GitHub")?.let { return it }
        }
        fetchJson(CODEBERG_RELEASES_API)?.let { json ->
            parseReleaseJson(json, "Codeberg")?.let { return it }
        }
        return null
    }

    private fun fetchJson(url: String): String? {
        return runCatching {
            val req = Request.Builder()
                .url(url)
                .header("Accept", "application/json")
                .header("User-Agent", "LiveTelly/${com.livetelly.tv.BuildConfig.VERSION_NAME} (Android TV)")
                .build()
            client.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) null else resp.body?.string()
            }
        }.getOrNull()
    }
}
