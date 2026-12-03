package com.example.testprojects.navigation.bottomNav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.testprojects.features.home.HomeScreen
import com.example.testprojects.features.profile.ProfileScreen
import com.example.testprojects.features.settings.SettingsScreen
import com.example.testprojects.navigation.Bottom_Route

fun NavGraphBuilder.bottomNavGraph(navController: NavHostController) {
    navigation(
        startDestination = BottomBarScreen.Home.route,
        route = Bottom_Route
    ) {
        composable(
            route = BottomBarScreen.Home.route
        ) {
            HomeScreen(navController)
        }
        composable(
            route = BottomBarScreen.Settings.route
        ) {
            SettingsScreen()
        }
        composable(
            route = BottomBarScreen.Profile.route
        ) {
            ProfileScreen()
        }
    }
}