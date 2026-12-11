package com.livetelly.tv.feature.marmot.cinema

import com.livetelly.tv.feature.marmot.iptv.ChannelDecoderMemory
import com.livetelly.tv.feature.marmot.iptv.LanM3uServer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.HttpURLConnection
import java.net.URL

class CinemaV2AndDecoderMemoryTest {

    @Test
    fun vodHistoryStore_deduplicatesOrdersAndCapsAt20() {
        var json = "[]"
        for (i in 1..25) {
            val m = PublicDomainMovieRepository.ClassicMovie(
                identifier = "id_$i",
                title = "影片 $i",
                sourceType = PublicDomainMovieRepository.SOURCE_CNTV_GUID
            )
            json = VodHistoryStore.upsertJson(json, m, i.toLong())
        }
        val list = VodHistoryStore.parseJson(json)
        assertEquals(20, list.size)
        assertEquals("id_25", list.first().identifier)

        // Re-playing an older item moves it to index 0 without duplicating
        val replayed = PublicDomainMovieRepository.ClassicMovie("id_10", "影片 10", sourceType = PublicDomainMovieRepository.SOURCE_CNTV_GUID)
        val updated = VodHistoryStore.parseJson(VodHistoryStore.upsertJson(json, replayed, 999L))
        assertEquals(20, updated.size)
        assertEquals("id_10", updated.first().identifier)
    }

    @Test
    fun channelDecoderMemory_normalizesKey() {
        assertEquals("https://example.com/live.m3u8", ChannelDecoderMemory.normalizeKey("  HTTPS://EXAMPLE.COM/live.m3u8  "))
    }

    @Test
    fun lanM3uServer_cinemaSearchAndPlayEndpointsWork() {
        var pushedTitle = ""
        val server = LanM3uServer(
            preferredPort = 18989,
            onUrlSubmitted = {},
            onM3uContentSubmitted = {},
            onResetRequested = {},
            onSearchCinema = { q ->
                listOf(LanM3uServer.RemoteCinemaItem("guid_1", "航拍中国-$q", "纪录片", "49:59"))
            },
            onPlayCinema = { item ->
                pushedTitle = item.title
                true
            }
        )
        val port = server.start()
        assertTrue(port > 0)
        try {
            val searchResp = URL("http://127.0.0.1:$port/api/cinema/search?q=新疆").readText()
            assertTrue(searchResp.contains("航拍中国-新疆"))

            val conn = URL("http://127.0.0.1:$port/api/cinema/play").openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.doOutput = true
            conn.outputStream.use { it.write("""{"id":"guid_1","title":"航拍中国-新疆","sourceType":"cntv_guid"}""".toByteArray()) }
            assertEquals(200, conn.responseCode)
            assertEquals("航拍中国-新疆", pushedTitle)
        } finally {
            server.stop()
        }
    }
}
