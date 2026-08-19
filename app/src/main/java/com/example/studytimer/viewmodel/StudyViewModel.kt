package com.example.studytimer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studytimer.data.StudyTask
import com.example.studytimer.data.StudyTaskDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudyViewModel(
    private val dao: StudyTaskDao
) : ViewModel() {

    val tasks = dao.getAll()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addTask(title: String) {
        viewModelScope.launch {
            dao.insert(
                StudyTask(
                    title = title
                )
            )
        }
    }

    fun toggleCompleted(task: StudyTask) {
        viewModelScope.launch {
            dao.update(
                task.copy(
                    isCompleted = !task.isCompleted
                )
            )
        }
    }

    fun deleteTask(task: StudyTask) {
        viewModelScope.launch {
            dao.delete(task)
        }
    }

    fun deleteCompleted() {
        viewModelScope.launch {
            dao.deleteCompleted()
        }
    }

    fun completeTask(taskId: Int) {
        viewModelScope.launch {
            dao.completeTask(taskId)
        }
    }
}