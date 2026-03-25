package com.fortunekookie.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [FortuneEntity::class], version = 1, exportSchema = false)
abstract class FortuneDatabase : RoomDatabase() {
    abstract fun fortuneDao(): FortuneDao
}
