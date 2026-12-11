package com.livetelly.tv.feature.marmot.iptv

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.atomic.AtomicReference

class LanM3uServerTest {

    @Test
    fun server_handlesGetPageAndPostUrlAndM3u() {
        val receivedUrl = AtomicReference<String>()
        val receivedM3u = AtomicReference<String>()
        val resetCalled = AtomicReference(false)

        val server = LanM3uServer(
            preferredPort = 0,
            onUrlSubmitted = { receivedUrl.set(it) },
            onM3uContentSubmitted = { receivedM3u.set(it) },
            onResetRequested = { resetCalled.set(true) }
        )
        val port = server.start()
        try {
            // GET /
            val connGet = URL("http://127.0.0.1:$port/").openConnection() as HttpURLConnection
            assertEquals(200, connGet.responseCode)
            val html = connGet.inputStream.bufferedReader().readText()
            assertTrue(html.contains("视界频道"))

            // POST /api/url
            val connUrl = URL("http://127.0.0.1:$port/api/url").openConnection() as HttpURLConnection
            connUrl.requestMethod = "POST"
            connUrl.doOutput = true
            connUrl.outputStream.use { it.write("https://example.com/tv.m3u".toByteArray()) }
            assertEquals(200, connUrl.responseCode)
            assertEquals("https://example.com/tv.m3u", receivedUrl.get())

            // POST /api/m3u
            val sampleM3u = "#EXTM3U\n#EXTINF:-1,CCTV1\nhttp://live.example.com/cctv1.m3u8"
            val connM3u = URL("http://127.0.0.1:$port/api/m3u").openConnection() as HttpURLConnection
            connM3u.requestMethod = "POST"
            connM3u.doOutput = true
            connM3u.outputStream.use { it.write(sampleM3u.toByteArray()) }
            assertEquals(200, connM3u.responseCode)
            assertTrue(receivedM3u.get().contains("CCTV1"))

            // POST /api/reset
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
