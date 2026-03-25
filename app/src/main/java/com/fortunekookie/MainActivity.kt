package com.fortunekookie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.room.Room
import com.fortunekookie.data.FortuneRepository
import com.fortunekookie.data.FortuneSeeder
import com.fortunekookie.data.local.FortuneDatabase
import com.fortunekookie.ui.FortuneKookieScreen
import com.fortunekookie.ui.FortuneKookieViewModel

class MainActivity : ComponentActivity() {

    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            FortuneDatabase::class.java,
            "fortune-kookie.db"
        ).build()
    }

    private val viewModel: FortuneKookieViewModel by viewModels {
        val dao = database.fortuneDao()
        val repository = FortuneRepository(dao)
        val seeder = FortuneSeeder(dao)
        FortuneKookieViewModel.factory(repository, seeder)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val uiState by viewModel.uiState.collectAsState()

            MaterialTheme {
                Surface {
                    FortuneKookieScreen(
                        uiState = uiState,
                        onCookieTap = viewModel::onCookieTap,
                        onNewFortune = viewModel::newFortune,
                        onBreakCookie = viewModel::breakCookie,
                        onExit = { finish() }
                    )
                }
            }
        }
    }
}
