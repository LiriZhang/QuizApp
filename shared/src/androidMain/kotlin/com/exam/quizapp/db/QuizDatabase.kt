package com.exam.quizapp.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.exam.quizapp.model.QuizResult
import com.exam.quizapp.model.QuizResultDao
import com.exam.quizapp.platform.AppContextHolder

@Database(entities = [QuizResult::class], version = 2, exportSchema = false)
actual abstract class QuizDatabase : RoomDatabase() {
    actual abstract fun quizResultDao(): QuizResultDao

    actual companion object {
        @Volatile
        private var INSTANCE: QuizDatabase? = null

        fun setInstance(database: QuizDatabase) {
            INSTANCE = database
        }

        actual fun getDatabase(): QuizDatabase {
            val current = INSTANCE
            if (current != null) return current
            val context = AppContextHolder.context ?: throw IllegalStateException("AppContextHolder.context is not initialized")
            val dbFile = context.applicationContext.getDatabasePath("quiz_database")
            val newDb = Room.databaseBuilder(
                context.applicationContext,
                QuizDatabase::class.java,
                dbFile.absolutePath
            ).build()
            INSTANCE = newDb
            return newDb
        }
    }
}

actual fun initQuizDatabase(): QuizDatabase {
    return QuizDatabase.getDatabase()
}
