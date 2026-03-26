package com.autodailyboard.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.autodailyboard.data.local.entity.CarEntity
import com.autodailyboard.data.local.relation.CarWithDetails
import kotlinx.coroutines.flow.Flow

@Dao
interface CarDao {
    @Query("SELECT * FROM cars ORDER BY nickname ASC")
    fun observeCars(): Flow<List<CarEntity>>

    @Query("SELECT * FROM cars WHERE id = :carId LIMIT 1")
    fun observeCarById(carId: Long): Flow<CarEntity?>

    @Transaction
    @Query("SELECT * FROM cars WHERE id = :carId LIMIT 1")
    fun observeCarWithDetails(carId: Long): Flow<CarWithDetails?>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(car: CarEntity): Long

    @Update
    suspend fun update(car: CarEntity)

    @Delete
    suspend fun delete(car: CarEntity)
}
