package com.autodailyboard.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "cars",
    indices = [Index(value = ["plate"], unique = true)]
)
data class CarEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nickname: String,
    val brand: String,
    val model: String,
    val plate: String,
    val year: Int,
    val currentKm: Int,
    val createdAt: Long = System.currentTimeMillis()
)
