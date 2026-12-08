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
import com.exam.quizapp.platform.setupIosMediaCache
import kotlinx.coroutines.Dispatchers
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSHomeDirectory
import kotlin.concurrent.Volatile

@Database(entities = [QuizResult::class], version = 2, exportSchema = false)
@ConstructedBy(QuizDatabaseConstructor::class)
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
            return initQuizDatabase()
        }
    }
}

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object QuizDatabaseConstructor : RoomDatabaseConstructor<QuizDatabase>

fun getDatabaseBuilder(): RoomDatabase.Builder<QuizDatabase> {
    val docPath = NSHomeDirectory() + "/Documents"
    val dbFilePath = "$docPath/quiz_database.db"
    return Room.databaseBuilder<QuizDatabase>(
        name = dbFilePath,
        factory = { QuizDatabaseConstructor.initialize() }
    )
        .fallbackToDestructiveMigration(dropAllTables = true)
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.Default)
}

actual fun initQuizDatabase(): QuizDatabase {
    try {
        setupIosMediaCache()
    } catch (_: Throwable) {}

    return try {
        val builder = getDatabaseBuilder()
        val db = builder.build()
        QuizDatabase.setInstance(db)
        db
    } catch (e: Throwable) {
        println("Lỗi khởi tạo QuizDatabase trên iOS: ${e.message}")
        try {
            val fallbackDb = Room.inMemoryDatabaseBuilder<QuizDatabase>(
                factory = { QuizDatabaseConstructor.initialize() }
            )
                .setDriver(BundledSQLiteDriver())
                .setQueryCoroutineContext(Dispatchers.Default)
                .build()
            QuizDatabase.setInstance(fallbackDb)
            fallbackDb
        } catch (e2: Throwable) {
            println("Lỗi tạo fallback DB: ${e2.message}")
            throw e
        }
    }
}
