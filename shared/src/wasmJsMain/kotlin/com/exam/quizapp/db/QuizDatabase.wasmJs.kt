package com.exam.quizapp.db

import com.exam.quizapp.model.QuizResultDao

actual class QuizDatabase {
    actual fun quizResultDao(): QuizResultDao {
        throw UnsupportedOperationException("Database not supported on Web")
    }
}
