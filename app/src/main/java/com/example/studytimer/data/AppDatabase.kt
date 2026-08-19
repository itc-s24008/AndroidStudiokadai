package com.example.studytimer.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [StudyTask::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun studyTaskDao(): StudyTaskDao
}