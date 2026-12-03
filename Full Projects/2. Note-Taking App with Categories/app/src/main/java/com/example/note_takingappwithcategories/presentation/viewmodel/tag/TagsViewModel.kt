package com.example.note_takingappwithcategories.presentation.viewmodel.tag

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.note_takingappwithcategories.domain.usecase.tag.DeleteTagUseCase
import com.example.note_takingappwithcategories.domain.usecase.tag.GetTagsWithTasksUseCase
import com.example.note_takingappwithcategories.presentation.model.tag.TagsEvent
import com.example.note_takingappwithcategories.presentation.model.tag.TagsNavigationEvent
import com.example.note_takingappwithcategories.presentation.model.tag.TagsUiState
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
class TagsViewModel @Inject constructor(
    private val getTagsWithTasksUseCase: GetTagsWithTasksUseCase,
    private val deleteTagUseCase: DeleteTagUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<TagsUiState>(TagsUiState.Loading)
    val uiState: StateFlow<TagsUiState> = _uiState

    private val _navigationEvents = MutableSharedFlow<TagsNavigationEvent>()
    val navigationEvents = _navigationEvents.asSharedFlow()

    init {
        loadTags()
    }

    fun onEvent(event: TagsEvent) {
        when (event) {
            is TagsEvent.LoadTags -> loadTags()
            is TagsEvent.DeleteTag -> deleteTag(event.tagId)
            TagsEvent.NavigateToAddTag -> navigateToAddTag()
            is TagsEvent.NavigateToEditTag -> navigateToEditTag(event.tagId)
            TagsEvent.NavigateBack -> navigateBack()
        }
    }

    private fun loadTags() {
        viewModelScope.launch {
            getTagsWithTasksUseCase()
                .onStart { _uiState.value = TagsUiState.Loading }
                .catch { e ->
                    _uiState.value = TagsUiState.Error(e.message ?: "Unknown error")
                }
                .collect { tags ->
                    _uiState.value = TagsUiState.Success(tags)
                }
        }
    }

    private fun deleteTag(tagId: Long) {
        viewModelScope.launch {
            deleteTagUseCase(tagId)
        }
    }

    private fun navigateToAddTag() {
        viewModelScope.launch { _navigationEvents.emit(TagsNavigationEvent.NavigateToAddTag) }
    }

    private fun navigateToEditTag(tagId: Long) {
        viewModelScope.launch { _navigationEvents.emit(TagsNavigationEvent.NavigateToEditTag(tagId)) }
    }

    private fun navigateBack() {
        viewModelScope.launch { _navigationEvents.emit(TagsNavigationEvent.NavigateBack) }
    }
}