package com.example.navigation3.feature.todo

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TodoDetailScreen(
    todo: String,
    modifier: Modifier = Modifier,
    viewModel: DemoDetailViewModel = viewModel {
        DemoDetailViewModel(todo)
    }
) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(todo, style = MaterialTheme.typography.titleLarge)
    }
}