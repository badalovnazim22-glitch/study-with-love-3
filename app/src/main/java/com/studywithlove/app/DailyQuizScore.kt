package com.studywithlove.app

import androidx.room.ColumnInfo

/** Aggregated quiz score for one local calendar day (Room query projection). */
class DailyQuizScore {
    @JvmField
    @ColumnInfo(name = "dayLabel")
    var dayLabel: String = ""

    @JvmField
    @ColumnInfo(name = "totalScore")
    var totalScore: Int = 0
}
