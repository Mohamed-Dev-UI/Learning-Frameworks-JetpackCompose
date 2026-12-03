package com.example.flowbasics

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlin.concurrent.timer

class MainViewModel : ViewModel() {
    val countDownTimer = flow<Int> {
        val initialNumber = 10
        var currentNumber = initialNumber
        emit(currentNumber)
        while (currentNumber > 0) {
            delay(1000)
            currentNumber--
            emit(currentNumber)
        }
    }

    init {
        collectFlow()
    }

    private fun collectFlow() {
        viewModelScope.launch {
            countDownTimer
                .filter { time ->
                    time % 2 == 0
                }
                .map { time ->
                    time * time
                }
                .onEach { time ->
                    Log.d("Time", "$time")
                }
                .collect { time ->
                    Log.d("Time", "The Current time is: $time")
                }
        }
    }
}