package com.autodailyboard

import com.autodailyboard.data.local.entity.CarEntity
import com.autodailyboard.data.local.entity.PartEntity
import com.autodailyboard.data.local.entity.ServiceEntity
import com.autodailyboard.domain.model.MaintenanceStatus
import com.autodailyboard.domain.rules.MaintenanceCalculator
import com.autodailyboard.preferences.UserPreferences
import org.junit.Assert.assertEquals
import org.junit.Test

class MaintenanceCalculatorTest {

    @Test
    fun `returns overdue when km exceeded`() {
        val car = CarEntity(id = 1, nickname = "Meu Carro", brand = "VW", model = "Gol", plate = "ABC1D23", year = 2018, currentKm = 10500)
        val part = PartEntity(
            id = 1,
            carId = 1,
            name = "Óleo do motor",
            category = "Lubrificação",
            brand = "MarcaX",
            replacementEveryKm = 10000,
            replacementEveryMonths = null,
            installedAtKm = 0,
            installedAtDate = 0L
        )

        val alerts = MaintenanceCalculator.buildAlerts(
            cars = listOf(car),
            parts = listOf(part),
            services = emptyList(),
            prefs = UserPreferences(alertAdvanceKm = 500, alertAdvanceDays = 15),
            nowMillis = 0L
        )

        assertEquals(MaintenanceStatus.OVERDUE, alerts.first().status)
    }

    @Test
    fun `returns due soon when within advance days`() {
        val now = 1_000_000_000L
        val thirtyDaysMillis = 30L * 24L * 60L * 60L * 1000L
        val installedNearDue = now - (thirtyDaysMillis - (10L * 24L * 60L * 60L * 1000L))

        val car = CarEntity(id = 1, nickname = "Meu Carro", brand = "Fiat", model = "Uno", plate = "DEF1G34", year = 2016, currentKm = 50000)
        val part = PartEntity(
            id = 10,
            carId = 1,
            name = "Filtro de ar",
            category = "Filtro",
            brand = "MarcaY",
            replacementEveryKm = null,
            replacementEveryMonths = 1,
            installedAtKm = 45000,
            installedAtDate = installedNearDue
        )

        val alerts = MaintenanceCalculator.buildAlerts(
            cars = listOf(car),
            parts = listOf(part),
            services = emptyList(),
            prefs = UserPreferences(alertAdvanceKm = 500, alertAdvanceDays = 15),
            nowMillis = now
        )

        assertEquals(MaintenanceStatus.DUE_SOON, alerts.first().status)
    }

    @Test
    fun `uses latest service as baseline`() {
        val car = CarEntity(id = 2, nickname = "Sedan", brand = "Honda", model = "City", plate = "GHI1J56", year = 2020, currentKm = 30000)
        val part = PartEntity(
            id = 20,
            carId = 2,
            name = "Pneu",
            category = "Rodagem",
            brand = "MarcaZ",
            replacementEveryKm = 10000,
            replacementEveryMonths = null,
            installedAtKm = 0,
            installedAtDate = 0L
        )
        val service = ServiceEntity(
            id = 1,
            carId = 2,
            partId = 20,
            serviceType = "Troca de pneus",
            notes = "ok",
            odometerKm = 25000,
            serviceDate = 0L,
            cost = 1000.0
        )

        val alerts = MaintenanceCalculator.buildAlerts(
            cars = listOf(car),
            parts = listOf(part),
            services = listOf(service),
            prefs = UserPreferences(alertAdvanceKm = 500, alertAdvanceDays = 15),
            nowMillis = 0L
        )

        assertEquals(5000, alerts.first().kmRemaining)
        assertEquals(MaintenanceStatus.ON_TIME, alerts.first().status)
    }
}
