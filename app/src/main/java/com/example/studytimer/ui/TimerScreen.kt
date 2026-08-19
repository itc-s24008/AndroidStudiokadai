package com.example.studytimer.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun TimerScreen(
    taskId: Int,
    onBack: () -> Unit,
    onComplete: () -> Unit
) {
    var selectedMinutes by remember {
        mutableIntStateOf(25)
    }

    var remainingSeconds by remember {
        mutableIntStateOf(25 * 60)
    }

    var isRunning by remember {
        mutableStateOf(false)
    }

    var isFinished by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(isRunning) {

        while (isRunning && remainingSeconds > 0) {

            delay(1000)

            if (remainingSeconds > 0) {
                remainingSeconds--
            }

            if (remainingSeconds == 0) {
                isRunning = false
                isFinished = true
            }
        }
    }

    fun changeTime(minutes: Int) {
        selectedMinutes = minutes
        remainingSeconds = minutes * 60
        isRunning = false
        isFinished = false
    }

    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60

    val timeText = String.format(
        "%02d:%02d",
        minutes,
        seconds
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Task ID: $taskId",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "集中時間",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            RadioButton(
                selected = selectedMinutes == 1,
                onClick = {
                    changeTime(1)
                }
            )

            Text("1分")

            RadioButton(
                selected = selectedMinutes == 5,
                onClick = {
                    changeTime(5)
                }
            )

            Text("5分")

            RadioButton(
                selected = selectedMinutes == 25,
                onClick = {
                    changeTime(25)
                }
            )

            Text("25分")
        }

        Spacer(
            modifier = Modifier.height(32.dp)
        )

        Text(
            text = "残り時間",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = timeText,
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            if (!isRunning) {

                Button(
                    onClick = {
                        if (remainingSeconds > 0) {
                            isRunning = true
                            isFinished = false
                        }
                    },
                    enabled = remainingSeconds > 0 && !isFinished
                ) {
                    Text(
                        if (remainingSeconds ==
                            selectedMinutes * 60
                        ) {
                            "開始"
                        } else {
                            "再開"
                        }
                    )
                }

            } else {

                Button(
                    onClick = {
                        isRunning = false
                    }
                ) {
                    Text("一時停止")
                }
            }

            Button(
                onClick = {
                    remainingSeconds = selectedMinutes * 60
                    isRunning = false
                    isFinished = false
                }
            ) {
                Text("リセット")
            }
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        // タイマー終了時
        if (isFinished) {

            Text(
                text = "集中時間が終了しました！",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Button(
                onClick = {
                    onComplete()
                }
            ) {
                Text("学習完了")
            }
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        // タイマー中に一覧へ戻る
        Button(
            onClick = {
                onBack()
            }
        ) {
            Text("一覧に戻る")
        }
    }
}