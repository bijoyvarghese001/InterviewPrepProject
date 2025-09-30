package life.league.challenge.kotlin


import life.league.challenge.kotlin.data.model.Post
import life.league.challenge.kotlin.data.model.User
import life.league.challenge.kotlin.data.model.Account
import life.league.challenge.kotlin.data.repository.IHomeRepository

class FakeHomeRepository : IHomeRepository {
    override suspend fun fetchApiKey(username: String, password: String): Account? {
        return Account(apiKey = "fake-api-key")
    }

    override suspend fun fetchPosts(accessToken: String): List<Post> {
        return listOf(
            Post(id = 1, userId = 1, title = "T1", body = "B1")
        )
    }

    override suspend fun fetchUsers(accessToken: String): List<User> {
        return listOf(
            User(id = 1, name = "Bijoy", avatar = "avatar_url")
        )
    }
}
