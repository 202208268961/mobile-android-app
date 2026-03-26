package com.autodailyboard.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.autodailyboard.data.local.entity.PartEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PartDao {
    @Query("SELECT * FROM parts ORDER BY name ASC")
    fun observeAllParts(): Flow<List<PartEntity>>

    @Query("SELECT * FROM parts WHERE carId = :carId ORDER BY name ASC")
    fun observePartsByCar(carId: Long): Flow<List<PartEntity>>

    @Query("SELECT * FROM parts WHERE id = :partId LIMIT 1")
    fun observePartById(partId: Long): Flow<PartEntity?>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(part: PartEntity): Long

    @Update
    suspend fun update(part: PartEntity)

    @Delete
    suspend fun delete(part: PartEntity)
}
