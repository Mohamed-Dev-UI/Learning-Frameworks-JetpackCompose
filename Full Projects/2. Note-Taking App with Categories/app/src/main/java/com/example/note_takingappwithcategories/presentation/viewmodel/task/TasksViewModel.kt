package com.example.note_takingappwithcategories.presentation.viewmodel.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.note_takingappwithcategories.domain.usecase.task.*
import com.example.note_takingappwithcategories.presentation.model.task.TasksEvent
import com.example.note_takingappwithcategories.presentation.model.task.TasksNavigationEvent
import com.example.note_takingappwithcategories.presentation.model.task.TasksUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TasksViewModel @Inject constructor(
    private val getTasksWithTagsUseCase: GetTasksWithTagsUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val toggleTaskCompletionUseCase: ToggleTaskCompletionUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<TasksUiState>(TasksUiState.Loading)
    val uiState: StateFlow<TasksUiState> = _uiState

    private val _navigationEvents = MutableSharedFlow<TasksNavigationEvent>()
    val navigationEvents = _navigationEvents.asSharedFlow()

    init {
        loadTasks()
    }

    fun onEvent(event: TasksEvent) {
        when (event) {
            is TasksEvent.LoadTasks -> loadTasks()
            is TasksEvent.DeleteTask -> deleteTask(event.taskId)
            is TasksEvent.ToggleTaskCompletion -> toggleTaskCompletion(event.taskId)
            is TasksEvent.NavigateToAddTask -> navigateToAddTask()
            is TasksEvent.NavigateToEditTask -> navigateToEditTask(event.taskId)
            is TasksEvent.NavigateToTags -> navigateToTags()
        }
    }

    private fun loadTasks() {
        viewModelScope.launch {
            getTasksWithTagsUseCase()
                .onStart { _uiState.value = TasksUiState.Loading }
                .catch { e ->
                    _uiState.value = TasksUiState.Error(e.message ?: "Unknown error")
                }
                .collect { tasks ->
                    _uiState.value = TasksUiState.Success(tasks)
                }
        }
    }

    private fun deleteTask(taskId: Long) {
        viewModelScope.launch {
            deleteTaskUseCase(taskId)
        }
    }

    private fun toggleTaskCompletion(taskId: Long) {
        viewModelScope.launch {
            toggleTaskCompletionUseCase(taskId)
        }
    }

    private fun navigateToAddTask() {
        viewModelScope.launch {
            _navigationEvents.emit(TasksNavigationEvent.NavigateToAddTask)
        }
    }

    private fun navigateToEditTask(taskId: Long) {
        viewModelScope.launch {
            _navigationEvents.emit(TasksNavigationEvent.NavigateToEditTask(taskId))
        }
    }

    private fun navigateToTags() {
        viewModelScope.launch {
            _navigationEvents.emit(TasksNavigationEvent.NavigateToTags)
        }
    }
}