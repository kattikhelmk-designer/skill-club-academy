package com.skillclubacademy.data.remote

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GalleryParserTest {

    private lateinit var parser: GalleryParser

    @Before
    fun setUp() {
        parser = GalleryParser()
    }

    @Test
    fun `parseImageUrls extracts gallery images and skips logos`() {
        val html = """
            <html>
              <body>
                <img src="/images/sca-logo-main.png" />
                <img src="/uploads/gallery/swim-1.jpg" />
                <img src="/uploads/gallery/swim-2.jpg" />
              </body>
            </html>
        """.trimIndent()

        val urls = parser.parseImageUrls(html)

        assertEquals(2, urls.size)
        assertTrue(urls.all { it.contains("gallery", ignoreCase = true) })
        assertTrue(urls.none { it.contains("logo", ignoreCase = true) })
    }

    @Test
    fun `parseImageUrls falls back to non-logo images when no gallery paths found`() {
        val html = """
            <html>
              <body>
                <img src="/images/hero-banner.jpg" />
                <img src="/images/sca-logo-main.png" />
              </body>
            </html>
        """.trimIndent()

        val urls = parser.parseImageUrls(html)

        assertEquals(1, urls.size)
        assertTrue(urls.first().contains("hero-banner"))
    }

    @Test
    fun `parseImageUrls returns distinct urls`() {
        val html = """
            <html>
              <body>
                <img src="/uploads/gallery/swim-1.jpg" />
                <img src="/uploads/gallery/swim-1.jpg" />
              </body>
            </html>
        """.trimIndent()

        val urls = parser.parseImageUrls(html)

        assertEquals(1, urls.size)
    }
}
