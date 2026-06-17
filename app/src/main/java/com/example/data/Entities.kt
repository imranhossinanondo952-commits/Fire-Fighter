package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val email: String, // Gmail address used for login
    val name: String,
    val designation: String, // Officer / Leader / Fire Fighter
    val pinNumber: String,
    val mobileNumber: String,
    val passwordHash: String,
    val avatarIndex: Int = 0, // Profile picture avatar index
    val selectedLanguage: String = "bn" // bn / en
)

@Entity(tableName = "fire_stations")
data class FireStation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nameBn: String,
    val nameEn: String,
    val phone: String,
    val divisionBn: String,
    val divisionEn: String
)

@Entity(tableName = "quiz_progress")
data class QuizProgress(
    @PrimaryKey val key: String, // Composite or single key: "email_moduleId"
    val email: String,
    val moduleId: Int,
    val score: Int,
    val maxScore: Int,
    val isCompleted: Boolean = false,
    val lastUpdated: Long = System.currentTimeMillis()
)

@Entity(tableName = "competitors")
data class Competitor(
    @PrimaryKey val id: Int,
    val name: String,
    val designation: String,
    val team: String,
    val score: Int,
    val avatarIndex: Int
)
