package com.example.testprojects.main

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.testprojects.core.ui.BottomBar
import com.example.testprojects.core.ui.TopBar
import com.example.testprojects.navigation.navGraph.SetupNavGraph

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route
    Scaffold(
        topBar = {
            TopBar(navController, currentRoute)
        },
        bottomBar = {
            BottomBar(navController, currentDestination)
        },
        modifier = modifier
    ) { innerPadding ->
        SetupNavGraph(
            navController = navController,
            innerPadding = innerPadding
        )
    }
}