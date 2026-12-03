package com.example.testprojects.features.search.model

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class SearchViewModel : ViewModel() {
    private val _searchState = mutableStateOf(SearchState())
    val searchState: State<SearchState> = _searchState

    fun switchSearchButtonState() {
        _searchState.value = _searchState.value.copy(
            searchButtonOpened = !_searchState.value.searchButtonOpened
        )
    }

    fun updateSearchText(newValue: String) {
        _searchState.value = _searchState.value.copy(
            text = newValue
        )
    }

    fun updateSearchItems(newItems: List<String>): SearchViewModel {
        _searchState.value = _searchState.value.copy(
            searchItems = newItems
        )
        return this
    }

    fun searchCurrentText(): List<String> {
        return _searchState.value.searchItems.filter { it == _searchState.value.text }
    }
}