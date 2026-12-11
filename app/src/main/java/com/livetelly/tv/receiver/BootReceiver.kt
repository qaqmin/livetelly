package com.livetelly.tv.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.livetelly.tv.core.common.log.AppLog
import com.livetelly.tv.ui.activity.MainActivity

/**
 * 电视开机自启广播接收器（v1.2.0）。
 * 仅在用户主动在 MENU 菜单中开启“开机自启”后才生效。
 */
class BootReceiver : BroadcastReceiver() {

    companion object {
        const val PREF_NAME = "livetelly_prefs"
        const val KEY_BOOT_AUTO_START = "boot_auto_start"

        fun isEnabled(context: Context): Boolean =
            context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getBoolean(KEY_BOOT_AUTO_START, false)

        fun setEnabled(context: Context, enabled: Boolean) {
            context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(KEY_BOOT_AUTO_START, enabled)
                .apply()
        }
    }

    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        if (action == Intent.ACTION_BOOT_COMPLETED ||
            action == "android.intent.action.QUICKBOOT_POWERON" ||
            action == "com.htc.intent.action.QUICKBOOT_POWERON"
        ) {
            if (!isEnabled(context)) return
            AppLog.i("BootReceiver", "开机自启已启用，正在拉起视界频道")
            runCatching {
                val launch = Intent(context, MainActivity::class.java).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                }
                context.startActivity(launch)
            }.onFailure {
                AppLog.w("BootReceiver", "开机自启拉起失败: ${it.message}")
            }
        }
    }
}
