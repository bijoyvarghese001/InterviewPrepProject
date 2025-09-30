import life.league.challenge.kotlin.data.api.Api
import life.league.challenge.kotlin.data.local.AppDatabase
import life.league.challenge.kotlin.data.mapper.toDomain
import life.league.challenge.kotlin.data.mapper.toEntity
import life.league.challenge.kotlin.data.model.Account
import life.league.challenge.kotlin.data.model.Post
import life.league.challenge.kotlin.data.model.User
import life.league.challenge.kotlin.data.repository.IHomeRepository
import javax.inject.Inject

/**
 * Concrete implementation of [IHomeRepository] using Retrofit API.
 * Handles network requests to fetch posts, users, and API key.
 */
 class HomeRepository @Inject constructor(private val api: Api, private val db: AppDatabase) : IHomeRepository {
    override suspend fun fetchApiKey(username: String, password: String): Account? {
        return api.login(username, password)
    }

//    override suspend fun fetchPosts(accessToken: String): List<Post> {
//        return api.fetchPosts(accessToken)
//    }
//
//    override suspend fun fetchUsers(accessToken: String): List<User> {
//        return api.fetchUsers(accessToken)
//    }

    override suspend fun fetchPosts(accessToken: String): List<Post> {
        val local = db.postDao().getAllPosts()
        if (local.isNotEmpty()) return local.map { it.toDomain() }

        val remote = api.fetchPosts(accessToken)
        db.postDao().insertPosts(remote.map { it.toEntity() })
        return remote
    }

    override suspend fun fetchUsers(accessToken: String): List<User> {
        val local = db.userDao().getAllUsers()
        if (local.isNotEmpty()) return local.map { it.toDomain() }

        val remote = api.fetchUsers(accessToken)
        db.userDao().insertUsers(remote.map { it.toEntity() })
        return remote
    }

}
