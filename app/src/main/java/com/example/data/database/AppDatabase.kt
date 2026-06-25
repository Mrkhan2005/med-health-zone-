package com.example.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.data.model.BlogArticle
import com.example.data.model.ClinicalTrial

@Database(entities = [ClinicalTrial::class, BlogArticle::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun clinicalTrialDao(): ClinicalTrialDao
    abstract fun blogArticleDao(): BlogArticleDao
}
