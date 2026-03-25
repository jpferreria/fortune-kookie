package com.fortunekookie.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FortuneDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(fortunes: List<FortuneEntity>)

    @Query("SELECT COUNT(*) FROM fortunes")
    suspend fun count(): Int

    @Query("SELECT * FROM fortunes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomFortune(): FortuneEntity?
}
