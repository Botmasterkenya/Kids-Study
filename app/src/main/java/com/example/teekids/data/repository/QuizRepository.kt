package com.example.teekids.data.repository

import com.example.teekids.data.dao.QuizResultDao
import com.example.teekids.data.model.QuizResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class QuizRepository @Inject constructor(
    private val dao: QuizResultDao
) {
    suspend fun saveResult(result: QuizResult) = dao.insert(result)

    fun getAllResults(): Flow<List<QuizResult>> = dao.getAllResults()

    fun getResultsByPlayer(name: String): Flow<List<QuizResult>> = dao.getResultsByPlayer(name)

    fun getTotalScore(name: String): Flow<Int?> = dao.getTotalScore(name)

    fun getQuizCount(name: String): Flow<Int> = dao.getQuizCount(name)

    fun getLeaderboard(): Flow<List<QuizResult>> = dao.getLeaderboard()
}