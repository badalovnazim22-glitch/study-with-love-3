package com.studywithlove.app;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface QuizAttemptDao {
    @Insert void insert(QuizAttemptEntity attempt);
    @Query("SELECT * FROM quiz_attempts WHERE subject = :subject ORDER BY completedAt DESC LIMIT 7")
    List<QuizAttemptEntity> getRecentAttempts(String subject);
    @Query("SELECT strftime('%d.%m', completedAt / 1000, 'unixepoch', 'localtime') AS dayLabel, SUM(score) AS totalScore FROM quiz_attempts WHERE subject = :subject AND completedAt >= (CAST(strftime('%s','now','localtime','start of day','-' || (:days - 1) || ' days') AS INTEGER) * 1000) GROUP BY strftime('%Y-%m-%d', completedAt / 1000, 'unixepoch', 'localtime') ORDER BY strftime('%Y-%m-%d', completedAt / 1000, 'unixepoch', 'localtime') ASC")
    List<DailyQuizScore> getDailyTotals(String subject, int days);
    @Query("SELECT COUNT(*) FROM quiz_attempts WHERE subject = :subject")
    int countAttempts(String subject);
}
