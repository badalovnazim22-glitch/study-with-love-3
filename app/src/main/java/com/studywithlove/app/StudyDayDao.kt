package com.studywithlove.app

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface StudyDayDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertAll(days: List<StudyDayEntity>)

    @Query("SELECT date FROM study_days ORDER BY date DESC")
    fun getAllDates(): List<String>

    @Query("SELECT COUNT(*) FROM study_days WHERE date BETWEEN :startDate AND :endDate")
    fun countBetween(startDate: String, endDate: String): Int
}
