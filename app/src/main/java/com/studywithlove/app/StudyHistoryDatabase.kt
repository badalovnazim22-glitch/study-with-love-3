package com.studywithlove.app

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [StudyDayEntity::class, QuizAttemptEntity::class],
    version = 2,
    exportSchema = false
)
abstract class StudyHistoryDatabase : RoomDatabase() {

    abstract fun studyDayDao(): StudyDayDao

    abstract fun quizAttemptDao(): QuizAttemptDao

    companion object {
        @Volatile
        private var INSTANCE: StudyHistoryDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    "CREATE TABLE IF NOT EXISTS quiz_attempts (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, subject TEXT NOT NULL, score INTEGER NOT NULL, correctAnswers INTEGER NOT NULL, bestStreak INTEGER NOT NULL, difficulty INTEGER NOT NULL, timed INTEGER NOT NULL, completedAt INTEGER NOT NULL)"
                )
            }
        }

        @JvmStatic
        fun getInstance(context: Context): StudyHistoryDatabase {
            return INSTANCE ?: synchronized(StudyHistoryDatabase::class.java) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    StudyHistoryDatabase::class.java,
                    "study_history.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
