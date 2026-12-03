package com.example.note_takingappwithcategories.presentation.feature.task

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.note_takingappwithcategories.R
import com.example.note_takingappwithcategories.presentation.model.task.AddEditTaskEvent
import com.example.note_takingappwithcategories.presentation.model.task.AddEditTaskUiState
import com.example.note_takingappwithcategories.presentation.viewmodel.task.AddEditTaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskScreen(
    navController: NavHostController,
    taskId: Long? = null,
    onNavigateBack: () -> Unit
) {
    // Get the current back stack entry to associate the ViewModel with it
    val backStackEntry = navController.currentBackStackEntry ?: return
    val viewModel: AddEditTaskViewModel = hiltViewModel(backStackEntry)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AddEditTaskContent(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onNavigateBack = onNavigateBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskContent(
    uiState: AddEditTaskUiState,
    onEvent: (AddEditTaskEvent) -> Unit,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (uiState) {
                            is AddEditTaskUiState.Content ->
                                if (uiState.task.id != 0L) "Edit Task" else "Add Task"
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
                is AddEditTaskUiState.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                is AddEditTaskUiState.Error -> {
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
                is AddEditTaskUiState.Content -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            OutlinedTextField(
                                value = uiState.task.title,
                                onValueChange = { onEvent(AddEditTaskEvent.TitleChanged(it)) },
                                label = { Text("Title") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            OutlinedTextField(
                                value = uiState.task.description,
                                onValueChange = { onEvent(AddEditTaskEvent.DescriptionChanged(it)) },
                                label = { Text("Description") },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        item {
                            Text("Tags", style = MaterialTheme.typography.titleMedium)
                        }
                        items(uiState.availableTags, key = { it.id }) { tag ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(16.dp)
                                            .background(Color(tag.color))
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(tag.title)
                                }
                                Checkbox(
                                    checked = tag.id in uiState.selectedTagIds,
                                    onCheckedChange = { checked ->
                                        onEvent(AddEditTaskEvent.TagSelected(tag.id, checked))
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