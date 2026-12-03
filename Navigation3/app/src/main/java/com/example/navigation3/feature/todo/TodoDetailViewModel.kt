package com.example.navigation3.feature.todo

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class DemoDetailViewModel(
    private val todo: String
) : ViewModel() {
    private val _state = MutableStateFlow(TodoDetailState(todo))
    val state = _state.asStateFlow()

    init {
        Log.d("TodoDetailViewModel", "Todo detail initlaized for: $todo")
    }
    override fun onCleared() {
        super.onCleared()
        Log.d("TodoDetailViewModel", "Todo detail cleared for: $todo")
    }
}

data class TodoDetailState(
    val todo: String
)
