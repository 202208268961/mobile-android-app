package com.autodailyboard

import android.app.Application
import androidx.room.Room
import com.autodailyboard.data.local.AppDatabase
import com.autodailyboard.data.repository.AutoRepository
import com.autodailyboard.preferences.PreferencesRepository

class AutoDailyBoardApp : Application() {
    lateinit var repository: AutoRepository
        private set

    lateinit var preferencesRepository: PreferencesRepository
        private set

    override fun onCreate() {
        super.onCreate()

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "auto_daily_board.db"
        ).build()

        preferencesRepository = PreferencesRepository(applicationContext)
        repository = AutoRepository(
            carDao = database.carDao(),
            partDao = database.partDao(),
            serviceDao = database.serviceDao(),
            preferencesRepository = preferencesRepository
        )
    }
}
