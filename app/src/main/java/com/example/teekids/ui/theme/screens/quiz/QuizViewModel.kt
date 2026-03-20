package com.example.teekids.ui.screens.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.teekids.data.model.QuizResult
import com.example.teekids.data.repository.QuizRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repository: QuizRepository
) : ViewModel() {

    fun saveResult(
        playerName: String,
        grade: Int,
        subject: String,
        topic: String,
        score: Int,
        total: Int
    ) {
        viewModelScope.launch {
            repository.saveResult(
                QuizResult(
                    playerName = playerName,
                    grade = grade,
                    subject = subject,
                    topic = topic,
                    score = score,
                    total = total,
                    percentage = if (total > 0) (score * 100) / total else 0
                )
            )
        }
    }
}