package com.studywithlove.app;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;

/** Aggregated quiz score for one local calendar day. */
public class DailyQuizScore {
    @NonNull
    @ColumnInfo(name = "dayLabel")
    public String dayLabel = "";
    @ColumnInfo(name = "totalScore")
    public int totalScore;
}
