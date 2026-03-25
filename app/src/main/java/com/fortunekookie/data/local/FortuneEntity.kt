package com.fortunekookie.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fortunes")
data class FortuneEntity(
    @PrimaryKey val id: Int,
    val text: String
)
