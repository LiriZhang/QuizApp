@file:OptIn(ExperimentalForeignApi::class)

package com.exam.quizapp.db

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.exam.quizapp.model.QuizResult
import com.exam.quizapp.model.QuizResultDao
import kotlinx.coroutines.Dispatchers
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSHomeDirectory
import kotlin.concurrent.Volatile

@Database(entities = [QuizResult::class], version = 2)
@ConstructedBy(QuizDatabaseConstructor::class)
actual abstract class QuizDatabase : RoomDatabase() {
    actual abstract fun quizResultDao(): QuizResultDao

    companion object {
        @Volatile
        private var INSTANCE: QuizDatabase? = null

        fun setInstance(database: QuizDatabase) {
            INSTANCE = database
        }

        fun getDatabase(): QuizDatabase {
            val current = INSTANCE
            if (current != null) return current
            val docPath = NSHomeDirectory() + "/Documents"
            val dbFilePath = "$docPath/quiz_database.db"
            val db = Room.databaseBuilder<QuizDatabase>(
                name = dbFilePath,
                factory = { QuizDatabaseConstructor.initialize() }
            )
                .fallbackToDestructiveMigration(dropAllTables = true)
                .setDriver(BundledSQLiteDriver())
                .setQueryCoroutineContext(Dispatchers.Default)
                .build()
            INSTANCE = db
            return db
        }
    }
}
