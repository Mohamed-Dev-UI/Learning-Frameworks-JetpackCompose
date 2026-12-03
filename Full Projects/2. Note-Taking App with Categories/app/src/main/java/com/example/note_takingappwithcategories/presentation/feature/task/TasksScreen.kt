package com.example.note_takingappwithcategories.presentation.feature.task

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.note_takingappwithcategories.R
import com.example.note_takingappwithcategories.domain.model.TaskWithTags
import com.example.note_takingappwithcategories.presentation.model.task.TasksEvent
import com.example.note_takingappwithcategories.presentation.model.task.TasksNavigationEvent
import com.example.note_takingappwithcategories.presentation.model.task.TasksUiState
import com.example.note_takingappwithcategories.presentation.viewmodel.task.TasksViewModel

@Composable
fun TasksScreen(
    modifier: Modifier = Modifier,
    viewModel: TasksViewModel = hiltViewModel(),
    onNavigateToAddTask: () -> Unit,
    onNavigateToEditTask: (Long) -> Unit,
    onNavigateToTags: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navigationEvents by viewModel.navigationEvents.collectAsStateWithLifecycle(initialValue = null)

    LaunchedEffect(navigationEvents) {
        navigationEvents?.let { event ->
            when (event) {
                TasksNavigationEvent.NavigateToAddTask -> onNavigateToAddTask()
                is TasksNavigationEvent.NavigateToEditTask -> onNavigateToEditTask(event.taskId)
                TasksNavigationEvent.NavigateToTags -> onNavigateToTags()
            }
        }
    }

    TasksContent(uiState, viewModel::onEvent)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksContent(
    uiState: TasksUiState,
    onEvent: (TasksEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tasks") },
                actions = {
                    IconButton(
                        onClick = {
                            onEvent(TasksEvent.NavigateToTags)
                        }
                    ) {
                        Icon(
                            painterResource(R.drawable.tags),
                            contentDescription = "Manage Tags"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onEvent(TasksEvent.NavigateToAddTask)
                }
            ) {
                Icon(
                    painterResource(R.drawable.outline_add_task_24),
                    contentDescription = "Add Task"
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = modifier.padding(innerPadding)) {
            when (uiState) {
                is TasksUiState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                is TasksUiState.Success -> {
                    if (uiState.tasks.isEmpty()) {
                        Text("No tasks yet. Tab + to add one.", Modifier.align(Alignment.Center))
                    } else {
                        LazyColumn {
                            items(uiState.tasks, key = { it.task.id }) { taskWithTags ->
                                TaskItem(
                                    taskWithTags = taskWithTags,
                                    onToggleComplete = {
                                        onEvent(TasksEvent.ToggleTaskCompletion(taskWithTags.task.id))
                                    },
                                    onDelete = {
                                        onEvent(TasksEvent.DeleteTask(taskWithTags.task.id))
                                    },
                                    onEdit = {
                                        onEvent(TasksEvent.NavigateToEditTask(taskWithTags.task.id))
                                    }
                                )
                            }
                        }
                    }
                }
                is TasksUiState.Error -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Text(
                            text = "Error: ${uiState.message}",
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(
                            { onEvent(TasksEvent.LoadTasks) }
                        ) {
                            Text("Retry")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TaskItem(
    taskWithTags: TaskWithTags,
    onToggleComplete: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = taskWithTags.task.title,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = taskWithTags.task.description,
                    style = MaterialTheme.typography.bodyMedium
                )
                Row(
                    Modifier.padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    taskWithTags.tags.sortedBy { it.title }.forEach { tag ->
                        AssistChip(
                            onClick = { },
                            label = {
                                Text(tag.title)
                            },
                            colors = AssistChipDefaults.assistChipColors(containerColor = Color(tag.color))
                        )
                    }
                }
            }
            Row {
                Checkbox(
                    checked = taskWithTags.task.isCompleted,
                    onCheckedChange = {
                        onToggleComplete()
                    }
                )
                IconButton(
                    onEdit
                ) {
                    Icon(
                        painterResource(R.drawable.edit),
                        contentDescription = "Edit Task"
                    )
                }
                IconButton(
                    onDelete
                ) {
                    Icon(
                        painterResource(R.drawable.trash_x),
                        contentDescription = "Delete Task"
                    )
                }
            }
        }
    }
}