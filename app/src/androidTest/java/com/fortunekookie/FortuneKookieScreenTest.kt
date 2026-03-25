package com.fortunekookie

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class FortuneKookieScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun appTitle_isDisplayed() {
        composeRule.onNodeWithText("Fortune Kookie").assertIsDisplayed()
    }
}
