package com.fortunekookie.data

import com.fortunekookie.data.local.FortuneDao
import com.fortunekookie.data.local.FortuneEntity
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FortuneSeederTest {

    @Test
    fun `seed inserts exactly 100 fortunes when empty`() = runTest {
        val dao = FakeFortuneDao()
        val seeder = FortuneSeeder(dao)

        seeder.seedIfEmpty()

        assertEquals(100, dao.count())
    }

    @Test
    fun `seed does not replace existing fortunes`() = runTest {
        val dao = FakeFortuneDao(initial = listOf(FortuneEntity(1, "existing")))
        val seeder = FortuneSeeder(dao)

        seeder.seedIfEmpty()

        assertEquals(1, dao.count())
        assertTrue(dao.items.first().text == "existing")
    }

    private class FakeFortuneDao(initial: List<FortuneEntity> = emptyList()) : FortuneDao {
        val items = initial.toMutableList()

        override suspend fun insertAll(fortunes: List<FortuneEntity>) {
            items.clear()
            items.addAll(fortunes)
        }

        override suspend fun count(): Int = items.size

        override suspend fun getRandomFortune(): FortuneEntity? = items.firstOrNull()
    }
}
