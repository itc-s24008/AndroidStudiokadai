package com.example.studytimer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.studytimer.data.StudyTaskDao

class StudyViewModelFactory(
    private val dao: StudyTaskDao
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(StudyViewModel::class.java)) {
            return StudyViewModel(dao) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}