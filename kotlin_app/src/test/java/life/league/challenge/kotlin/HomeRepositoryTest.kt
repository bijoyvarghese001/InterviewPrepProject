package life.league.challenge.kotlin

import HomeRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import life.league.challenge.kotlin.data.api.Api
import life.league.challenge.kotlin.data.model.Account
import life.league.challenge.kotlin.data.model.Post
import life.league.challenge.kotlin.data.model.User
import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for HomeRepository using MockK and coroutine test framework.
 */
class HomeRepositoryTest {

    private val apiMock = mockk<Api>()
    private val repository = HomeRepository(apiMock)

    @Test
    fun `fetchApiKey returns Account on success`() = runTest {
        val account = Account(apiKey = "random_key")
        coEvery { apiMock.login("user", "pass") } returns account
        val result = repository.fetchApiKey("user", "pass")
        assertEquals(account, result)
        repository.fetchApiKey("user", "pass")
        coVerify (atLeast = 2){ apiMock.login("user", "pass") }
    }

    @Test(expected = RuntimeException::class)
    fun `fetchApiKey throws exception`() = runTest {
        coEvery { apiMock.login(any(), any()) } throws RuntimeException("Network error")
        repository.fetchApiKey("user", "pass")
    }

    @Test
    fun `fetchPosts returns list of posts`() = runTest {
        val posts = listOf(Post(1, 1, "T1", "B1"))
        coEvery { apiMock.fetchPosts("token") } returns posts
        val result = repository.fetchPosts("token")
        assertEquals(posts, result)
        coVerify { apiMock.fetchPosts("token") }
    }

    @Test
    fun `fetchPosts returns empty list`() = runTest {
        coEvery { apiMock.fetchPosts("token") } returns emptyList()
        val result = repository.fetchPosts("token")
        assertTrue(result.isEmpty())
    }

    @Test(expected = RuntimeException::class)
    fun `fetchPosts throws exception`() = runTest {
        coEvery { apiMock.fetchPosts(any()) } throws RuntimeException("Network error")
        repository.fetchPosts("token")
    }

    @Test
    fun `fetchUsers returns list of users`() = runTest {
        val users = listOf(User(1, "url", "Bijoy"))
        coEvery { apiMock.fetchUsers("token") } returns users
        val result = repository.fetchUsers("token")
        assertEquals(users, result)
        coVerify { apiMock.fetchUsers("token") }
    }

    @Test
    fun `fetchUsers returns empty list`() = runTest {
        coEvery { apiMock.fetchUsers("token") } returns emptyList()
        val result = repository.fetchUsers("token")
        assertTrue(result.isEmpty())
    }

    @Test(expected = RuntimeException::class)
    fun `fetchUsers throws exception`() = runTest {
        coEvery { apiMock.fetchUsers(any()) } throws RuntimeException("Network error")
        repository.fetchUsers("token")
    }
}
