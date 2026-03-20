package com.example.teekids.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.teekids.data.dao.QuizResultDao
import com.example.teekids.data.model.QuizResult

@Database(entities = [QuizResult::class], version = 1, exportSchema = false)
abstract class TeeKidsDatabase : RoomDatabase() {
    abstract fun quizResultDao(): QuizResultDao
}