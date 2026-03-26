package com.autodailyboard.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.autodailyboard.data.local.entity.ServiceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ServiceDao {
    @Query("SELECT * FROM services ORDER BY serviceDate DESC")
    fun observeAllServices(): Flow<List<ServiceEntity>>

    @Query("SELECT * FROM services WHERE carId = :carId ORDER BY serviceDate DESC")
    fun observeServicesByCar(carId: Long): Flow<List<ServiceEntity>>

    @Query("SELECT * FROM services WHERE partId = :partId ORDER BY serviceDate DESC")
    fun observeServicesByPart(partId: Long): Flow<List<ServiceEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(service: ServiceEntity): Long

    @Update
    suspend fun update(service: ServiceEntity)

    @Delete
    suspend fun delete(service: ServiceEntity)
}
