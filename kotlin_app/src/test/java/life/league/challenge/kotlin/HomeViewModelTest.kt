package life.league.challenge.kotlin

import HomeRepository
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import life.league.challenge.kotlin.data.model.*
import life.league.challenge.kotlin.data.repository.IHomeRepository
import life.league.challenge.kotlin.ui.UiState
import life.league.challenge.kotlin.ui.home.HomeViewModel
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
* HomeViewModelTest
*
* Unit tests for HomeViewModel to verify:
* 1. API key retrieval (getApiKey) and correct UiState handling.
* 2. Merging of posts and users into PostUserModel (getPostsWithUsers).
*
* Uses MockK for mocking the repository and kotlinx.coroutines test utilities
* for controlling coroutine execution in a test environment.
*/
@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()
    private val testDispatcher = StandardTestDispatcher()
    private val testScope = TestScope(testDispatcher)
    private val repository = mockk<IHomeRepository>()
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        // Replace Main dispatcher with test dispatcher
        Dispatchers.setMain(testDispatcher)
        viewModel = HomeViewModel(repository)
    }

    @After
    fun tearDown() {
        // Reset Main dispatcher
        Dispatchers.resetMain()
    }

    @Test
    fun `getApiKey success sets apiKeyState`() = runTest {
        val fakeAccount = Account(apiKey = "random_key")
        coEvery { repository.fetchApiKey(any(), any()) } returns fakeAccount
        viewModel.getApiKey()
        advanceUntilIdle() // let coroutines finish
        runCurrent() // ensure all coroutines finish
        println("STATE in test = ${viewModel.apiKeyState.value}")
        val state = viewModel.apiKeyState.value
        assertTrue(state is UiState.Success<*>)
        assertEquals("random_key", (state as UiState.Success<String>).data)
    }

    @Test
    fun `getPostsWithUsers merges posts and users`() = runTest {
        val posts = listOf(Post(id = 1, title = "T1", body = "B1", userId = 10))
        val users = listOf(User(id = 10, name = "Bijoy", avatar = "url"))
        // Mock repository responses
        coEvery { repository.fetchPosts("token") } returns posts
        coEvery { repository.fetchUsers("token") } returns users
        viewModel.getPostsWithUsers("token")
        advanceUntilIdle() // wait for coroutine
        // Assert merged result
        assertEquals(1, viewModel.postUserListState.size)
        val merged = viewModel.postUserListState[0]
        assertEquals("Bijoy", merged.name)
        assertEquals("T1", merged.title)
        assertEquals("B1", merged.body)
    }
}


