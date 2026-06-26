package com.skillclubacademy.ui.home

import com.skillclubacademy.data.model.AcademyStats
import com.skillclubacademy.data.model.Testimonial
import com.skillclubacademy.data.repository.HomeRepository
import com.skillclubacademy.util.MainDispatcherRule
import com.skillclubacademy.util.NetworkMonitor
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val homeRepository: HomeRepository = mockk()
    private val networkMonitor: NetworkMonitor = mockk(relaxed = true)

    @Test
    fun `loadHomeData populates content when online`() = runTest {
        every { networkMonitor.isOnlineFlow } returns flowOf(true)
        every { networkMonitor.isOnline() } returns true
        every { homeRepository.getStats() } returns AcademyStats(25, 5, 500)
        every { homeRepository.getTestimonials() } returns listOf(
            Testimonial(1, "Amina Siddique", "Great coaching", 5)
        )
        every { homeRepository.getCoursesPreview() } returns emptyList()
        every { homeRepository.getBranchesPreview() } returns emptyList()

        val viewModel = HomeViewModel(homeRepository, networkMonitor)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNull(state.error)
        assertEquals(25, state.stats.instructors)
        assertEquals(1, state.testimonials.size)
    }

    @Test
    fun `loadHomeData sets error when offline`() = runTest {
        every { networkMonitor.isOnlineFlow } returns flowOf(false)
        every { networkMonitor.isOnline() } returns false

        val viewModel = HomeViewModel(homeRepository, networkMonitor)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNotNull(state.error)
    }

    @Test
    fun `subscribeNewsletter rejects invalid email`() = runTest {
        every { networkMonitor.isOnlineFlow } returns flowOf(true)
        every { networkMonitor.isOnline() } returns true
        every { homeRepository.getStats() } returns AcademyStats()
        every { homeRepository.getTestimonials() } returns emptyList()
        every { homeRepository.getCoursesPreview() } returns emptyList()
        every { homeRepository.getBranchesPreview() } returns emptyList()

        val viewModel = HomeViewModel(homeRepository, networkMonitor)
        advanceUntilIdle()

        viewModel.onNewsletterEmailChange("not-an-email")
        viewModel.subscribeNewsletter()

        assertEquals("Please enter a valid email address.", viewModel.uiState.value.newsletterMessage)
    }

    @Test
    fun `subscribeNewsletter accepts valid email`() = runTest {
        every { networkMonitor.isOnlineFlow } returns flowOf(true)
        every { networkMonitor.isOnline() } returns true
        every { homeRepository.getStats() } returns AcademyStats()
        every { homeRepository.getTestimonials() } returns emptyList()
        every { homeRepository.getCoursesPreview() } returns emptyList()
        every { homeRepository.getBranchesPreview() } returns emptyList()

        val viewModel = HomeViewModel(homeRepository, networkMonitor)
        advanceUntilIdle()

        viewModel.onNewsletterEmailChange("user@example.com")
        viewModel.subscribeNewsletter()

        assertEquals(
            "Thank you for subscribing! We'll keep you updated.",
            viewModel.uiState.value.newsletterMessage
        )
    }
}
