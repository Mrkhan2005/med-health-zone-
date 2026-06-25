package com.example

import android.app.Application
import androidx.room.Room
import com.example.data.database.AppDatabase
import com.example.data.preferences.PreferenceManager
import com.example.data.repository.MedRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MedApplication : Application() {

    // Global Manual DI Container / Service Locator
    lateinit var database: AppDatabase
        private set

    lateinit var repository: MedRepository
        private set

    lateinit var preferenceManager: PreferenceManager
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this

        // Initialize Room Local SQLite Database
        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "med_health_zone_db"
        )
        .fallbackToDestructiveMigration() // Simple caching migration strategy
        .build()

        // Initialize Repositories
        repository = MedRepository(
            clinicalTrialDao = database.clinicalTrialDao(),
            blogArticleDao = database.blogArticleDao()
        )

        // Initialize Shared Preferences / PreferenceManager
        preferenceManager = PreferenceManager(applicationContext)

        // Pre-populate mock trials and resources asynchronously on startup
        CoroutineScope(Dispatchers.IO).launch {
            repository.populateInitialDataIfNeeded()
        }
    }

    companion object {
        lateinit var instance: MedApplication
            private set
    }
}
