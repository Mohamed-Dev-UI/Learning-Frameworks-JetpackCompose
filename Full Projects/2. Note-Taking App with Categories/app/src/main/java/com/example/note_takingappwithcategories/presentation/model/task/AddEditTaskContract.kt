package com.example.note_takingappwithcategories.presentation.model.task

import com.example.note_takingappwithcategories.domain.model.Tag
import com.example.note_takingappwithcategories.domain.model.Task

sealed class AddEditTaskUiState {
    object Loading : AddEditTaskUiState()
    data class Content(
        val task: Task,
        val availableTags: List<Tag> = emptyList(),
        val selectedTagIds: Set<Long> = emptySet()
    ) : AddEditTaskUiState()
    data class Error(val message: String) : AddEditTaskUiState()
}

sealed class AddEditTaskEvent {
    data class TitleChanged(val title: String) : AddEditTaskEvent()
    data class DescriptionChanged(val description: String) : AddEditTaskEvent()
    data class TagSelected(val tagId: Long, val selected: Boolean) : AddEditTaskEvent()
    object NavigateBack : AddEditTaskEvent()
}