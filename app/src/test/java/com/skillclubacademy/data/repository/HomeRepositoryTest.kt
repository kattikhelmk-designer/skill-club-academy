package com.skillclubacademy.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

class HomeRepositoryTest {

    private lateinit var repository: HomeRepository

    @Before
    fun setUp() {
        repository = HomeRepository(CourseRepository(), BranchRepository())
    }

    @Test
    fun `getStats returns positive academy metrics`() {
        val stats = repository.getStats()

        assertEquals(25, stats.instructors)
        assertEquals(5, stats.pools)
        assertEquals(500, stats.happyClients)
    }

    @Test
    fun `getTestimonials returns three reviews`() {
        val testimonials = repository.getTestimonials()

        assertEquals(3, testimonials.size)
        assertEquals("Amina Siddique", testimonials[0].name)
        assertEquals(5, testimonials[0].rating)
    }

    @Test
    fun `getCoursesPreview returns at most 4 courses`() {
        val preview = repository.getCoursesPreview()

        assertFalse(preview.isEmpty())
        assertEquals(4, preview.size)
    }

    @Test
    fun `getBranchesPreview returns all branches`() {
        assertEquals(5, repository.getBranchesPreview().size)
    }
}
