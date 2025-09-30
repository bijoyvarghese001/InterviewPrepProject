package life.league.challenge.kotlin.ui.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import dagger.hilt.android.AndroidEntryPoint
import life.league.challenge.kotlin.ui.UiState

/**
 * Entry point for the Home screen of the app.
 * Uses Jetpack Compose to display a list of posts along with their user info.
 * The activity observes the HomeViewModel for API key and post data.
 */
@AndroidEntryPoint
class HomeActivity : ComponentActivity() {
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val apiKeyState = viewModel.apiKeyState.value
            // Display HomeScreen composable with posts
            HomeScreen(viewModel.postUserListState)
            // Trigger API call to get posts if API key is available
            when(apiKeyState) {
                is UiState.Success -> viewModel.getPostsWithUsers(apiKeyState.data)
                else -> {}
                //is UiState.Error -> TODO()
                //is UiState.Loading -> TODO()
            }
        }
        // Fetch the API key from repository
        viewModel.getApiKey()
    }
}

