package com.studywithlove.app

import androidx.annotation.NonNull
import androidx.room.Entity
import androidx.room.PrimaryKey

/** One calendar day on which the learner completed at least one study activity. */
@Entity(tableName = "study_days")
class StudyDayEntity(
    @JvmField
    @field:PrimaryKey
    @field:NonNull
    var date: String
)
