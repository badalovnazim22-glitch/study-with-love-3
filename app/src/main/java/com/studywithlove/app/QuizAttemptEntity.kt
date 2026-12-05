package com.studywithlove.app

import androidx.annotation.NonNull
import androidx.room.Entity
import androidx.room.PrimaryKey

/** One completed math or English quiz round. */
@Entity(tableName = "quiz_attempts")
class QuizAttemptEntity(
    @JvmField
    @field:NonNull
    var subject: String,
    @JvmField
    var score: Int,
    @JvmField
    var correctAnswers: Int,
    @JvmField
    var bestStreak: Int,
    @JvmField
    var difficulty: Int,
    @JvmField
    var timed: Int,
    @JvmField
    var completedAt: Long
) {
    @JvmField
    @field:PrimaryKey(autoGenerate = true)
    var id: Long = 0L
}
