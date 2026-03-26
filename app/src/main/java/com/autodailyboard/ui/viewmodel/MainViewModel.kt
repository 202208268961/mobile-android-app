package com.autodailyboard.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.autodailyboard.AutoDailyBoardApp
import com.autodailyboard.data.local.entity.CarEntity
import com.autodailyboard.data.local.entity.PartEntity
import com.autodailyboard.data.local.entity.ServiceEntity
import com.autodailyboard.data.repository.AutoRepository
import com.autodailyboard.domain.model.MaintenanceAlert
import com.autodailyboard.preferences.PreferencesRepository
import com.autodailyboard.preferences.UserPreferences
import com.autodailyboard.util.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MainUiState(
    val cars: List<CarEntity> = emptyList(),
    val alerts: List<MaintenanceAlert> = emptyList(),
    val preferences: UserPreferences = UserPreferences(),
    val message: String? = null
)

class MainViewModel(
    application: Application,
    private val repository: AutoRepository,
    private val preferencesRepository: PreferencesRepository
) : AndroidViewModel(application) {

    val cars = repository.observeCars().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val alerts = repository.observeDashboardAlerts().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val preferences = preferencesRepository.preferencesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UserPreferences()
    )

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    fun clearMessage() {
        _message.value = null
    }

    fun observeCar(carId: Long) = repository.observeCarById(carId)

    fun observeParts(carId: Long) = repository.observePartsByCar(carId)

    fun observeServices(carId: Long) = repository.observeServicesByCar(carId)

    fun addCar(
        nickname: String,
        brand: String,
        model: String,
        plate: String,
        year: String,
        currentKm: String
    ) {
        val error = Validators.validateCar(nickname, brand, model, plate, year, currentKm)
        if (error != null) {
            _message.value = error
            return
        }

        viewModelScope.launch {
            runCatching {
                repository.addCar(
                    CarEntity(
                        nickname = nickname.trim(),
                        brand = brand.trim(),
                        model = model.trim(),
                        plate = plate.trim().uppercase(),
                        year = year.toInt(),
                        currentKm = currentKm.toInt()
                    )
                )
            }.onSuccess {
                _message.value = "Carro cadastrado com sucesso."
            }.onFailure {
                _message.value = "Não foi possível cadastrar o carro. Verifique se a placa já existe."
            }
        }
    }

    fun updateCar(
        existing: CarEntity,
        nickname: String,
        brand: String,
        model: String,
        plate: String,
        year: String,
        currentKm: String
    ) {
        val error = Validators.validateCar(nickname, brand, model, plate, year, currentKm)
        if (error != null) {
            _message.value = error
            return
        }

        viewModelScope.launch {
            runCatching {
                repository.updateCar(
                    existing.copy(
                        nickname = nickname.trim(),
                        brand = brand.trim(),
                        model = model.trim(),
                        plate = plate.trim().uppercase(),
                        year = year.toInt(),
                        currentKm = currentKm.toInt()
                    )
                )
            }.onSuccess {
                _message.value = "Carro atualizado com sucesso."
            }.onFailure {
                _message.value = "Nao foi possivel atualizar o carro."
            }
        }
    }

    fun deleteCar(car: CarEntity) {
        viewModelScope.launch {
            repository.deleteCar(car)
            _message.value = "Carro excluido com sucesso."
        }
    }

    fun addPart(
        carId: Long,
        name: String,
        category: String,
        brand: String,
        replacementEveryKm: String,
        replacementEveryMonths: String,
        installedAtKm: String
    ) {
        val car = cars.value.firstOrNull { it.id == carId }
        val error = Validators.validatePart(
            name,
            category,
            brand,
            replacementEveryKm,
            replacementEveryMonths,
            installedAtKm,
            car
        )
        if (error != null) {
            _message.value = error
            return
        }

        viewModelScope.launch {
            repository.addPart(
                PartEntity(
                    carId = carId,
                    name = name.trim(),
                    category = category.trim(),
                    brand = brand.trim(),
                    replacementEveryKm = replacementEveryKm.toIntOrNull(),
                    replacementEveryMonths = replacementEveryMonths.toIntOrNull(),
                    installedAtKm = installedAtKm.toInt(),
                    installedAtDate = System.currentTimeMillis()
                )
            )
            _message.value = "Peça cadastrada com sucesso."
        }
    }

    fun updatePart(
        existing: PartEntity,
        name: String,
        category: String,
        brand: String,
        replacementEveryKm: String,
        replacementEveryMonths: String,
        installedAtKm: String
    ) {
        val car = cars.value.firstOrNull { it.id == existing.carId }
        val error = Validators.validatePart(
            name,
            category,
            brand,
            replacementEveryKm,
            replacementEveryMonths,
            installedAtKm,
            car
        )
        if (error != null) {
            _message.value = error
            return
        }

        viewModelScope.launch {
            repository.updatePart(
                existing.copy(
                    name = name.trim(),
                    category = category.trim(),
                    brand = brand.trim(),
                    replacementEveryKm = replacementEveryKm.toIntOrNull(),
                    replacementEveryMonths = replacementEveryMonths.toIntOrNull(),
                    installedAtKm = installedAtKm.toInt()
                )
            )
            _message.value = "Peça atualizada com sucesso."
        }
    }

    fun deletePart(part: PartEntity) {
        viewModelScope.launch {
            repository.removePart(part)
            _message.value = "Peça excluida com sucesso."
        }
    }

    fun addService(
        carId: Long,
        partId: Long?,
        serviceType: String,
        notes: String,
        odometerKm: String,
        cost: String
    ) {
        val car = cars.value.firstOrNull { it.id == carId }
        val error = Validators.validateService(serviceType, odometerKm, car)
        if (error != null) {
            _message.value = error
            return
        }

        val km = odometerKm.toInt()

        viewModelScope.launch {
            repository.addService(
                ServiceEntity(
                    carId = carId,
                    partId = partId,
                    serviceType = serviceType.trim(),
                    notes = notes.trim(),
                    odometerKm = km,
                    serviceDate = System.currentTimeMillis(),
                    cost = cost.replace(',', '.').toDoubleOrNull()
                )
            )

            car?.let {
                if (km > it.currentKm) {
                    repository.updateCar(it.copy(currentKm = km))
                }
            }
            _message.value = "Serviço registrado com sucesso."
        }
    }

    fun updateService(
        existing: ServiceEntity,
        serviceType: String,
        notes: String,
        odometerKm: String,
        cost: String,
        partId: Long?
    ) {
        val car = cars.value.firstOrNull { it.id == existing.carId }
        val error = Validators.validateService(serviceType, odometerKm, car)
        if (error != null) {
            _message.value = error
            return
        }

        val km = odometerKm.toInt()

        viewModelScope.launch {
            repository.updateService(
                existing.copy(
                    partId = partId,
                    serviceType = serviceType.trim(),
                    notes = notes.trim(),
                    odometerKm = km,
                    cost = cost.replace(',', '.').toDoubleOrNull()
                )
            )
            car?.let {
                if (km > it.currentKm) {
                    repository.updateCar(it.copy(currentKm = km))
                }
            }
            _message.value = "Servico atualizado com sucesso."
        }
    }

    fun deleteService(service: ServiceEntity) {
        viewModelScope.launch {
            repository.removeService(service)
            _message.value = "Servico excluido com sucesso."
        }
    }

    fun updatePreferences(alertAdvanceKm: String, alertAdvanceDays: String, pendingOnly: Boolean) {
        val km = alertAdvanceKm.toIntOrNull()
        val days = alertAdvanceDays.toIntOrNull()

        if (km == null || km < 0 || days == null || days < 0) {
            _message.value = "Preferências inválidas."
            return
        }

        viewModelScope.launch {
            preferencesRepository.updateAlertAdvanceKm(km)
            preferencesRepository.updateAlertAdvanceDays(days)
            preferencesRepository.updateShowOnlyPendingAlerts(pendingOnly)
            _message.value = "Preferências salvas."
        }
    }
}

class MainViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val app = application as AutoDailyBoardApp
        @Suppress("UNCHECKED_CAST")
        return MainViewModel(
            application = application,
            repository = app.repository,
            preferencesRepository = app.preferencesRepository
        ) as T
    }
}
