package com.fortunekookie.ui

import com.fortunekookie.data.FortuneRepository
import com.fortunekookie.data.FortuneSeeder
import com.fortunekookie.data.local.FortuneDao
import com.fortunekookie.data.local.FortuneEntity
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FortuneKookieViewModelTest {

    private val dispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        kotlinx.coroutines.Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        kotlinx.coroutines.Dispatchers.resetMain()
    }

    @Test
    fun `tap transitions whole to broken then revealed`() = runTest {
        val dao = FakeFortuneDao()
        val viewModel = FortuneKookieViewModel(FortuneRepository(dao), FortuneSeeder(dao))

        advanceUntilIdle()
        assertEquals(CookieState.WHOLE, viewModel.uiState.value.cookieState)

        viewModel.onCookieTap()
        assertEquals(CookieState.BROKEN, viewModel.uiState.value.cookieState)
        assertTrue(viewModel.uiState.value.isPaperVisible)
        assertFalse(viewModel.uiState.value.isFortuneVisible)

        viewModel.onCookieTap()
        assertEquals(CookieState.REVEALED, viewModel.uiState.value.cookieState)
        assertTrue(viewModel.uiState.value.isFortuneVisible)
    }

    @Test
    fun `new fortune resets to whole and hides text`() = runTest {
        val dao = FakeFortuneDao()
        val viewModel = FortuneKookieViewModel(FortuneRepository(dao), FortuneSeeder(dao))

        advanceUntilIdle()
        viewModel.breakCookie()
        viewModel.revealFortune()

        viewModel.newFortune()
        advanceUntilIdle()

        assertEquals(CookieState.WHOLE, viewModel.uiState.value.cookieState)
        assertFalse(viewModel.uiState.value.isPaperVisible)
        assertFalse(viewModel.uiState.value.isFortuneVisible)
        assertTrue(viewModel.uiState.value.currentFortune.isNotBlank())
    }

    private class FakeFortuneDao : FortuneDao {
        private val items = mutableListOf<FortuneEntity>()

        override suspend fun insertAll(fortunes: List<FortuneEntity>) {
            items.clear()
            items.addAll(fortunes)
        }

        override suspend fun count(): Int = items.size

        override suspend fun getRandomFortune(): FortuneEntity? = items.firstOrNull()
    }
}
