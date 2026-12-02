package com.studywithlove.app;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface QuizAttemptDao {
    @Insert void insert(QuizAttemptEntity attempt);
    @Query("SELECT * FROM quiz_attempts WHERE subject = :subject ORDER BY completedAt DESC LIMIT 69")
    List<QuizAttemptEntity> getRecentAttempts(String subject);
    @Query("SELECT COUNT(*) FROM quiz_attempts WHERE subject = :subject")
    int countAttempts(String subject);
}
