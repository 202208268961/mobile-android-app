package com.autodailyboard.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_settings")

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val alertAdvanceKm = intPreferencesKey("alert_advance_km")
        val alertAdvanceDays = intPreferencesKey("alert_advance_days")
        val showOnlyPendingAlerts = booleanPreferencesKey("show_only_pending_alerts")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { pref ->
        UserPreferences(
            alertAdvanceKm = pref[Keys.alertAdvanceKm] ?: 500,
            alertAdvanceDays = pref[Keys.alertAdvanceDays] ?: 15,
            showOnlyPendingAlerts = pref[Keys.showOnlyPendingAlerts] ?: false
        )
    }

    suspend fun updateAlertAdvanceKm(value: Int) {
        context.dataStore.edit { pref ->
            pref[Keys.alertAdvanceKm] = value
        }
    }

    suspend fun updateAlertAdvanceDays(value: Int) {
        context.dataStore.edit { pref ->
            pref[Keys.alertAdvanceDays] = value
        }
    }

    suspend fun updateShowOnlyPendingAlerts(value: Boolean) {
        context.dataStore.edit { pref ->
            pref[Keys.showOnlyPendingAlerts] = value
        }
    }
}
