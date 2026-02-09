package com.madhwanikritika.repoworld.repository

import com.madhwanikritika.repoworld.network.model.UserProfile
import com.madhwanikritika.repoworld.network.model.UserRepository
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertNotNull
import junit.framework.TestCase.assertNull
import org.junit.Test

class HomeRepositoryTest {

    @Test
    fun testUserProfileWithNullName() {
        val profile = UserProfile(
            avatarUrl = "https://example.com/avatar.png",
            name = null
        )
        assertNotNull(profile.avatarUrl)
        assertNull(profile.name)
    }

    @Test
    fun testRepositoryWithNullDescription() {
        val repo = UserRepository(
            name = "test-repo",
            description = null,
            updatedAt = "2023-12-01T10:00:00Z",
            stargazersCount = 10,
            forks = 5
        )
        assertNull(repo.description)
        assertEquals("test-repo", repo.name)
    }

    @Test
    fun testUserRepositoryCreation() {
        val repo = UserRepository(
            name = "Kritika",
            description = "My first repository",
            updatedAt = "2023-12-01T10:00:00Z",
            stargazersCount = 1500,
            forks = 800
        )
        assertEquals("Kritika", repo.name)
        assertEquals(1500, repo.stargazersCount)
        assertEquals(800, repo.forks)
    }

    @Test
    fun testEmptyRepositoryList() {
        val repos = emptyList<UserRepository>()
        val total = repos.size
        assertEquals(0, total)
    }
}