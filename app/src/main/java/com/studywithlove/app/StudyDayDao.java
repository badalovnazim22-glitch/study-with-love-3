package com.studywithlove.app;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface StudyDayDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertAll(List<StudyDayEntity> days);

    @Query("SELECT date FROM study_days ORDER BY date DESC")
    List<String> getAllDates();

    @Query("SELECT COUNT(*) FROM study_days WHERE date BETWEEN :startDate AND :endDate")
    int countBetween(String startDate, String endDate);
}
