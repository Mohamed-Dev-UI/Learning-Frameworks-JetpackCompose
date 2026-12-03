package com.example.note_takingappwithcategories.presentation.model.tag

import com.example.note_takingappwithcategories.domain.model.Tag

sealed class AddEditTagUiState {
    object Loading : AddEditTagUiState()
    data class Content(
        val tag: Tag,
        val name: String = tag.title,
        val color: Long = tag.color
    ) : AddEditTagUiState()
    data class Error(val message: String) : AddEditTagUiState()
}

sealed class AddEditTagEvent {
    data class NameChanged(val name: String) : AddEditTagEvent()
    data class ColorChanged(val color: Long) : AddEditTagEvent()
    object NavigateBack : AddEditTagEvent()
}