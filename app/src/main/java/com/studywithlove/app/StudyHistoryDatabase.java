package com.studywithlove.app;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {StudyDayEntity.class}, version = 1, exportSchema = false)
public abstract class StudyHistoryDatabase extends RoomDatabase {
    private static volatile StudyHistoryDatabase INSTANCE;

    public abstract StudyDayDao studyDayDao();

    public static StudyHistoryDatabase getInstance(Context context) {
        StudyHistoryDatabase instance = INSTANCE;
        if (instance == null) {
            synchronized (StudyHistoryDatabase.class) {
                instance = INSTANCE;
                if (instance == null) {
                    instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            StudyHistoryDatabase.class,
                            "study_history.db"
                    ).build();
                    INSTANCE = instance;
                }
            }
        }
        return instance;
    }
}
