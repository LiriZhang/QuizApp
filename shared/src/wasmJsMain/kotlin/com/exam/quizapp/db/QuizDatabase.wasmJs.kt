package com.exam.quizapp.db

import com.exam.quizapp.model.QuizResultDao

actual abstract class QuizDatabase {
    actual abstract fun quizResultDao(): QuizResultDao

    actual companion object {
        actual fun getDatabase(): QuizDatabase {
            throw UnsupportedOperationException("Database not supported on Web")
        }
    }
}

actual fun initQuizDatabase(): QuizDatabase {
    throw UnsupportedOperationException("Database not supported on Web")
}
