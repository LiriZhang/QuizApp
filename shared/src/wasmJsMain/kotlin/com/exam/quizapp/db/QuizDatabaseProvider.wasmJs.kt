package com.exam.quizapp.db

import com.exam.quizapp.model.QuizResultDao

actual object QuizDatabaseProvider {
    actual fun getQuizResultDao(): QuizResultDao? {
        return null
    }
}
