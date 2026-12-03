package com.example.note_takingappwithcategories.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavArgument
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.note_takingappwithcategories.presentation.feature.tag.AddEditTagScreen
import com.example.note_takingappwithcategories.presentation.feature.task.AddEditTaskScreen
import com.example.note_takingappwithcategories.presentation.feature.tag.TagsScreen
import com.example.note_takingappwithcategories.presentation.feature.task.TasksScreen

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Tasks.route,
        modifier = modifier
    ) {
        composable(Screen.Tasks.route) {
            TasksScreen(
                onNavigateToAddTask = { navController.navigate(Screen.AddTask.route) },
                onNavigateToEditTask = { taskId ->
                    navController.navigate(Screen.EditTask.passTaskId(taskId))
                },
                onNavigateToTags = { navController.navigate(Screen.Tags.route) }
            )
        }
        composable(Screen.AddTask.route) {
            AddEditTaskScreen(
                navController = navController,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(
            Screen.EditTask.route,
            arguments = listOf(
                navArgument(
                    "taskId"
                ) {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getLong("taskId") ?: 0L
            AddEditTaskScreen(
                navController = navController,
                taskId = taskId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Tags.route) {
            TagsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToAddTag = { navController.navigate(Screen.AddTag.route) },
                onNavigateToEditTag = { tagId ->
                    navController.navigate(Screen.EditTag.passTagId(tagId))
                }
            )
        }
        composable(Screen.AddTag.route) {
            AddEditTagScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(
            Screen.EditTag.route,
            arguments = listOf(
                navArgument(
                    "tagId"
                ) {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val tagId = backStackEntry.arguments?.getLong("tagId") ?: 0L
            AddEditTagScreen(
                tagId = tagId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}