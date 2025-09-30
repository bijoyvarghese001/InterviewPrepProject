import life.league.challenge.kotlin.data.api.Api
import life.league.challenge.kotlin.data.model.Account
import life.league.challenge.kotlin.data.model.Post
import life.league.challenge.kotlin.data.model.User
import life.league.challenge.kotlin.data.repository.IHomeRepository
import javax.inject.Inject

/**
 * Concrete implementation of [IHomeRepository] using Retrofit API.
 * Handles network requests to fetch posts, users, and API key.
 */
 class HomeRepository @Inject constructor(private val api: Api) : IHomeRepository {
    override suspend fun fetchApiKey(username: String, password: String): Account? {
        return api.login(username, password)
    }

    override suspend fun fetchPosts(accessToken: String): List<Post> {
        return api.fetchPosts(accessToken)
    }

    override suspend fun fetchUsers(accessToken: String): List<User> {
        return api.fetchUsers(accessToken)
    }

}
