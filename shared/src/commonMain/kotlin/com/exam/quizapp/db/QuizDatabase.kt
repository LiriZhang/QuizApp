package com.exam.quizapp.db

import com.exam.quizapp.model.QuizResultDao

expect abstract class QuizDatabase {
    abstract fun quizResultDao(): QuizResultDao

    companion object {
        fun getDatabase(): QuizDatabase
    }
}

expect fun initQuizDatabase(): QuizDatabase
