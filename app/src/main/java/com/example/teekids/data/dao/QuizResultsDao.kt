package com.example.teekids.data.dao

import androidx.room.*
import com.example.teekids.data.model.QuizResult
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizResultDao {

    @Insert
    suspend fun insert(result: QuizResult)

    @Query("SELECT * FROM quiz_results ORDER BY timestamp DESC")
    fun getAllResults(): Flow<List<QuizResult>>

    @Query("SELECT * FROM quiz_results WHERE playerName = :name ORDER BY timestamp DESC")
    fun getResultsByPlayer(name: String): Flow<List<QuizResult>>

    @Query("SELECT SUM(score) FROM quiz_results WHERE playerName = :name")
    fun getTotalScore(name: String): Flow<Int?>

    @Query("SELECT COUNT(*) FROM quiz_results WHERE playerName = :name")
    fun getQuizCount(name: String): Flow<Int>

    @Query("SELECT * FROM quiz_results ORDER BY score DESC")
    fun getLeaderboard(): Flow<List<QuizResult>>
}