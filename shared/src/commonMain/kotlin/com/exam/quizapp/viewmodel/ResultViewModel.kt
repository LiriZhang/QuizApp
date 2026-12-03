package com.exam.quizapp.viewmodel

import androidx.lifecycle.ViewModel
import com.exam.quizapp.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ResultViewModel : ViewModel() {
    private val _allResults = MutableStateFlow<List<QuizResult>>(emptyList())
    val allResults: StateFlow<List<QuizResult>> = _allResults.asStateFlow()

    fun loadAllResults() {
        // Không dùng database cục bộ
    }

    fun saveResult(
        quizName: String,
        score: Int,
        totalQuestions: Int,
        history: List<QuestionResult>,
        timestamp: Long = 0L
    ) {
        // Không lưu vào database cục bộ, chỉ nộp lên Google Drive
    }

    fun getAllResults(): List<QuizResult> {
        return emptyList()
    }

    fun getResultById(id: Int): QuizResult? {
        return null
    }

    fun getQuestionResultsForResult(resultId: Int): List<QuestionResult> {
        return emptyList()
    }

    fun deleteResultById(id: Int) {
        // Không dùng database cục bộ
    }
}
