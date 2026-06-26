package com.skillclubacademy.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CourseRepositoryTest {

    private lateinit var repository: CourseRepository

    @Before
    fun setUp() {
        repository = CourseRepository()
    }

    @Test
    fun `getCourses returns 8 courses`() {
        assertEquals(8, repository.getCourses().size)
    }

    @Test
    fun `getCourses includes all required course titles`() {
        val titles = repository.getCourses().map { it.title }

        assertTrue(titles.contains("Beginner Classes"))
        assertTrue(titles.contains("Beginner Membership"))
        assertTrue(titles.contains("Adult Classes"))
        assertTrue(titles.contains("Adult Membership"))
        assertTrue(titles.contains("Intermediate / Senior Squad Classes"))
        assertTrue(titles.contains("Intermediate / Senior Squad Membership"))
    }

    @Test
    fun `getCourseById returns correct detail url`() {
        val course = repository.getCourseById(3)

        assertNotNull(course)
        assertEquals(
            "https://www.skillclubsportacademy.com/Course/Packages/3",
            course!!.detailUrl
        )
    }

    @Test
    fun `getCourseById returns null for unknown id`() {
        assertEquals(null, repository.getCourseById(99))
    }
}
