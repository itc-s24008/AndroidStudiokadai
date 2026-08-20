package com.example.studytimer.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.studytimer.data.StudyTask

@Composable
fun TaskListScreen(
    tasks: List<StudyTask>,
    onAddTask: (String) -> Unit,
    onToggleCompleted: (StudyTask) -> Unit,
    onDeleteTask: (StudyTask) -> Unit,
    onStartTask: (StudyTask) -> Unit,
    onDeleteCompleted: () -> Unit
) {
    var text by remember {
        mutableStateOf("")
    }

    var showError by remember {
        mutableStateOf(false)
    }

    // 1件削除用
    var taskToDelete by remember {
        mutableStateOf<StudyTask?>(null)
    }

    // 完了済み一括削除用
    var showDeleteCompletedDialog by remember {
        mutableStateOf(false)
    }

    // 完了済みタスクの表示切り替え
    var showCompleted by remember {
        mutableStateOf(false)
    }

    // 完了件数
    val completedCount = tasks.count {
        it.isCompleted
    }

    // 表示するタスク
    val displayedTasks = if (showCompleted) {
        tasks
    } else {
        tasks.filter {
            !it.isCompleted
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .navigationBarsPadding()
    ) {

        Text(
            text = "集中学習タイマー",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        // 学習内容入力
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = text,
                onValueChange = {
                    text = it
                    showError = false
                },
                modifier = Modifier.weight(1f),
                label = {
                    Text("学習内容を入力")
                },
                singleLine = true,
                isError = showError
            )

            Spacer(
                modifier = Modifier.padding(4.dp)
            )

            Button(
                onClick = {
                    if (text.isBlank()) {
                        showError = true
                    } else {
                        onAddTask(text.trim())
                        text = ""
                        showError = false
                    }
                }
            ) {
                Text("追加")
            }
        }

        // 入力エラー
        if (showError) {
            Text(
                text = "学習内容を入力してください",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(
                    start = 4.dp,
                    top = 4.dp
                )
            )
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        // 完了済みタスクの表示切り替え
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = showCompleted,
                onCheckedChange = {
                    showCompleted = it
                }
            )

            Text(
                text = "完了したタスクを表示しますか"
            )
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        // タスク一覧
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(
                items = displayedTasks,
                key = { it.id }
            ) { task ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        // 完了チェック
                        Checkbox(
                            checked = task.isCompleted,
                            onCheckedChange = {
                                onToggleCompleted(task)
                            }
                        )

                        // 学習内容
                        Text(
                            text = task.title,
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 4.dp),
                            style = MaterialTheme.typography.bodyLarge,
                            textDecoration =
                                if (task.isCompleted) {
                                    TextDecoration.LineThrough
                                } else {
                                    TextDecoration.None
                                },
                            color =
                                if (task.isCompleted) {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                }
                        )

                        // 開始
                        Button(
                            onClick = {
                                onStartTask(task)
                            }
                        ) {
                            Text("開始")
                        }

                        Spacer(
                            modifier = Modifier.padding(2.dp)
                        )

                        // 削除
                        OutlinedButton(
                            onClick = {
                                taskToDelete = task
                            }
                        ) {
                            Text("削除")
                        }
                    }
                }
            }
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        // 件数表示
        Text(
            text = "完了：${completedCount}件 / 全体：${tasks.size}件",
            style = MaterialTheme.typography.bodyLarge
        )

        // 全件完了メッセージ
        if (
            tasks.isNotEmpty() &&
            completedCount == tasks.size
        ) {
            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "すべての学習が完了しました！",
                style = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        // 完了済み一括削除
        if (completedCount > 0) {

            OutlinedButton(
                onClick = {
                    showDeleteCompletedDialog = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("完了済みを削除")
            }
        }

        // 1件削除確認ダイアログ
        if (taskToDelete != null) {

            AlertDialog(
                onDismissRequest = {
                    taskToDelete = null
                },

                title = {
                    Text("学習項目を削除")
                },

                text = {
                    Text(
                        "「${taskToDelete!!.title}」を削除しますか？"
                    )
                },

                confirmButton = {

                    Button(
                        onClick = {

                            taskToDelete?.let { task ->
                                onDeleteTask(task)
                            }

                            taskToDelete = null
                        }
                    ) {
                        Text("削除")
                    }
                },

                dismissButton = {

                    OutlinedButton(
                        onClick = {
                            taskToDelete = null
                        }
                    ) {
                        Text("キャンセル")
                    }
                }
            )
        }

        // 完了済み一括削除確認ダイアログ
        if (showDeleteCompletedDialog) {

            AlertDialog(
                onDismissRequest = {
                    showDeleteCompletedDialog = false
                },

                title = {
                    Text("完了済みを削除")
                },

                text = {
                    Text(
                        "完了済みの学習項目をすべて削除しますか？"
                    )
                },

                confirmButton = {

                    Button(
                        onClick = {
                            onDeleteCompleted()
                            showDeleteCompletedDialog = false
                        }
                    ) {
                        Text("削除")
                    }
                },

                dismissButton = {

                    OutlinedButton(
                        onClick = {
                            showDeleteCompletedDialog = false
                        }
                    ) {
                        Text("キャンセル")
                    }
                }
            )
        }
    }
}