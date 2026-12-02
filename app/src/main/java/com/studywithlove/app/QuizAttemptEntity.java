package com.studywithlove.app;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/** One completed math or English quiz round. */
@Entity(tableName = "quiz_attempts")
public class QuizAttemptEntity {
    @PrimaryKey(autoGenerate = true) public long id;
    @NonNull public String subject;
    public int score;
    public int correctAnswers;
    public int bestStreak;
    public int difficulty;
    public int timed;
    public long completedAt;

    public QuizAttemptEntity(@NonNull String subject, int score, int correctAnswers, int bestStreak, int difficulty, int timed, long completedAt) {
        this.subject = subject;
        this.score = score;
        this.correctAnswers = correctAnswers;
        this.bestStreak = bestStreak;
        this.difficulty = difficulty;
        this.timed = timed;
        this.completedAt = completedAt;
    }
}
