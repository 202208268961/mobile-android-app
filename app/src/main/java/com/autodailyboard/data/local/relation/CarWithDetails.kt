package com.autodailyboard.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.autodailyboard.data.local.entity.CarEntity
import com.autodailyboard.data.local.entity.PartEntity
import com.autodailyboard.data.local.entity.ServiceEntity

data class CarWithDetails(
    @Embedded val car: CarEntity,
    @Relation(parentColumn = "id", entityColumn = "carId")
    val parts: List<PartEntity>,
    @Relation(parentColumn = "id", entityColumn = "carId")
    val services: List<ServiceEntity>
)
