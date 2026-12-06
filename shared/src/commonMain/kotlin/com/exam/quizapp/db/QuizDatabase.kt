package com.exam.quizapp.db

import com.exam.quizapp.model.QuizResultDao

expect fun initQuizDatabase(): QuizDatabase

expect abstract class QuizDatabase {
    abstract fun quizResultDao(): QuizResultDao

    companion object {
        fun getDatabase(): QuizDatabase
    }
}
