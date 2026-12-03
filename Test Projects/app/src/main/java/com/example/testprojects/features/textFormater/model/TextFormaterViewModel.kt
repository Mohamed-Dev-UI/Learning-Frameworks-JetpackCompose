package com.example.testprojects.features.textFormater.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.testprojects.core.capitalizeEachWordAfter
import java.util.Locale

data class TextFormater(val text: String = "", val formatOption: String = "Disable")

class TextFormaterViewModel : ViewModel() {
    var uiState by mutableStateOf(TextFormater())
        private set

    fun changeText(newText: String) {
        uiState = uiState.copy(text = newText)
    }

    fun changeFormatOption(newOption: String) {
        uiState = uiState.copy(formatOption = newOption)
    }

    fun upperCaseText() {
        uiState = uiState.copy(text = uiState.text.uppercase())
    }

    fun lowerCaseText() {
        uiState = uiState.copy(text = uiState.text.lowercase())
    }

    fun sentenceCaseText() {
        uiState = uiState.copy(text = uiState.text.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(Locale.ROOT) else it.toString()
        })
    }

    fun capitalizeCaseText() {
        uiState = uiState.copy(
            text = capitalizeEachWordAfter(
                uiState.text,
                mutableListOf(" ", ",", ".", "{", "}", "[", "]", "(", ")")
            )
        )
    }
}