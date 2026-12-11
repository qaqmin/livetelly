// LiveTelly (视界频道) - Copyright (C) 2026 qaqmin <https://github.com/qaqmin/livetelly>
package com.livetelly.tv.feature.marmot.iptv

import android.content.Context

/**
 * 按频道记忆软解策略（v1.7.0）：
 * 当某频道在硬解模式下触发花屏/连续丢帧/解码器异常看门狗并降级软解后，
 * 记住该频道键，下次切回该台直接启用软解，避免再次出现短暂花屏。
 */
object ChannelDecoderMemory {

    private const val PREFS_NAME = "marmot_channel_decoder_mem"
    private const val KEY_SOFT_SET = "soft_channel_keys"

    fun normalizeKey(channelUrlOrName: String): String =
        channelUrlOrName.trim().lowercase()

    fun markSoftPreferred(context: Context, channelKey: String) {
        val norm = normalizeKey(channelKey)
        if (norm.isEmpty()) return
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val next = HashSet(prefs.getStringSet(KEY_SOFT_SET, emptySet()).orEmpty())
        next.add(norm)
        prefs.edit().putStringSet(KEY_SOFT_SET, next).apply()
    }

    fun clearSoftPreferred(context: Context, channelKey: String) {
        val norm = normalizeKey(channelKey)
        if (norm.isEmpty()) return
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val cur = prefs.getStringSet(KEY_SOFT_SET, emptySet()).orEmpty()
        if (!cur.contains(norm)) return
        val next = HashSet(cur)
        next.remove(norm)
        prefs.edit().putStringSet(KEY_SOFT_SET, next).apply()
    }

    fun shouldUseSoftDecoder(context: Context, channelKey: String): Boolean {
        val norm = normalizeKey(channelKey)
        if (norm.isEmpty()) return false
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getStringSet(KEY_SOFT_SET, emptySet()).orEmpty().contains(norm)
    }

    fun countSoftChannels(context: Context): Int {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getStringSet(KEY_SOFT_SET, emptySet()).orEmpty().size
    }
}
