package com.madhwanikritika.repoworld.viewModel

import com.madhwanikritika.repoworld.network.model.UserProfile
import com.madhwanikritika.repoworld.network.model.UserRepository
import com.madhwanikritika.repoworld.repository.HomeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @Mock
    private lateinit var repository: HomeRepository

    private lateinit var viewModel: HomeViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        viewModel = HomeViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testInitialState() {
        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertNull(state.error)
        assertNull(state.userProfile)
        assertTrue(state.userRepositories.isEmpty())
    }

    @Test
    fun testFetchSearchResultsSuccess() = runTest {
        val mockProfile = UserProfile(
            name = "The Octocat",
            avatarUrl = "https://example.com/avatar.png"
        )
        val mockRepos = listOf(
            UserRepository(
                name = "Hello-World",
                description = "My first repo",
                updatedAt = "2023-12-01T10:00:00Z",
                stargazersCount = 100,
                forks = 50
            )
        )

        `when`(repository.getUserProfile("octocat")).thenReturn(mockProfile)
        `when`(repository.getUserRepositories("octocat")).thenReturn(mockRepos)

        viewModel.fetchSearchResults("octocat")
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNull(state.error)
        assertNotNull(state.userProfile)
        assertEquals(1, state.userRepositories.size)
        assertEquals("Hello-World", state.userRepositories[0].name)
    }

    @Test
    fun testFetchSearchResultsError() = runTest {
        `when`(repository.getUserProfile("invalid"))
            .thenThrow(RuntimeException("Network error"))

        viewModel.fetchSearchResults("invalid")
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNotNull(state.error)
    }

}