package com.example.note_takingappwithcategories.presentation.viewmodel.task

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.note_takingappwithcategories.domain.model.Tag
import com.example.note_takingappwithcategories.domain.model.Task
import com.example.note_takingappwithcategories.domain.usecase.tag.GetTagsWithTasksUseCase
import com.example.note_takingappwithcategories.domain.usecase.task.AddTaskUseCase
import com.example.note_takingappwithcategories.domain.usecase.task.GetTaskWithTagsUseCase
import com.example.note_takingappwithcategories.domain.usecase.task.UpdateTaskDetailsUseCase
import com.example.note_takingappwithcategories.domain.usecase.task.UpdateTaskTagsUseCase
import com.example.note_takingappwithcategories.presentation.model.task.AddEditTaskEvent
import com.example.note_takingappwithcategories.presentation.model.task.AddEditTaskUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditTaskViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getTaskWithTagsUseCase: GetTaskWithTagsUseCase,
    private val getTagsWithTasksUseCase: GetTagsWithTasksUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val updateTaskDetailsUseCase: UpdateTaskDetailsUseCase,
    private val updateTaskTagsUseCase: UpdateTaskTagsUseCase
) : ViewModel() {
    private val initialTaskId: Long? = savedStateHandle.get<Long>("taskId")

    // Current task being edited (mutable)
    private val _currentTask = MutableStateFlow<Task?>(null)

    // Available tags (observable from database)
    private val _availableTags = MutableStateFlow<List<Tag>>(emptyList())

    // Currently selected tag IDs (user choice)
    private val _selectedTagIds = MutableStateFlow<Set<Long>>(emptySet())

    // Combined UI state
    val uiState: StateFlow<AddEditTaskUiState> = combine(
        _currentTask,
        _availableTags,
        _selectedTagIds
    ) { task, tags, selectedIds ->
        if (task != null) {
            AddEditTaskUiState.Content(
                task = task,
                availableTags = tags,
                selectedTagIds = selectedIds
            )
        } else {
            AddEditTaskUiState.Loading
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AddEditTaskUiState.Loading
    )

    private val saveTrigger = MutableSharedFlow<Unit>()

    init {
        initialize()
        observeTags()
        setupAutosave()
    }

    private fun initialize() {
        viewModelScope.launch {
            val taskId = initialTaskId ?: addTaskUseCase("", "", emptySet())
            val taskWithTags = getTaskWithTagsUseCase(taskId)
            if (taskWithTags != null) {
                _currentTask.value = taskWithTags.task
                _selectedTagIds.value = taskWithTags.tags.map { it.id }.toSet()
            } else {
                // Timber.e("Task not found for id: $taskId")
                // Optionally set an error state
                Log.d("Task error", "Task not found for id: $taskId")
            }
        }
    }

    private fun observeTags() {
        viewModelScope.launch {
            getTagsWithTasksUseCase().collect { tagsWithTasks ->
                _availableTags.value = tagsWithTasks.map { it.tag }
            }
        }
    }

    @OptIn(FlowPreview::class)
    private fun setupAutosave() {
        viewModelScope.launch {
            saveTrigger.debounce(1000).collect {
                val task = _currentTask.value ?: return@collect
                val selectedIds = _selectedTagIds.value
                updateTaskDetailsUseCase(task)
                updateTaskTagsUseCase(task.id, selectedIds)
            }
        }
    }

    fun onEvent(event: AddEditTaskEvent) {
        when (event) {
            is AddEditTaskEvent.TitleChanged -> {
                _currentTask.update { it?.copy(title = event.title) }
                triggerSave()
            }
            is AddEditTaskEvent.DescriptionChanged -> {
                _currentTask.update { it?.copy(description = event.description) }
                triggerSave()
            }
            is AddEditTaskEvent.TagSelected -> {
                _selectedTagIds.update { ids ->
                    if (event.selected) ids + event.tagId else ids - event.tagId
                }
                triggerSave()
            }
            AddEditTaskEvent.NavigateBack -> {
                // Autosave already handled; just navigate
            }
        }
    }

    private fun triggerSave() {
        viewModelScope.launch { saveTrigger.emit(Unit) }
    }
}