package com.skillclubacademy.ui.gallery

import com.skillclubacademy.data.repository.GalleryRepository
import com.skillclubacademy.data.repository.NoInternetException
import com.skillclubacademy.util.MainDispatcherRule
import com.skillclubacademy.util.NetworkMonitor
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GalleryViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val galleryRepository: GalleryRepository = mockk()
    private val networkMonitor: NetworkMonitor = mockk(relaxed = true)

    @Test
    fun `loadGallery populates images on success`() = runTest {
        val images = listOf("https://example.com/a.jpg", "https://example.com/b.jpg")

        every { networkMonitor.isOnlineFlow } returns flowOf(true)
        coEvery { galleryRepository.fetchGalleryImages() } returns Result.success(images)

        val viewModel = GalleryViewModel(galleryRepository, networkMonitor)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertEquals(2, state.images.size)
        assertEquals(null, state.error)
    }

    @Test
    fun `loadGallery sets error on failure`() = runTest {
        every { networkMonitor.isOnlineFlow } returns flowOf(true)
        coEvery { galleryRepository.fetchGalleryImages() } returns Result.failure(NoInternetException())

        val viewModel = GalleryViewModel(galleryRepository, networkMonitor)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNotNull(state.error)
    }
}
