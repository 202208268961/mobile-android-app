package com.autodailyboard.data.repository

import com.autodailyboard.data.local.dao.CarDao
import com.autodailyboard.data.local.dao.PartDao
import com.autodailyboard.data.local.dao.ServiceDao
import com.autodailyboard.data.local.entity.CarEntity
import com.autodailyboard.data.local.entity.PartEntity
import com.autodailyboard.data.local.entity.ServiceEntity
import com.autodailyboard.domain.model.MaintenanceAlert
import com.autodailyboard.domain.rules.MaintenanceCalculator
import com.autodailyboard.preferences.PreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class AutoRepository(
    private val carDao: CarDao,
    private val partDao: PartDao,
    private val serviceDao: ServiceDao,
    private val preferencesRepository: PreferencesRepository
) {
    fun observeCars(): Flow<List<CarEntity>> = carDao.observeCars()

    fun observeCarById(carId: Long): Flow<CarEntity?> = carDao.observeCarById(carId)

    fun observePartsByCar(carId: Long): Flow<List<PartEntity>> = partDao.observePartsByCar(carId)

    fun observeServicesByCar(carId: Long): Flow<List<ServiceEntity>> = serviceDao.observeServicesByCar(carId)

    fun observeDashboardAlerts(): Flow<List<MaintenanceAlert>> = combine(
        carDao.observeCars(),
        partDao.observeAllParts(),
        serviceDao.observeAllServices(),
        preferencesRepository.preferencesFlow
    ) { cars, parts, services, prefs ->
        MaintenanceCalculator.buildAlerts(
            cars = cars,
            parts = parts,
            services = services,
            prefs = prefs
        )
    }

    suspend fun addCar(car: CarEntity): Long = carDao.insert(car)

    suspend fun updateCar(car: CarEntity) = carDao.update(car)

    suspend fun deleteCar(car: CarEntity) = carDao.delete(car)

    suspend fun addPart(part: PartEntity): Long = partDao.insert(part)

    suspend fun updatePart(part: PartEntity) = partDao.update(part)

    suspend fun removePart(part: PartEntity) = partDao.delete(part)

    suspend fun addService(service: ServiceEntity): Long = serviceDao.insert(service)

    suspend fun updateService(service: ServiceEntity) = serviceDao.update(service)

    suspend fun removeService(service: ServiceEntity) = serviceDao.delete(service)
}
