package com.example.note_takingappwithcategories.presentation.feature.tag

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.note_takingappwithcategories.R
import com.example.note_takingappwithcategories.presentation.model.tag.AddEditTagEvent
import com.example.note_takingappwithcategories.presentation.model.tag.AddEditTagUiState
import com.example.note_takingappwithcategories.presentation.viewmodel.tag.AddEditTagViewModel

@Composable
fun AddEditTagScreen(
    tagId: Long? = null,
    viewModel: AddEditTagViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AddEditTagContent(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onNavigateBack = onNavigateBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTagContent(
    uiState: AddEditTagUiState,
    onEvent: (AddEditTagEvent) -> Unit,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (uiState) {
                            is AddEditTagUiState.Content ->
                                if (uiState.tag.id != 0L) "Edit Tag" else "Add Tag"
                            else -> ""
                        }
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(painterResource(R.drawable.outline_arrow_back_ios_new_24), contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (uiState) {
                is AddEditTagUiState.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                is AddEditTagUiState.Error -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Text(text = "Error: ${uiState.message}", color = MaterialTheme.colorScheme.error)
                        Button(onClick = onNavigateBack) {
                            Text("Go Back")
                        }
                    }
                }
                is AddEditTagUiState.Content -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            OutlinedTextField(
                                value = uiState.name,
                                onValueChange = { onEvent(AddEditTagEvent.NameChanged(it)) },
                                label = { Text("Tag Name") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            Text("Pick a color", style = MaterialTheme.typography.titleMedium)
                            val presetColors = listOf(
                                0xFFF44336, 0xFFE91E63, 0xFF9C27B0, 0xFF673AB7,
                                0xFF3F51B5, 0xFF2196F3, 0xFF03A9F4, 0xFF00BCD4,
                                0xFF009688, 0xFF4CAF50, 0xFF8BC34A, 0xFFCDDC39,
                                0xFFFFEB3B, 0xFFFFC107, 0xFFFF9800, 0xFFFF5722,
                                0xFF795548, 0xFF9E9E9E, 0xFF607D8B
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                presetColors.forEach { colorInt ->
                                    val isSelected = uiState.color == colorInt
                                    Box(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .background(
                                                color = Color(colorInt),
                                                shape = MaterialTheme.shapes.small
                                            )
                                            .border(
                                                width = if (isSelected) 4.dp else 0.dp,
                                                color = MaterialTheme.colorScheme.primary,
                                                shape = MaterialTheme.shapes.small
                                            )
                                            .clickable {
                                                onEvent(AddEditTagEvent.ColorChanged(colorInt))
                                            }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}