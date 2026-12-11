package com.livetelly.tv.feature.marmot.cinema

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PublicDomainMovieRepositoryTest {

    @Test
    fun parseSearchJson_filtersAdultTitlesAndParsesValidDocs() {
        val json = """
            {
              "response": {
                "docs": [
                  {"identifier": "TheGeneral1926", "title": "The General", "year": "1926", "downloads": 900000},
                  {"identifier": "sex_madness", "title": "Sex Madness", "year": "1938", "downloads": 3000000},
                  {"identifier": "his_girl_friday", "title": "His Girl Friday", "year": "1940", "downloads": 500000}
                ]
              }
            }
        """.trimIndent()
        val list = PublicDomainMovieRepository.parseSearchJson(json, "热门电影")
        assertEquals(2, list.size)
        assertEquals("TheGeneral1926", list[0].identifier)
        assertEquals("his_girl_friday", list[1].identifier)
    }

    @Test
    fun pickBestMp4File_prefers720pOrNormalOver512kb() {
        val files = listOf(
            PublicDomainMovieRepository.ArchiveFile(name = "movie_512kb.mp4", size = "100000000"),
            PublicDomainMovieRepository.ArchiveFile(name = "movie_720p.mp4", size = "500000000"),
            PublicDomainMovieRepository.ArchiveFile(name = "thumb.mp4", size = "200000")
        )
        assertEquals("movie_720p.mp4", PublicDomainMovieRepository.pickBestMp4File(files))
    }

    @Test
    fun curatedClassics_allHaveValidIdsAndFamilySafeTitles() {
        assertTrue(PublicDomainMovieRepository.CURATED_CLASSICS.size >= 10)
        PublicDomainMovieRepository.CURATED_CLASSICS.forEach { m ->
            assertTrue(m.identifier.isNotBlank())
            assertTrue(PublicDomainMovieRepository.isFamilySafeTitle(m.title))
        }
        assertFalse(PublicDomainMovieRepository.isFamilySafeTitle("Adult Only Film"))
    }

    @Test
    fun formatDurationMs_formatsMinutesAndHours() {
        assertEquals("05:09", VodProgressStore.formatDurationMs(309_000L))
        assertEquals("1:02:05", VodProgressStore.formatDurationMs(3_725_000L))
    }
}
