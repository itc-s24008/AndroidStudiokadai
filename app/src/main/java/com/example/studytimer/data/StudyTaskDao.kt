package com.example.studytimer.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyTaskDao {

    @Insert
    suspend fun insert(task: StudyTask)

    @Update
    suspend fun update(task: StudyTask)

    @Delete
    suspend fun delete(task: StudyTask)

    @Query("SELECT * FROM StudyTask ORDER BY id DESC")
    fun getAll(): Flow<List<StudyTask>>

    @Query("DELETE FROM StudyTask WHERE isCompleted = 1")
    suspend fun deleteCompleted()

    @Query("UPDATE StudyTask SET isCompleted = 1 WHERE id = :taskId")
    suspend fun completeTask(taskId: Int)
}