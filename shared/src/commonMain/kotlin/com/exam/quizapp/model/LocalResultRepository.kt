package com.exam.quizapp.model

expect object LocalResultRepository {
    suspend fun getAllResults(): List<QuizResult>
    suspend fun insertResult(result: QuizResult)
    suspend fun deleteResultById(id: Int)
    suspend fun getResultById(id: Int): QuizResult?
}
