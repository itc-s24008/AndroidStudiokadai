package com.example.studytimer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.room.Room
import com.example.studytimer.data.AppDatabase
import com.example.studytimer.ui.TaskListScreen
import com.example.studytimer.ui.TimerScreen
import com.example.studytimer.ui.theme.StudyTimerTheme
import com.example.studytimer.viewmodel.StudyViewModel
import com.example.studytimer.viewmodel.StudyViewModelFactory

class MainActivity : ComponentActivity() {

    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "study_database"
        ).build()
    }

    private val viewModel by lazy {
        StudyViewModelFactory(
            database.studyTaskDao()
        ).create(StudyViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            StudyTimerTheme {

                val navController = rememberNavController()

                val tasks by viewModel.tasks.collectAsState()

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {

                    NavHost(
                        navController = navController,
                        startDestination = Screen.TaskList.route
                    ) {

                        composable(
                            route = Screen.TaskList.route
                        ) {

                            TaskListScreen(
                                tasks = tasks,

                                onAddTask = viewModel::addTask,

                                onToggleCompleted = viewModel::toggleCompleted,

                                onDeleteTask = viewModel::deleteTask,

                                onStartTask = { task ->

                                    navController.navigate(
                                        Screen.Timer.createRoute(task.id)
                                    )
                                },

                                onDeleteCompleted = viewModel::deleteCompleted
                            )
                        }

                        composable(
                            route = Screen.Timer.route,

                            arguments = listOf(
                                navArgument("taskId") {
                                    type = NavType.IntType
                                }
                            )
                        ) { backStackEntry ->

                            val taskId =
                                backStackEntry.arguments
                                    ?.getInt("taskId")
                                    ?: 0

                            TimerScreen(

                                taskId = taskId,

                                onBack = {
                                    navController.popBackStack()
                                },

                                onComplete = {

                                    viewModel.completeTask(taskId)

                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}