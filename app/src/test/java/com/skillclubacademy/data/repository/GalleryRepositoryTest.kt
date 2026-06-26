package com.skillclubacademy.data.repository

import com.skillclubacademy.data.remote.GalleryParser
import com.skillclubacademy.data.remote.SkillClubApi
import com.skillclubacademy.util.NetworkMonitor
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.Response

class GalleryRepositoryTest {

    private val api: SkillClubApi = mockk()
    private val parser: GalleryParser = mockk()
    private val networkMonitor: NetworkMonitor = mockk()

    private lateinit var repository: GalleryRepository

    @Before
    fun setUp() {
        repository = GalleryRepository(api, parser, networkMonitor)
    }

    @Test
    fun `fetchGalleryImages returns failure when offline`() = runTest {
        every { networkMonitor.isOnline() } returns false

        val result = repository.fetchGalleryImages()

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is NoInternetException)
    }

    @Test
    fun `fetchGalleryImages returns parsed images when online`() = runTest {
        val html = "<html><body><img src='/uploads/gallery/a.jpg'/></body></html>"
        val images = listOf("https://example.com/uploads/gallery/a.jpg")

        every { networkMonitor.isOnline() } returns true
        coEvery { api.fetchHtml(any()) } returns Response.success(html)
        every { parser.parseImageUrls(html) } returns images

        val result = repository.fetchGalleryImages()

        assertTrue(result.isSuccess)
        assertEquals(images, result.getOrNull())
    }

    @Test
    fun `fetchGalleryImages returns failure on unsuccessful response`() = runTest {
        every { networkMonitor.isOnline() } returns true
        coEvery { api.fetchHtml(any()) } returns Response.error(500, mockk(relaxed = true))

        val result = repository.fetchGalleryImages()

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull()?.message?.contains("500") == true)
    }

    @Test
    fun `fetchGalleryImages uses fallback when parser returns empty`() = runTest {
        val html = "<html></html>"

        every { networkMonitor.isOnline() } returns true
        coEvery { api.fetchHtml(any()) } returns Response.success(html)
        every { parser.parseImageUrls(html) } returns emptyList()

        val result = repository.fetchGalleryImages()

        assertTrue(result.isSuccess)
        assertEquals(6, result.getOrNull()?.size)
    }
}
