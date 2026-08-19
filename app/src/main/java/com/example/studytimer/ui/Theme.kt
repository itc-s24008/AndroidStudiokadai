package com.example.studytimer.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val StudyTimerColorScheme = lightColorScheme()

@Composable
fun StudyTimerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = StudyTimerColorScheme,
        typography = Typography(),
        content = content
    )
}