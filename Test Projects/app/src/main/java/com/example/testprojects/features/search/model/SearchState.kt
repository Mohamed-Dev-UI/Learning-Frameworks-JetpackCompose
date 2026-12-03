package com.example.testprojects.features.search.model

import androidx.compose.ui.text.input.TextFieldValue

data class SearchState(
    val searchButtonOpened: Boolean = false,
    val text: String = "",
    val searchItems: List<String> = emptyList()
)