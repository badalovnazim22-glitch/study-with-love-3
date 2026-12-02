package com.studywithlove.app;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.annotation.NonNull;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {StudyDayEntity.class, QuizAttemptEntity.class}, version = 2, exportSchema = false)
public abstract class StudyHistoryDatabase extends RoomDatabase {
    private static volatile StudyHistoryDatabase INSTANCE;

    private static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE IF NOT EXISTS quiz_attempts (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, subject TEXT NOT NULL, score INTEGER NOT NULL, correctAnswers INTEGER NOT NULL, bestStreak INTEGER NOT NULL, difficulty INTEGER NOT NULL, timed INTEGER NOT NULL, completedAt INTEGER NOT NULL)");
        }
    };

    public abstract StudyDayDao studyDayDao();

    public abstract QuizAttemptDao quizAttemptDao();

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
                    ).addMigrations(MIGRATION_1_2).build();
                    INSTANCE = instance;
                }
            }
        }
        return instance;
    }
}
