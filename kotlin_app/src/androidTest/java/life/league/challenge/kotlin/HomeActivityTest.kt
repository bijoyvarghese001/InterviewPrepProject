package life.league.challenge.kotlin

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.testing.BindValue
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.UninstallModules
import life.league.challenge.kotlin.data.repository.IHomeRepository
import life.league.challenge.kotlin.di.NetworkModule
import life.league.challenge.kotlin.ui.home.HomeActivity
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Hilt + Compose UI test for HomeActivity.
 * Uses a fake repository for controlled test data.
 */
@UninstallModules(NetworkModule::class) // remove real repository
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class HomeActivityTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<HomeActivity>()

    // Bind the fake repository so Hilt injects it into HomeViewModel
    @BindValue
    val fakeRepository: IHomeRepository = FakeHomeRepository()

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun homeScreen_displaysTopBarAndPosts() {
        composeRule.onNodeWithText("Posts")
            .assertExists("Posts did not appear") // waits for node
            .assertIsDisplayed()

        composeRule.onNodeWithText("Bijoy")
            .assertExists()
            .assertIsDisplayed()

        composeRule.onNodeWithText("T1")
            .assertExists()
            .assertIsDisplayed()

        composeRule.onNodeWithText("B1")
            .assertExists()
            .assertIsDisplayed()

    }
}

