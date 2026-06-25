package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class UserRole(val displayName: String) {
    PARTICIPANT("Participant"),
    RESEARCH_SITE("Research Site"),
    SPONSOR_CRO("Sponsor / CRO"),
    RESEARCH_DOCTOR("Research Doctor")
}

@Entity(tableName = "clinical_trials")
data class ClinicalTrial(
    @PrimaryKey val id: String,
    val title: String,
    val phase: String,
    val description: String,
    val eligibility: String,
    val siteInfo: String,
    val location: String,
    val status: String, // e.g. "RECRUITING", "ACTIVE, NOT RECRUITING"
    val isBookmarked: Boolean = false
)

@Entity(tableName = "blog_articles")
data class BlogArticle(
    @PrimaryKey val id: String,
    val title: String,
    val content: String,
    val date: String,
    val author: String,
    val readingTime: String
)

data class ContactSubmission(
    val name: String,
    val email: String,
    val role: String,
    val message: String
)
