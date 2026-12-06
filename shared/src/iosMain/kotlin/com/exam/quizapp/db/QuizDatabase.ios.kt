@file:OptIn(ExperimentalForeignApi::class)

package com.exam.quizapp.db

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.exam.quizapp.model.QuizResult
import com.exam.quizapp.model.QuizResultDao
import com.exam.quizapp.platform.setupIosMediaCache
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSHomeDirectory
import kotlin.concurrent.Volatile

@Database(entities = [QuizResult::class], version = 2)
actual abstract class QuizDatabase : RoomDatabase() {
    actual abstract override fun quizResultDao(): QuizResultDao

    actual companion object {
        @Volatile
        private var INSTANCE: QuizDatabase? = null

        fun setInstance(database: QuizDatabase) {
            INSTANCE = database
        }

        actual fun getDatabase(): QuizDatabase {
            val current = INSTANCE
            if (current != null) return current
            val docPath = NSHomeDirectory() + "/Documents"
            val dbFilePath = "$docPath/quiz_database.db"
            val db = Room.databaseBuilder<QuizDatabase>(
                name = dbFilePath,
                factory = { QuizDatabase_Impl() }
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

fun getDatabaseBuilder(): RoomDatabase.Builder<QuizDatabase> {
    val docPath = NSHomeDirectory() + "/Documents"
    val dbFilePath = "$docPath/quiz_database.db"
    return Room.databaseBuilder<QuizDatabase>(
        name = dbFilePath,
        factory = { QuizDatabase_Impl() }
    )
        .fallbackToDestructiveMigration(dropAllTables = true)
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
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
                factory = { QuizDatabase_Impl() }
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
