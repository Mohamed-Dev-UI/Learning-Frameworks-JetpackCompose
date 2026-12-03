package com.example.note_takingappwithcategories.presentation.model.tag

import com.example.note_takingappwithcategories.domain.model.TagWithTasks

sealed class TagsUiState {
    object Loading : TagsUiState()
    data class Success(val tags: List<TagWithTasks>) : TagsUiState()
    data class Error(val message: String) : TagsUiState()
}

sealed class TagsEvent {
    object LoadTags : TagsEvent()
    data class DeleteTag(val tagId: Long) : TagsEvent()
    object NavigateToAddTag : TagsEvent()
    data class NavigateToEditTag(val tagId: Long) : TagsEvent()
    object NavigateBack : TagsEvent()
}

sealed class TagsNavigationEvent {
    object NavigateToAddTag : TagsNavigationEvent()
    data class NavigateToEditTag(val tagId: Long) : TagsNavigationEvent()
    object NavigateBack : TagsNavigationEvent()
}