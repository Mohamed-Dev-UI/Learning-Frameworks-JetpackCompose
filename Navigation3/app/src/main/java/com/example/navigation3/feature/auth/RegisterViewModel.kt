package com.example.navigation3.feature.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class RegisterViewModel : ViewModel() {
    private val _counter = MutableStateFlow(0)
    val counter = _counter.asStateFlow()

    init {
        Log.d("RegisterViewModel", "RegisterViewModel: init")
    }

    override fun onCleared() {
        super.onCleared()
        Log.d("RegisterViewModel", "RegisterViewModel: cleared")
    }
    
    fun bump() {
        _counter.value++
    }
}