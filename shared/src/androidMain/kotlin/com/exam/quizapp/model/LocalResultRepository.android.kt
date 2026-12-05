package com.exam.quizapp.model

import com.exam.quizapp.db.QuizDatabase

actual object LocalResultRepository {
    private val dao by lazy { QuizDatabase.getDatabase().quizResultDao() }

    actual suspend fun getAllResults(): List<QuizResult> {
        return try {
            dao.getAllResults()
        } catch (e: Exception) {
            emptyList()
        }
    }

    actual suspend fun insertResult(result: QuizResult) {
        try {
            dao.insert(result)
        } catch (e: Exception) {
            println("Lỗi lưu kết quả: ${e.message}")
        }
    }

    actual suspend fun deleteResultById(id: Int) {
        try {
            dao.deleteResultById(id)
        } catch (e: Exception) {
            println("Lỗi xóa kết quả: ${e.message}")
        }
    }

    actual suspend fun getResultById(id: Int): QuizResult? {
        return try {
            dao.getResultById(id)
        } catch (e: Exception) {
            null
        }
    }
}
