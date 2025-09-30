package life.league.challenge.kotlin.data.repository

import life.league.challenge.kotlin.data.model.Account
import life.league.challenge.kotlin.data.model.Post
import life.league.challenge.kotlin.data.model.User

/**
 * Repository interface for fetching home screen related data.
 */
interface IHomeRepository {
    suspend fun fetchApiKey(username: String, password: String): Account?
    suspend fun fetchPosts(accessToken: String): List<Post>
    suspend fun fetchUsers(accessToken: String): List<User>
}
