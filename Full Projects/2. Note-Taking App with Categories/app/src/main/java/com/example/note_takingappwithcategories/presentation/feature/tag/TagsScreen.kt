package com.example.note_takingappwithcategories.presentation.feature.tag

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.example.note_takingappwithcategories.domain.model.TagWithTasks
import com.example.note_takingappwithcategories.presentation.model.tag.TagsEvent
import com.example.note_takingappwithcategories.presentation.model.tag.TagsNavigationEvent
import com.example.note_takingappwithcategories.presentation.model.tag.TagsUiState
import com.example.note_takingappwithcategories.presentation.viewmodel.tag.TagsViewModel

@Composable
fun TagsScreen(
    viewModel: TagsViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToAddTag: () -> Unit,
    onNavigateToEditTag: (Long) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navigationEvents by viewModel.navigationEvents.collectAsStateWithLifecycle(initialValue = null)

    LaunchedEffect(navigationEvents) {
        navigationEvents?.let { event ->
            when (event) {
                TagsNavigationEvent.NavigateToAddTag -> onNavigateToAddTag()
                is TagsNavigationEvent.NavigateToEditTag -> onNavigateToEditTag(event.tagId)
                TagsNavigationEvent.NavigateBack -> onNavigateBack()
            }
        }
    }

    TagsContent(uiState = uiState, onEvent = viewModel::onEvent)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TagsContent(uiState: TagsUiState, onEvent: (TagsEvent) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Manage Tags") },
                navigationIcon = {
                    IconButton(onClick = { onEvent(TagsEvent.NavigateBack) }) {
                        Icon(
                            painterResource(R.drawable.outline_arrow_back_ios_new_24),
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { onEvent(TagsEvent.NavigateToAddTag) }) {
                        Icon(painterResource(R.drawable.outline_add_task_24), contentDescription = "Add Tag")
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (uiState) {
                is TagsUiState.Loading -> CircularProgressIndicator(
                    modifier = Modifier.align(
                        Alignment.Center
                    )
                )

                is TagsUiState.Success -> {
                    if (uiState.tags.isEmpty()) {
                        Text(
                            text = "No tags yet. Tap + to add one.",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        LazyColumn {
                            items(uiState.tags, key = { it.tag.id }) { tagWithTasks ->
                                TagItem(
                                    tagWithTasks = tagWithTasks,
                                    onEdit = { onEvent(TagsEvent.NavigateToEditTag(tagWithTasks.tag.id)) },
                                    onDelete = { onEvent(TagsEvent.DeleteTag(tagWithTasks.tag.id)) }
                                )
                            }
                        }
                    }
                }

                is TagsUiState.Error -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Text(
                            text = "Error: ${uiState.message}",
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(onClick = { onEvent(TagsEvent.LoadTags) }) {
                            Text("Retry")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TagItem(
    tagWithTasks: TagWithTasks,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(Color(tagWithTasks.tag.color))
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = tagWithTasks.tag.title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "${tagWithTasks.tasks.size} tasks",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            Row {
                IconButton(onClick = onEdit) {
                    Icon(painterResource(R.drawable.edit), contentDescription = "Edit")
                }
                IconButton(onClick = onDelete) {
                    Icon(painterResource(R.drawable.trash_x), contentDescription = "Delete")
                }
            }
        }
    }
}