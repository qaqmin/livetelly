// LiveTelly (视界频道) - Copyright (C) 2026 qaqmin <https://github.com/qaqmin/livetelly>
package com.livetelly.tv.feature.marmot.update

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UpdateCheckerTest {

    @Test
    fun isNewerVersion_comparesSemVerAccurately() {
        assertTrue(UpdateChecker.isNewerVersion("v1.3.1", "1.3.0"))
        assertTrue(UpdateChecker.isNewerVersion("v2.0.0", "1.9.9"))
        assertFalse(UpdateChecker.isNewerVersion("v1.3.0", "1.3.0"))
        assertFalse(UpdateChecker.isNewerVersion("v1.2.9", "1.3.0"))
    }

    @Test
    fun parseReleaseJson_parsesGithubAndCodebergPayloads() {
        val ghJson = """
            {
              "tag_name": "v1.4.0",
              "html_url": "https://github.com/qaqmin/livetelly/releases/tag/v1.4.0",
              "body": "New release notes",
              "assets": [
                {"name": "LiveTelly-v1.4.0-release.apk", "browser_download_url": "https://github.com/qaqmin/livetelly/releases/download/v1.4.0/LiveTelly-v1.4.0-release.apk"}
              ]
            }
        """.trimIndent()
        val info = UpdateChecker.parseReleaseJson(ghJson, "GitHub")
        assertNotNull(info)
        assertEquals("v1.4.0", info!!.tagName)
        assertEquals("GitHub", info.sourceChannel)
        assertTrue(info.apkDownloadUrl!!.endsWith(".apk"))

        val cbJson = "[$ghJson]"
        val cbInfo = UpdateChecker.parseReleaseJson(cbJson, "Codeberg")
        assertNotNull(cbInfo)
        assertEquals("v1.4.0", cbInfo!!.tagName)
    }
}
