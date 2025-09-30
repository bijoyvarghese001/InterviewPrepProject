package life.league.challenge.kotlin.ui.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import life.league.challenge.kotlin.data.model.PostUserModel
import life.league.challenge.kotlin.data.repository.IHomeRepository
import life.league.challenge.kotlin.ui.UiState
import javax.inject.Inject

/**
 * ViewModel for the Home screen.
 * Responsible for fetching API key, posts, and users, then combining them into PostUserModel list.
 */
@HiltViewModel
open class HomeViewModel @Inject constructor(
    private val repository: IHomeRepository
) : ViewModel() {

    val apiKeyState = mutableStateOf<UiState<String>>(UiState.Loading)
    val postUserListState = mutableStateListOf<PostUserModel>()

    /**
     * Fetch API key from repository and update apiKeyState.
     */
    fun getApiKey() {
        viewModelScope.launch {
            apiKeyState.value = UiState.Loading
            try {
                val account = repository.fetchApiKey("hello", "world")
                val key = account?.apiKey ?: ""
                apiKeyState.value = UiState.Success(key)
            } catch (t: Throwable) {
                apiKeyState.value = UiState.Error(t.message ?: "Unknown Error")
            }
        }
    }

    /**
     * Fetch posts and users concurrently and merge into PostUserModel list.
     * Updates postUserListState which is observed by HomeScreen composable.
     */

    fun getPostsWithUsers(accessToken: String) {
        viewModelScope.launch {
            try {
                val postsDeferred = async { repository.fetchPosts(accessToken) }
                val usersDeferred = async { repository.fetchUsers(accessToken) }
                val posts = postsDeferred.await()
                val users = usersDeferred.await()
                val postUserList = posts.map { post ->
                    val user = users.find { it.id == post.userId }
                    PostUserModel(
                        id = post.id,
                        title = post.title,
                        body = post.body,
                        userId = post.userId,
                        name = user?.name,
                        avatar = user?.avatar
                    )
                }
                postUserListState.clear()
                postUserListState.addAll(postUserList)
                Log.d("bijoy", "postUserListState = $postUserListState")

            } catch (t: Throwable) {

            }
        }
    }
}

