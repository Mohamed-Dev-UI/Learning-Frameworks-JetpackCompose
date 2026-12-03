package com.example.navigation3.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.navigation3.feature.auth.SharedAuthViewModel
import com.example.navigation3.feature.todo.TodoDetailScreen
import com.example.navigation3.feature.todo.TodoListScreen
import com.example.navigation3.navigation.Route.Todo

@Composable
fun TodoNavigation(
    modifier: Modifier = Modifier
) {
    val navigationState = rememberNavigationState(
        startRoute = Todo.TodoList,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
    )
    val navigator = remember {
        Navigator(navigationState)
    }
    viewModel { SharedAuthViewModel() }

    Scaffold(
        bottomBar = {
            TodoNavigationBar(
                selectedKey = navigationState.topLevelRoute,
                onSelectKey = {
                    navigator.navigate(it)
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            onBack = navigator::goBack,
            entries = navigationState.toEntries (
                entryProvider {
                    entry<Todo.TodoList> {
                        TodoListScreen {
                            navigator.navigate(Todo.TodoDetail(it))
                        }
                    }
                    entry<Todo.TodoFavorites> {
                        TodoListScreen {
                            navigator.navigate(Todo.TodoDetail(it))
                        }
                    }
                    entry<Todo.TodoDetail> {
                        TodoDetailScreen(it.todo)
                    }
                    entry<Todo.Settings> {
                        Box(
                            modifier = modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Settings")
                        }
                    }
                }
            )
        )
    }
}