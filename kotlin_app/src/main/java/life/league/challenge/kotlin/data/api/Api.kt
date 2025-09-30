package life.league.challenge.kotlin.data.api

import life.league.challenge.kotlin.data.model.Account
import life.league.challenge.kotlin.data.model.Post
import life.league.challenge.kotlin.data.model.User
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

/**
 * Retrofit API interface definition using coroutines. Feel free to change this implementation to
 * suit your chosen architecture pattern and concurrency tools
 */
interface Api {

    @GET("login")
    suspend fun login(@Header("Authorization") credentials: String?): Account
    @GET("login")
    suspend fun login(@Query("username") username: String, @Query("password") password: String): Account
    @GET("posts")
    suspend fun fetchPosts(@Header("x-access-token") accessToken: String): List<Post>
    @GET("users")
    suspend fun fetchUsers(@Header("x-access-token") accessToken: String): List<User>

}
