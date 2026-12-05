package com.exam.quizapp.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.exam.quizapp.model.QuizResult
import com.exam.quizapp.model.QuizResultDao
import com.exam.quizapp.platform.AppContextHolder

@Database(entities = [QuizResult::class], version = 2)
abstract class QuizDatabase : RoomDatabase() {
    abstract fun quizResultDao(): QuizResultDao

    companion object {
        @Volatile
        private var INSTANCE: QuizDatabase? = null

        fun getDatabase(context: Context = AppContextHolder.context!!): QuizDatabase {
            val current = INSTANCE
            if (current != null) return current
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

fun initQuizDatabase(context: Context): QuizDatabase {
    return QuizDatabase.getDatabase(context)
}

fun initQuizDatabase(): QuizDatabase {
    val context = AppContextHolder.context ?: throw IllegalStateException("AppContextHolder.context is not initialized")
    return initQuizDatabase(context)
}
