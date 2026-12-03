package com.example.testprojects.features.textFormater

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.testprojects.features.textFormater.model.TextFormaterViewModel
import com.example.testprojects.core.ui.RadioGroup
import com.example.testprojects.core.capitalizeEachWordAfter
import java.util.Locale

@Composable
fun TextFormaterApp(viewModel: TextFormaterViewModel, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) { innerPadding ->
        Column(
            Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val formatOptions = listOf(
                "Disable",
                "UPPER CASE",
                "lower case",
                "Sentence case",
                "Capitalize Case"
            )

            Text(
                text = "Welcome to Text Formater",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 48.sp
            )
            OutlinedTextField(
                value = viewModel.uiState.text,
                onValueChange = { viewModel.changeText(it) },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.None
                ),
                visualTransformation = when (viewModel.uiState.formatOption) {
                    formatOptions[1] -> VisualTransformation {
                        val formattedText = viewModel.uiState.text.uppercase()
                        TransformedText(
                            text = AnnotatedString(formattedText),
                            offsetMapping = OffsetMapping.Identity
                        )
                    }
                    formatOptions[2] -> VisualTransformation {
                        val formattedText = viewModel.uiState.text.lowercase()
                        TransformedText(
                            text = AnnotatedString(formattedText),
                            offsetMapping = OffsetMapping.Identity
                        )
                    }
                    formatOptions[3] -> VisualTransformation {
                        val formattedText = viewModel.uiState.text.lowercase().replaceFirstChar {
                            if (it.isLowerCase()) it.titlecase(
                                Locale.ROOT
                            ) else it.toString()
                        }
                        TransformedText(
                            text = AnnotatedString(formattedText),
                            offsetMapping = OffsetMapping.Identity
                        )
                    }
                    formatOptions[4] -> VisualTransformation {
                        val formattedText = capitalizeEachWordAfter(
                            viewModel.uiState.text.lowercase(),
                            mutableListOf(" ", "_", ",", ".", "{", "}", "[", "]", "(", ")")
                        )
                        TransformedText(
                            text = AnnotatedString(formattedText),
                            offsetMapping = OffsetMapping.Identity
                        )
                    }
                    else -> VisualTransformation.None
                }
            )
            Button(
                onClick = {
                    when (viewModel.uiState.formatOption) {
                        formatOptions[1] -> viewModel.upperCaseText()
                        formatOptions[2] -> viewModel.lowerCaseText()
                        formatOptions[3] -> viewModel.sentenceCaseText()
                        formatOptions[4] -> viewModel.capitalizeCaseText()
                        else -> { }
                    }
                }
            ) {
                Text("Apply formatting to text")
            }
            RadioGroup(
                options = formatOptions,
                selectedOption = viewModel.uiState.formatOption,
                onOptionSelected = {
                    viewModel.changeFormatOption(it)
                },
                optionLabel = { it }
            )
        }
    }
}