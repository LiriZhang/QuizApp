package com.exam.quizapp.model

import kotlinx.browser.window
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json




actual object LocalResultRepository {
    private const val STORAGE_KEY = "quiz_local_results_v1"

    actual suspend fun getAllResults(): List<QuizResult> {
        return try {
            val jsonStr = window.localStorage.getItem(STORAGE_KEY)
            if (jsonStr.isNullOrBlank()) emptyList()
            else Json.decodeFromString<List<QuizResult>>(jsonStr)
        } catch (e: Exception) {
            emptyList()
        }
    }

    actual suspend fun insertResult(result: QuizResult) {
        try {
            val current = getAllResults().toMutableList()
            val newId = (current.maxOfOrNull { it.id } ?: 0) + 1
            val resultWithId = result.copy(id = newId)
            current.add(0, resultWithId)
            window.localStorage.setItem(STORAGE_KEY, Json.encodeToString(current))
        } catch (e: Exception) {
            println("Lỗi lưu kết quả trên web: ${e.message}")
        }
    }

    actual suspend fun deleteResultById(id: Int) {
        try {
            val current = getAllResults().filter { it.id != id }
            window.localStorage.setItem(STORAGE_KEY, Json.encodeToString(current))
        } catch (e: Exception) {
            println("Lỗi xóa kết quả trên web: ${e.message}")
        }
    }

    actual suspend fun getResultById(id: Int): QuizResult? {
        return getAllResults().firstOrNull { it.id == id }
    }
}
