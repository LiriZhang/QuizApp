package com.exam.quizapp.model

actual object LocalResultRepository {
    actual suspend fun getAllResults(): List<QuizResult> {
        return emptyList()
    }

    actual suspend fun insertResult(result: QuizResult) {
        // Không sử dụng lưu bài tập local trên WebApp
    }

    actual suspend fun deleteResultById(id: Int) {
        // Không sử dụng lưu bài tập local trên WebApp
    }

    actual suspend fun getResultById(id: Int): QuizResult? {
        return null
    }
}
