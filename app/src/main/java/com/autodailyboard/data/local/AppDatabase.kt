package com.autodailyboard.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.autodailyboard.data.local.dao.CarDao
import com.autodailyboard.data.local.dao.PartDao
import com.autodailyboard.data.local.dao.ServiceDao
import com.autodailyboard.data.local.entity.CarEntity
import com.autodailyboard.data.local.entity.PartEntity
import com.autodailyboard.data.local.entity.ServiceEntity

@Database(
    entities = [CarEntity::class, PartEntity::class, ServiceEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun carDao(): CarDao
    abstract fun partDao(): PartDao
    abstract fun serviceDao(): ServiceDao
}
