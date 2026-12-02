package com.studywithlove.app;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/** One calendar day on which the learner completed at least one study activity. */
@Entity(tableName = "study_days")
public class StudyDayEntity {
    @PrimaryKey
    @NonNull
    public String date;

    public StudyDayEntity(@NonNull String date) {
        this.date = date;
    }
}
