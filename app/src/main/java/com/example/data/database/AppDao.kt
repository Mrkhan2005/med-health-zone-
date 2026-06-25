package com.example.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.BlogArticle
import com.example.data.model.ClinicalTrial
import kotlinx.coroutines.flow.Flow

@Dao
interface ClinicalTrialDao {
    @Query("SELECT * FROM clinical_trials ORDER BY title ASC")
    fun getAllTrials(): Flow<List<ClinicalTrial>>

    @Query("SELECT * FROM clinical_trials WHERE id = :id LIMIT 1")
    fun getTrialById(id: String): Flow<ClinicalTrial?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrials(trials: List<ClinicalTrial>)

    @Query("UPDATE clinical_trials SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateBookmarkStatus(id: String, isBookmarked: Boolean)

    @Query("DELETE FROM clinical_trials")
    suspend fun clearAll()
}

@Dao
interface BlogArticleDao {
    @Query("SELECT * FROM blog_articles ORDER BY id DESC")
    fun getAllArticles(): Flow<List<BlogArticle>>

    @Query("SELECT * FROM blog_articles WHERE id = :id LIMIT 1")
    fun getArticleById(id: String): Flow<BlogArticle?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticles(articles: List<BlogArticle>)

    @Query("DELETE FROM blog_articles")
    suspend fun clearAll()
}
