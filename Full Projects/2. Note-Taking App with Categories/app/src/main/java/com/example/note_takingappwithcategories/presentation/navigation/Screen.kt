package com.example.note_takingappwithcategories.presentation.navigation

sealed class Screen(val route: String) {
    object Tasks : Screen("tasks")
    object AddTask : Screen("add_task")
    object EditTask : Screen("edit_task/{taskId}") {
        fun passTaskId(taskId: Long) = "edit_task/$taskId"
    }
    object Tags : Screen("tags")
    object AddTag : Screen("add_tag")
    object EditTag : Screen("edit_tag/{tagId}") {
        fun passTagId(tagId: Long) = "edit_tag/$tagId"
    }
}