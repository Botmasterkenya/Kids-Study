package com.example.teekids.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_results")
data class QuizResult(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val playerName: String,
    val grade: Int,
    val subject: String,
    val topic: String,
    val score: Int,
    val total: Int,
    val percentage: Int,
    val timestamp: Long = System.currentTimeMillis()
)