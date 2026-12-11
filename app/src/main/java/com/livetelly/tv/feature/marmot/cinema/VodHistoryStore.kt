// LiveTelly (视界频道) - Copyright (C) 2026 qaqmin <https://github.com/qaqmin/livetelly>
package com.livetelly.tv.feature.marmot.cinema

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/**
 * 视界影院最近观看 / 追剧历史存储（v1.7.0，最多保留 20 条，按最近播放倒序）。
 */
object VodHistoryStore {

    private const val PREFS_NAME = "marmot_vod_history"
    private const val KEY_LIST = "recent_list_json"
    private const val MAX_ITEMS = 20

    fun record(context: Context, movie: PublicDomainMovieRepository.ClassicMovie) {
        if (movie.identifier.isBlank() || movie.title.isBlank()) return
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val raw = prefs.getString(KEY_LIST, "[]").orEmpty()
        val updated = upsertJson(raw, movie, System.currentTimeMillis())
        prefs.edit().putString(KEY_LIST, updated).apply()
    }

    fun loadAll(context: Context): List<PublicDomainMovieRepository.ClassicMovie> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return parseJson(prefs.getString(KEY_LIST, "[]").orEmpty())
    }

    fun upsertJson(
        existingJson: String,
        movie: PublicDomainMovieRepository.ClassicMovie,
        nowMs: Long
    ): String {
        val list = parseJson(existingJson).filterNot { it.identifier == movie.identifier }.toMutableList()
        list.add(0, movie)
        val trimmed = list.take(MAX_ITEMS)
        val arr = JSONArray()
        for (m in trimmed) {
            arr.put(
                JSONObject().apply {
                    put("id", m.identifier)
                    put("title", m.title)
                    put("year", m.year)
                    put("desc", m.description)
                    put("runtime", m.runtime)
                    put("sourceType", m.sourceType)
                    put("pageUrl", m.pageUrl)
                    put("updatedAt", nowMs)
                }
            )
        }
        return arr.toString()
    }

    fun parseJson(rawJson: String): List<PublicDomainMovieRepository.ClassicMovie> {
        if (rawJson.isBlank()) return emptyList()
        return runCatching {
            val arr = JSONArray(rawJson)
            val out = mutableListOf<PublicDomainMovieRepository.ClassicMovie>()
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val id = obj.optString("id").trim()
                val title = obj.optString("title").trim()
                if (id.isEmpty() || title.isEmpty()) continue
                out.add(
                    PublicDomainMovieRepository.ClassicMovie(
                        identifier = id,
                        title = title,
                        year = obj.optString("year"),
                        description = obj.optString("desc"),
                        runtime = obj.optString("runtime"),
                        sourceType = obj.optString("sourceType", PublicDomainMovieRepository.SOURCE_CNTV_GUID),
                        pageUrl = obj.optString("pageUrl")
                    )
                )
            }
            out
        }.getOrDefault(emptyList())
    }
}
