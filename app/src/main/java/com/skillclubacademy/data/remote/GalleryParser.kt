package com.skillclubacademy.data.remote

import com.skillclubacademy.data.Constants
import org.jsoup.Jsoup
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GalleryParser @Inject constructor() {

    fun parseImageUrls(html: String): List<String> {
        val document = Jsoup.parse(html, Constants.BASE_URL)
        return document.select("img[src]")
            .mapNotNull { element ->
                val src = element.attr("abs:src").ifBlank { element.attr("src") }
                when {
                    src.isBlank() -> null
                    src.contains("logo", ignoreCase = true) -> null
                    src.contains("icon", ignoreCase = true) -> null
                    src.endsWith(".svg", ignoreCase = true) -> null
                    else -> src
                }
            }
            .distinct()
            .filter { it.contains("gallery", ignoreCase = true) || it.contains("upload", ignoreCase = true) || it.contains("images", ignoreCase = true) }
            .ifEmpty {
                document.select("img[src]")
                    .mapNotNull { it.attr("abs:src").takeIf { url -> url.isNotBlank() && !url.contains("logo", true) } }
                    .distinct()
            }
    }
}
