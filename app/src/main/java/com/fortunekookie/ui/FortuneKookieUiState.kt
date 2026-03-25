package com.fortunekookie.ui

data class FortuneKookieUiState(
    val cookieState: CookieState = CookieState.WHOLE,
    val currentFortune: String = "",
    val isPaperVisible: Boolean = false,
    val isFortuneVisible: Boolean = false
)
