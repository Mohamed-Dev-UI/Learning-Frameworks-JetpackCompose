package com.example.testprojects.navigation.navGraph

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.testprojects.navigation.Bottom_Route
import com.example.testprojects.navigation.Root_Route
import com.example.testprojects.navigation.bottomNav.bottomNavGraph

@Composable
fun SetupNavGraph(navController: NavHostController, innerPadding: PaddingValues) {
    NavHost(
        navController = navController,
        startDestination = Bottom_Route,
        route = Root_Route
    ) {
        authNavGraph(navController)
        tocNavGraph(navController)
        bottomNavGraph(navController)
    }
}