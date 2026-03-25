package com.fortunekookie.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fortunekookie.data.FortuneRepository
import com.fortunekookie.data.FortuneSeeder
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FortuneKookieViewModel(
    private val repository: FortuneRepository,
    private val seeder: FortuneSeeder
) : ViewModel() {

    private val _uiState = MutableStateFlow(FortuneKookieUiState())
    val uiState: StateFlow<FortuneKookieUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            seeder.seedIfEmpty()
            loadNewFortune()
        }
    }

    fun onCookieTap() {
        when (_uiState.value.cookieState) {
            CookieState.WHOLE -> breakCookie()
            CookieState.BROKEN -> revealFortune()
            CookieState.REVEALED -> Unit
        }
    }

    fun breakCookie() {
        _uiState.update {
            it.copy(
                cookieState = CookieState.BROKEN,
                isPaperVisible = true,
                isFortuneVisible = false
            )
        }
    }

    fun revealFortune() {
        _uiState.update {
            it.copy(
                cookieState = CookieState.REVEALED,
                isPaperVisible = true,
                isFortuneVisible = true
            )
        }
    }

    fun newFortune() {
        viewModelScope.launch {
            loadNewFortune()
            _uiState.update {
                it.copy(
                    cookieState = CookieState.WHOLE,
                    isPaperVisible = false,
                    isFortuneVisible = false
                )
            }
        }
    }

    private suspend fun loadNewFortune() {
        val randomFortune = repository.getRandomFortuneText()
        _uiState.update { current ->
            current.copy(currentFortune = randomFortune)
        }
    }

    companion object {
        fun factory(
            repository: FortuneRepository,
            seeder: FortuneSeeder
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return FortuneKookieViewModel(repository, seeder) as T
            }
        }
    }
}
