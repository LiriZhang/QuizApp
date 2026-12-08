package com.exam.quizapp.db

import com.exam.quizapp.model.QuizResultDao

expect object QuizDatabaseProvider {
    fun getQuizResultDao(): QuizResultDao?
}
