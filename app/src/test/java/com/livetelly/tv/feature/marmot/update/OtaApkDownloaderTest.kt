// LiveTelly (视界频道) - Copyright (C) 2026 qaqmin <https://github.com/qaqmin/livetelly>
package com.livetelly.tv.feature.marmot.update

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OtaApkDownloaderTest {
    @Test
    fun isValidDownloadUrl_acceptsHttpAndHttpsOnly() {
        assertTrue(OtaApkDownloader.isValidDownloadUrl("https://github.com/qaqmin/livetelly/releases/download/v1.4.0/LiveTelly-v1.4.0-release.apk"))
        assertTrue(OtaApkDownloader.isValidDownloadUrl("http://192.168.1.10/app.apk"))
        assertFalse(OtaApkDownloader.isValidDownloadUrl("file:///sdcard/app.apk"))
        assertFalse(OtaApkDownloader.isValidDownloadUrl(""))
    }
}
