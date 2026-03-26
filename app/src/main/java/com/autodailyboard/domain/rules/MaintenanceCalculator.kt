package com.autodailyboard.domain.rules

import com.autodailyboard.data.local.entity.CarEntity
import com.autodailyboard.data.local.entity.PartEntity
import com.autodailyboard.data.local.entity.ServiceEntity
import com.autodailyboard.domain.model.MaintenanceAlert
import com.autodailyboard.domain.model.MaintenanceStatus
import com.autodailyboard.preferences.UserPreferences
import kotlin.math.min

object MaintenanceCalculator {

    fun buildAlerts(
        cars: List<CarEntity>,
        parts: List<PartEntity>,
        services: List<ServiceEntity>,
        prefs: UserPreferences,
        nowMillis: Long = System.currentTimeMillis()
    ): List<MaintenanceAlert> {
        val servicesByPart = services.groupBy { it.partId }
        val carsById = cars.associateBy { it.id }

        return parts.mapNotNull { part ->
            val car = carsById[part.carId] ?: return@mapNotNull null
            val latestService = servicesByPart[part.id]
                ?.maxByOrNull { it.serviceDate }

            val baseKm = latestService?.odometerKm ?: part.installedAtKm
            val baseDate = latestService?.serviceDate ?: part.installedAtDate

            val kmRemaining = part.replacementEveryKm?.let { interval ->
                (baseKm + interval) - car.currentKm
            }

            val daysRemaining = part.replacementEveryMonths?.let { intervalMonths ->
                val intervalMillis = intervalMonths * 30L * 24L * 60L * 60L * 1000L
                val dueAt = baseDate + intervalMillis
                ((dueAt - nowMillis) / (24L * 60L * 60L * 1000L)).toInt()
            }

            val status = evaluateStatus(kmRemaining, daysRemaining, prefs)

            MaintenanceAlert(
                carId = car.id,
                carName = car.nickname,
                partId = part.id,
                partName = part.name,
                status = status,
                kmRemaining = kmRemaining,
                daysRemaining = daysRemaining
            )
        }.sortedBy { it.status.ordinal }
    }

    private fun evaluateStatus(
        kmRemaining: Int?,
        daysRemaining: Int?,
        prefs: UserPreferences
    ): MaintenanceStatus {
        val minRemaining = min(kmRemaining ?: Int.MAX_VALUE, daysRemaining ?: Int.MAX_VALUE)

        return when {
            (kmRemaining != null && kmRemaining < 0) || (daysRemaining != null && daysRemaining < 0) -> {
                MaintenanceStatus.OVERDUE
            }
            (kmRemaining != null && kmRemaining <= prefs.alertAdvanceKm) ||
                (daysRemaining != null && daysRemaining <= prefs.alertAdvanceDays) ||
                minRemaining <= 0 -> {
                MaintenanceStatus.DUE_SOON
            }
            else -> MaintenanceStatus.ON_TIME
        }
    }
}
