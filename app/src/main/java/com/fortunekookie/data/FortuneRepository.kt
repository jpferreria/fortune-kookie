package com.fortunekookie.data

import com.fortunekookie.data.local.FortuneDao

class FortuneRepository(private val dao: FortuneDao) {
    suspend fun getRandomFortuneText(): String {
        return dao.getRandomFortune()?.text ?: "Great luck is finding its way to you."
    }
}
