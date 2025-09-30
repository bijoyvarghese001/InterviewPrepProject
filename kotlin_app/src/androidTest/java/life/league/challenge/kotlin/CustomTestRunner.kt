package life.league.challenge.kotlin

import android.app.Application
import android.content.Context
import androidx.test.runner.AndroidJUnitRunner
import dagger.hilt.android.testing.HiltTestApplication

class CustomTestRunner : AndroidJUnitRunner() {
    override fun newApplication(cl: ClassLoader?, name: String?, context: Context?): Application {
        // Use Hilt’s generated test application
        return super.newApplication(cl, HiltTestApplication::class.java.name, context)
    }
}
