package com.autodailyboard.util

import com.autodailyboard.data.local.entity.CarEntity

object Validators {
    private val plateRegex = Regex("^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$")

    fun validateCar(
        nickname: String,
        brand: String,
        model: String,
        plate: String,
        year: String,
        currentKm: String
    ): String? {
        if (nickname.isBlank() || brand.isBlank() || model.isBlank()) {
            return "Preencha nome, marca e modelo do carro."
        }

        val normalizedPlate = plate.trim().uppercase()
        if (!plateRegex.matches(normalizedPlate)) {
            return "Placa inválida. Use formato Mercosul (ABC1D23)."
        }

        val yearValue = year.toIntOrNull() ?: return "Ano do carro inválido."
        if (yearValue !in 1950..2100) {
            return "Ano do carro fora da faixa permitida."
        }

        val kmValue = currentKm.toIntOrNull() ?: return "Quilometragem atual inválida."
        if (kmValue < 0) {
            return "Quilometragem não pode ser negativa."
        }

        return null
    }

    fun validatePart(
        name: String,
        category: String,
        brand: String,
        replacementEveryKm: String,
        replacementEveryMonths: String,
        installedAtKm: String,
        car: CarEntity?
    ): String? {
        if (name.isBlank() || category.isBlank() || brand.isBlank()) {
            return "Preencha nome, categoria e marca da peça."
        }

        val kmInterval = replacementEveryKm.toIntOrNull()
        val monthsInterval = replacementEveryMonths.toIntOrNull()

        if (kmInterval == null && monthsInterval == null) {
            return "Informe intervalo por km, por meses ou ambos."
        }

        if (kmInterval != null && kmInterval <= 0) {
            return "Intervalo por km precisa ser maior que zero."
        }

        if (monthsInterval != null && monthsInterval <= 0) {
            return "Intervalo por meses precisa ser maior que zero."
        }

        val installedKmValue = installedAtKm.toIntOrNull() ?: return "KM de instalação inválido."
        if (installedKmValue < 0) {
            return "KM de instalação não pode ser negativo."
        }

        val carKm = car?.currentKm ?: 0
        if (installedKmValue > carKm) {
            return "KM de instalação não pode ser maior que o KM atual do carro."
        }

        return null
    }

    fun validateService(
        serviceType: String,
        odometerKm: String,
        car: CarEntity?
    ): String? {
        if (serviceType.isBlank()) {
            return "Informe o tipo de serviço."
        }

        val odometerValue = odometerKm.toIntOrNull() ?: return "KM do serviço inválido."
        if (odometerValue < 0) {
            return "KM do serviço não pode ser negativo."
        }

        if (car != null && odometerValue < car.currentKm) {
            return "KM do serviço não pode ser menor que o KM atual do carro."
        }

        return null
    }
}
