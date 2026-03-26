package com.autodailyboard.preferences

data class UserPreferences(
    val alertAdvanceKm: Int = 500,
    val alertAdvanceDays: Int = 15,
    val showOnlyPendingAlerts: Boolean = false
)
