package com.example.studytimer.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class StudyTask(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,

    val isCompleted: Boolean = false
)