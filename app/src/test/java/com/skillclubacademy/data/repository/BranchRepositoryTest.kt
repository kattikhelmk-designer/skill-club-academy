package com.skillclubacademy.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class BranchRepositoryTest {

    private lateinit var repository: BranchRepository

    @Before
    fun setUp() {
        repository = BranchRepository()
    }

    @Test
    fun `getBranches returns 5 branches`() {
        assertEquals(5, repository.getBranches().size)
    }

    @Test
    fun `getBranches includes private home sessions`() {
        val names = repository.getBranches().map { it.name }

        assertTrue(names.any { it.contains("Private Home Sessions", ignoreCase = true) })
        assertTrue(names.any { it.contains("Crystal Plaza", ignoreCase = true) })
    }

    @Test
    fun `getBranchById returns correct detail url`() {
        val branch = repository.getBranchById(2)

        assertNotNull(branch)
        assertEquals(
            "https://www.skillclubsportacademy.com/Branch/2",
            branch!!.detailUrl
        )
    }

    @Test
    fun `getBranchById returns null for unknown id`() {
        assertEquals(null, repository.getBranchById(0))
    }
}
