package com.studywithlove.app

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface QuizAttemptDao {
    @Insert
    fun insert(attempt: QuizAttemptEntity)

    @Query("SELECT * FROM quiz_attempts WHERE subject = :subject ORDER BY completedAt DESC LIMIT 7")
    fun getRecentAttempts(subject: String): List<QuizAttemptEntity>

    @Query("SELECT strftime('%d.%m', completedAt / 1000, 'unixepoch', 'localtime') AS dayLabel, SUM(score) AS totalScore FROM quiz_attempts WHERE subject = :subject AND completedAt >= (CAST(strftime('%s','now','localtime','start of day','-' || (:days - 1) || ' days') AS INTEGER) * 1000) GROUP BY strftime('%Y-%m-%d', completedAt / 1000, 'unixepoch', 'localtime') ORDER BY strftime('%Y-%m-%d', completedAt / 1000, 'unixepoch', 'localtime') ASC")
    fun getDailyTotals(subject: String, days: Int): List<DailyQuizScore>

    @Query("SELECT COUNT(*) FROM quiz_attempts WHERE subject = :subject")
    fun countAttempts(subject: String): Int
}
