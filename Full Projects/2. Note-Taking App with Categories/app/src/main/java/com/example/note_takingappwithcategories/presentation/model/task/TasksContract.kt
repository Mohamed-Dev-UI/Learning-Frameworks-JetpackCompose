package com.example.note_takingappwithcategories.presentation.model.task

import com.example.note_takingappwithcategories.domain.model.TaskWithTags

sealed class TasksUiState {
    object Loading : TasksUiState()
    data class Success(val tasks: List<TaskWithTags>) : TasksUiState()
    data class Error(val message: String) : TasksUiState()
}

sealed class TasksEvent {
    object LoadTasks : TasksEvent()
    data class DeleteTask(val taskId: Long) : TasksEvent()
    data class ToggleTaskCompletion(val taskId: Long) : TasksEvent()
    object NavigateToAddTask : TasksEvent()
    data class NavigateToEditTask(val taskId: Long) : TasksEvent()
    object NavigateToTags : TasksEvent()
}

sealed class TasksNavigationEvent {
    object NavigateToAddTask : TasksNavigationEvent()
    data class NavigateToEditTask(val taskId: Long) : TasksNavigationEvent()
    object NavigateToTags : TasksNavigationEvent()
}