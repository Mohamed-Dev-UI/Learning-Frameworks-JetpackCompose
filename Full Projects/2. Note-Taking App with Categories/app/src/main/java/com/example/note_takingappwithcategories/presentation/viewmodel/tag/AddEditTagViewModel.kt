package com.example.note_takingappwithcategories.presentation.viewmodel.tag

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.note_takingappwithcategories.domain.usecase.tag.*
import com.example.note_takingappwithcategories.presentation.model.tag.AddEditTagEvent
import com.example.note_takingappwithcategories.presentation.model.tag.AddEditTagUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditTagViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getTagsWithTasksUseCase: GetTagsWithTasksUseCase,
    private val addTagUseCase: AddTagUseCase,
    private val updateTagUseCase: UpdateTagUseCase
) : ViewModel() {
    private val initialTagId: Long? = savedStateHandle.get<Long>("tagId")
        ?.takeIf { it > 0L }

    private val _uiState = MutableStateFlow<AddEditTagUiState>(AddEditTagUiState.Loading)
    val uiState: StateFlow<AddEditTagUiState> = _uiState

    private val saveTrigger = MutableSharedFlow<Unit>()

    init {
        initialize()
        setupAutosave()
    }

    private fun initialize() {
        viewModelScope.launch {
            val tagId = initialTagId ?: addTagUseCase("", "",0xFF2196F3)
            loadTag(tagId)
        }
    }

    private suspend fun loadTag(tagId: Long) {
        getTagsWithTasksUseCase()
            .map { tagsWithTasks -> tagsWithTasks.find { it.tag.id == tagId }?.tag }
            .onStart { _uiState.value = AddEditTagUiState.Loading }
            .catch { e ->
                _uiState.value = AddEditTagUiState.Error(e.message ?: "Unknown error")
            }
            .collect { tag ->
                if (tag != null) {
                    _uiState.value = AddEditTagUiState.Content(
                        tag = tag,
                        name = tag.title,
                        color = tag.color
                    )
                } else {
                    _uiState.value = AddEditTagUiState.Error("Tag not found")
                }
            }
    }

    @OptIn(FlowPreview::class)
    private fun setupAutosave() {
        viewModelScope.launch {
            saveTrigger.debounce(1000).collect {
                val current = _uiState.value
                if (current is AddEditTagUiState.Content) {
                    val updatedTag = current.tag.copy(
                        title = current.name,
                        color = current.color
                    )
                    updateTagUseCase(updatedTag)
                }
            }
        }
    }

    fun onEvent(event: AddEditTagEvent) {
        when (event) {
            is AddEditTagEvent.NameChanged -> {
                updateContent { it.copy(name = event.name) }
                triggerSave()
            }
            is AddEditTagEvent.ColorChanged -> {
                updateContent { it.copy(color = event.color) }
                triggerSave()
            }
            AddEditTagEvent.NavigateBack -> {
                // autosave handled
            }
        }
    }

    private fun triggerSave() {
        viewModelScope.launch { saveTrigger.emit(Unit) }
    }

    private fun updateContent(block: (AddEditTagUiState.Content) -> AddEditTagUiState.Content) {
        val current = _uiState.value
        if (current is AddEditTagUiState.Content) {
            _uiState.value = block(current)
        }
    }
}