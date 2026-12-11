// LiveTelly (视界频道) - Copyright (C) 2026 qaqmin <https://github.com/qaqmin/livetelly>
package com.livetelly.tv.feature.marmot.iptv

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.atomic.AtomicReference

class LanM3uServerTest {

    @Test
    fun server_handlesConsoleSearchRemoteSourcesAndUploads() {
        val receivedUrl = AtomicReference<String>()
        val receivedM3u = AtomicReference<String>()
        val playedUrl = AtomicReference<String>()
        val remoteCmd = AtomicReference<String>()
        val deletedSrc = AtomicReference<String>()
        val resetCalled = AtomicReference(false)

        val server = LanM3uServer(
            preferredPort = 0,
            onUrlSubmitted = { receivedUrl.set(it) },
            onM3uContentSubmitted = { receivedM3u.set(it) },
            onResetRequested = { resetCalled.set(true) },
            onSearchChannels = { q ->
                listOf(
                    LanM3uServer.RemoteChannelItem(1, "综合直播", "CCTV-1 综合", "http://live/cctv1", true),
                    LanM3uServer.RemoteChannelItem(2, "卫视频道", "湖南卫视", "http://live/hunan", false)
                ).filter { q.isBlank() || it.name.contains(q, ignoreCase = true) }
            },
            onPlayChannelUrl = { u -> playedUrl.set(u); true },
            onRemoteAction = { a -> remoteCmd.set(a); true },
            onListSources = {
                LanM3uServer.RemoteSourcesState(
                    activeUrl = "https://example.com/a.m3u",
                    sources = listOf(IptvSourceRepository.SavedM3uSource("主源", "https://example.com/a.m3u"))
                )
            },
            onDeleteSource = { deletedSrc.set(it) }
        )
        val port = server.start()
        try {
            // GET /
            val connGet = URL("http://127.0.0.1:$port/").openConnection() as HttpURLConnection
            assertEquals(200, connGet.responseCode)
            assertTrue(connGet.inputStream.bufferedReader().readText().contains("手机控制台"))

            // GET /api/channels?q=CCTV
            val connCh = URL("http://127.0.0.1:$port/api/channels?q=CCTV").openConnection() as HttpURLConnection
            assertEquals(200, connCh.responseCode)
            val chJson = connCh.inputStream.bufferedReader().readText()
            assertTrue(chJson.contains("CCTV-1"))
            assertTrue(!chJson.contains("湖南卫视"))

            // POST /api/play
            val connPlay = URL("http://127.0.0.1:$port/api/play").openConnection() as HttpURLConnection
            connPlay.requestMethod = "POST"
            connPlay.doOutput = true
            connPlay.outputStream.use { it.write("http://live/cctv1".toByteArray()) }
            assertEquals(200, connPlay.responseCode)
            assertEquals("http://live/cctv1", playedUrl.get())

            // POST /api/remote
            val connRem = URL("http://127.0.0.1:$port/api/remote").openConnection() as HttpURLConnection
            connRem.requestMethod = "POST"
            connRem.doOutput = true
            connRem.outputStream.use { it.write("recall".toByteArray()) }
            assertEquals(200, connRem.responseCode)
            assertEquals("recall", remoteCmd.get())

            // GET /api/sources & POST /api/sources/delete
            val connSrc = URL("http://127.0.0.1:$port/api/sources").openConnection() as HttpURLConnection
            assertEquals(200, connSrc.responseCode)
            assertTrue(connSrc.inputStream.bufferedReader().readText().contains("主源"))

            val connDel = URL("http://127.0.0.1:$port/api/sources/delete").openConnection() as HttpURLConnection
            connDel.requestMethod = "POST"
            connDel.doOutput = true
            connDel.outputStream.use { it.write("https://example.com/a.m3u".toByteArray()) }
            assertEquals(200, connDel.responseCode)
            assertEquals("https://example.com/a.m3u", deletedSrc.get())

            // POST /api/url, /api/m3u, /api/reset
            val connUrl = URL("http://127.0.0.1:$port/api/url").openConnection() as HttpURLConnection
            connUrl.requestMethod = "POST"
            connUrl.doOutput = true
            connUrl.outputStream.use { it.write("https://example.com/tv.m3u".toByteArray()) }
            assertEquals(200, connUrl.responseCode)
            assertEquals("https://example.com/tv.m3u", receivedUrl.get())

            val connM3u = URL("http://127.0.0.1:$port/api/m3u").openConnection() as HttpURLConnection
            connM3u.requestMethod = "POST"
            connM3u.doOutput = true
            connM3u.outputStream.use { it.write("#EXTM3U\n#EXTINF:-1,CCTV1\nhttp://live.example.com/cctv1.m3u8".toByteArray()) }
            assertEquals(200, connM3u.responseCode)
            assertTrue(receivedM3u.get().contains("CCTV1"))

            val connReset = URL("http://127.0.0.1:$port/api/reset").openConnection() as HttpURLConnection
            connReset.requestMethod = "POST"
            connReset.doOutput = true
            connReset.outputStream.use { it.write(ByteArray(0)) }
            assertEquals(200, connReset.responseCode)
            assertTrue(resetCalled.get())
        } finally {
            server.stop()
        }
    }
}
