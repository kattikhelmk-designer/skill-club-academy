package com.skillclubacademy.ui.courses

import com.skillclubacademy.data.model.Course
import com.skillclubacademy.data.repository.CourseRepository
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
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CoursesViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val courseRepository: CourseRepository = mockk()
    private val networkMonitor: NetworkMonitor = mockk(relaxed = true)

    @Test
    fun `loadCourses populates list when online`() = runTest {
        val courses = listOf(
            Course(1, "Beginner Classes", "3–14 Years", "https://example.com/1.jpg")
        )

        every { networkMonitor.isOnlineFlow } returns flowOf(true)
        every { networkMonitor.isOnline() } returns true
        every { courseRepository.getCourses() } returns courses

        val viewModel = CoursesViewModel(courseRepository, networkMonitor)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertEquals(1, state.courses.size)
    }

    @Test
    fun `loadCourses sets error when offline`() = runTest {
        every { networkMonitor.isOnlineFlow } returns flowOf(false)
        every { networkMonitor.isOnline() } returns false

        val viewModel = CoursesViewModel(courseRepository, networkMonitor)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNotNull(state.error)
    }
}
