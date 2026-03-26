package com.autodailyboard.domain.model

data class MaintenanceAlert(
    val carId: Long,
    val carName: String,
    val partId: Long,
    val partName: String,
    val status: MaintenanceStatus,
    val kmRemaining: Int?,
    val daysRemaining: Int?
)
