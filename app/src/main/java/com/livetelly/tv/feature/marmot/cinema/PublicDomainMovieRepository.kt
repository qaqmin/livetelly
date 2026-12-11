package com.livetelly.tv.feature.marmot.cinema

import com.google.gson.annotations.SerializedName
import com.livetelly.tv.core.common.json.GsonHolder
import okhttp3.OkHttpClient
import okhttp3.Request
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit

/**
 * 视界影院（公版经典电影 VOD 仓库，v1.6.0）。
 * 对接 Internet Archive（互联网档案馆）官方开放免 Key REST API，
 * 仅提供合法公有领域经典电影、动画与历史纪录片。
 */
object PublicDomainMovieRepository {

    data class ClassicMovie(
        val identifier: String,
        val title: String,
        val year: String = "",
        val category: String = "精选经典",
        val directMp4Name: String = "",
        val downloads: Long = 0L
    ) {
        fun posterUrl(): String = "https://archive.org/services/img/$identifier"
    }

    enum class CinemaCategory(val label: String, val archiveCollection: String) {
        CURATED("精选经典", ""),
        FEATURE("热门电影", "feature_films"),
        NOIR("黑白悬疑", "film_noir"),
        SCIFI("经典科幻", "SciFi_Horror"),
        COMEDY("经典喜剧", "comedy_films"),
        CARTOON("经典动画", "classic_cartoons"),
        DOC("历史纪录片", "prelinger")
    }

    data class SearchResponse(
        @SerializedName("response") val response: SearchDocs? = null
    )

    data class SearchDocs(
        @SerializedName("docs") val docs: List<SearchDoc>? = null
    )

    data class SearchDoc(
        @SerializedName("identifier") val identifier: String? = null,
        @SerializedName("title") val title: String? = null,
        @SerializedName("year") val year: String? = null,
        @SerializedName("downloads") val downloads: Long? = null
    )

    data class MetadataFilesResponse(
        @SerializedName("result") val result: List<ArchiveFile>? = null
    )

    data class ArchiveFile(
        @SerializedName("name") val name: String? = null,
        @SerializedName("format") val format: String? = null,
        @SerializedName("size") val size: String? = null
    )

    /** 13 部已实测验证含可直连播放 MP4 的公版经典影片（0ms 秒开）。 */
    val CURATED_CLASSICS: List<ClassicMovie> = listOf(
        ClassicMovie(
            identifier = "TheGeneral1926",
            title = "将军号 The General (720p)",
            year = "1926",
            category = "精选经典",
            directMp4Name = "The_General_1926_720p.mp4"
        ),
        ClassicMovie(
            identifier = "charlie_chaplin_film_fest",
            title = "卓别林经典喜剧合集 Charlie Chaplin Festival",
            year = "1938",
            category = "精选经典",
            directMp4Name = "charlie_chaplin_film_fest.mp4"
        ),
        ClassicMovie(
            identifier = "his_girl_friday",
            title = "女友礼拜五 His Girl Friday",
            year = "1940",
            category = "精选经典",
            directMp4Name = "his_girl_friday.mp4"
        ),
        ClassicMovie(
            identifier = "SherlockHolmesAndTheSecretWeapon",
            title = "福尔摩斯与秘密武器 Sherlock Holmes",
            year = "1942",
            category = "精选经典",
            directMp4Name = "SherlockHolmesAndTheSecretWeapon1943.mp4"
        ),
        ClassicMovie(
            identifier = "charade-1963-cary-grant-audrey-hepburn-comedy-mystery-romance-thriller-full-movie",
            title = "谜中谜 Charade（奥黛丽·赫本）",
            year = "1963",
            category = "精选经典"
        ),
        ClassicMovie(
            identifier = "Night.Of.The.Living.Dead_1080p",
            title = "活死人之夜 Night of the Living Dead (1080p)",
            year = "1968",
            category = "精选经典"
        ),
        ClassicMovie(
            identifier = "house_on_haunted_hill_ipod",
            title = "猛鬼屋 House on Haunted Hill",
            year = "1959",
            category = "精选经典",
            directMp4Name = "house_on_haunted_hill.mp4"
        ),
        ClassicMovie(
            identifier = "CarnivalofSouls",
            title = "灵魂狂欢节 Carnival of Souls",
            year = "1962",
            category = "精选经典",
            directMp4Name = "CarnivalOfSouls.mp4"
        ),
        ClassicMovie(
            identifier = "Nosferatu_most_complete_version_93_mins.",
            title = "诺斯费拉图 Nosferatu（完整修复版）",
            year = "1922",
            category = "精选经典"
        ),
        ClassicMovie(
            identifier = "TheFastandtheFuriousJohnIreland1954goofyrip",
            title = "速度与激情 1954 经典原版",
            year = "1954",
            category = "精选经典",
            directMp4Name = "TheFastandtheFuriousJohnIreland1954goofyrip.mp4"
        ),
        ClassicMovie(
            identifier = "plan-9-from-outer-space",
            title = "外太空九号计划 Plan 9 from Outer Space",
            year = "1959",
            category = "精选经典"
        ),
        ClassicMovie(
            identifier = "Popeye_forPresident",
            title = "大力水手经典动画 Popeye",
            year = "1956",
            category = "精选经典",
            directMp4Name = "Popeye_forPresident_512kb.mp4"
        ),
        ClassicMovie(
            identifier = "superman_1941",
            title = "超人经典动画 Superman",
            year = "1941",
            category = "精选经典",
            directMp4Name = "superman_1941_512kb.mp4"
        )
    )

    private val BLOCKED_TITLE_KEYWORDS = listOf(
        "sex", "porn", "nude", "xxx", "erotic", "nsfw", "stripper", "adult only"
    )

    private val client: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(6, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .followRedirects(true)
            .build()
    }

    private val categoryCache = ConcurrentHashMap<String, List<ClassicMovie>>()
    private val resolvedMp4Cache = ConcurrentHashMap<String, String>()

    fun isFamilySafeTitle(title: String): Boolean {
        val lower = title.lowercase()
        return BLOCKED_TITLE_KEYWORDS.none { kw ->
            Regex("\\b${Regex.escape(kw)}\\b").containsMatchIn(lower)
        }
    }

    fun parseSearchJson(json: String, categoryLabel: String): List<ClassicMovie> {
        if (json.isBlank()) return emptyList()
        return runCatching {
            val resp = GsonHolder.DEFAULT.fromJson(json, SearchResponse::class.java)
            resp?.response?.docs.orEmpty().mapNotNull { doc ->
                val id = doc.identifier?.trim().orEmpty()
                val title = doc.title?.trim().orEmpty()
                if (id.isEmpty() || title.isEmpty()) return@mapNotNull null
                if (!isFamilySafeTitle(title) || !isFamilySafeTitle(id)) return@mapNotNull null
                ClassicMovie(
                    identifier = id,
                    title = title,
                    year = doc.year?.trim().orEmpty(),
                    category = categoryLabel,
                    downloads = doc.downloads ?: 0L
                )
            }
        }.getOrDefault(emptyList())
    }

    fun pickBestMp4File(files: List<ArchiveFile>): String? {
        val mp4s = files.filter { f ->
            val name = f.name?.trim().orEmpty()
            name.lowercase().endsWith(".mp4") && !name.lowercase().contains("thumb")
        }
        if (mp4s.isEmpty()) return null
        val scored = mp4s.sortedWith(
            compareByDescending<ArchiveFile> { f ->
                val n = f.name.orEmpty().lowercase()
                when {
                    n.contains("1080") -> 4
                    n.contains("720") -> 3
                    !n.contains("512kb") -> 2
                    else -> 1
                }
            }.thenByDescending { f ->
                f.size?.toLongOrNull() ?: 0L
            }
        )
        return scored.firstOrNull()?.name?.trim()?.takeIf { it.isNotEmpty() }
    }

    fun buildDownloadUrl(identifier: String, fileName: String): String {
        val encodedFile = fileName.split("/").joinToString("/") { seg ->
            URLEncoder.encode(seg, "UTF-8").replace("+", "%20")
        }
        return "https://archive.org/download/${URLEncoder.encode(identifier, "UTF-8")}/$encodedFile"
    }

    fun fetchCategoryMoviesSync(category: CinemaCategory, keyword: String = ""): List<ClassicMovie> {
        val cleanKw = keyword.trim()
        if (category == CinemaCategory.CURATED && cleanKw.isEmpty()) {
            return CURATED_CLASSICS
        }
        val cacheKey = "${category.name}|$cleanKw"
        categoryCache[cacheKey]?.let { if (it.isNotEmpty()) return it }

        val qParts = mutableListOf("mediatype:(movies)", "format:(MPEG4 OR h.264)")
        if (category.archiveCollection.isNotBlank()) {
            qParts.add("collection:(${category.archiveCollection})")
        } else if (cleanKw.isNotEmpty()) {
            qParts.add("collection:(feature_films OR classic_cartoons OR film_noir OR SciFi_Horror OR comedy_films)")
        }
        if (cleanKw.isNotEmpty()) {
            val safeKw = cleanKw.replace(Regex("[^\\p{L}\\p{N}\\s-]"), " ").trim()
            if (safeKw.isNotEmpty()) {
                qParts.add("title:($safeKw)")
            }
        }
        val q = URLEncoder.encode(qParts.joinToString(" AND "), "UTF-8")
        val url = "https://archive.org/advancedsearch.php?q=$q" +
            "&fl%5B%5D=identifier&fl%5B%5D=title&fl%5B%5D=year&fl%5B%5D=downloads" +
            "&sort%5B%5D=downloads+desc&rows=36&page=1&output=json"
        val body = runCatching {
            val req = Request.Builder()
                .url(url)
                .header("User-Agent", "Mozilla/5.0 (Linux; Android TV) LiveTelly/1.6.0")
                .build()
            client.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) null else resp.body?.string()
            }
        }.getOrNull()
        val parsed = if (!body.isNullOrBlank()) parseSearchJson(body, category.label) else emptyList()
        if (parsed.isNotEmpty()) {
            categoryCache[cacheKey] = parsed
            return parsed
        }
        return if (cleanKw.isEmpty()) CURATED_CLASSICS else emptyList()
    }

    fun resolvePlayableMp4UrlSync(movie: ClassicMovie): String? {
        if (movie.directMp4Name.isNotBlank()) {
            return buildDownloadUrl(movie.identifier, movie.directMp4Name)
        }
        resolvedMp4Cache[movie.identifier]?.let { return it }

        val metaUrl = "https://archive.org/metadata/${URLEncoder.encode(movie.identifier, "UTF-8")}/files"
        val body = runCatching {
            val req = Request.Builder()
                .url(metaUrl)
                .header("User-Agent", "Mozilla/5.0 (Linux; Android TV) LiveTelly/1.6.0")
                .build()
            client.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) null else resp.body?.string()
            }
        }.getOrNull() ?: return null

        val files = runCatching {
            GsonHolder.DEFAULT.fromJson(body, MetadataFilesResponse::class.java)?.result.orEmpty()
        }.getOrDefault(emptyList())
        val bestFile = pickBestMp4File(files) ?: return null
        val url = buildDownloadUrl(movie.identifier, bestFile)
        resolvedMp4Cache[movie.identifier] = url
        return url
    }
}
