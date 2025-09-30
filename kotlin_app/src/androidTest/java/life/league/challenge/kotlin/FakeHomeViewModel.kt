package life.league.challenge.kotlin

import life.league.challenge.kotlin.data.model.PostUserModel
import life.league.challenge.kotlin.ui.UiState
import life.league.challenge.kotlin.ui.home.HomeViewModel

class FakeHomeViewModel : HomeViewModel(FakeHomeRepository()) {

    init {
        // Prepopulate the UI state
        apiKeyState.value = UiState.Success("fake-api-key")

        postUserListState.add(
            PostUserModel(
                id = 1,
                title = "T1",
                body = "B1",
                userId = 1,
                name = "Bijoy",
                avatar = "avatar_url"
            )
        )
    }

}
