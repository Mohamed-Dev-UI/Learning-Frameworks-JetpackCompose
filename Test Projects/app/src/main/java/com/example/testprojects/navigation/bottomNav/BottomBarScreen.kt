package com.example.testprojects.navigation.bottomNav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomBarScreen(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    data object Home: BottomBarScreen(
        route = "HomeScreen",
        label = "Home",
        icon = Icons.Default.Home
    )
    data object Profile: BottomBarScreen(
        route = "ProfileScreen",
        label = "Profile",
        icon = Icons.Default.Person
    )
    data object Settings: BottomBarScreen(
        route = "SettingsScreen",
        label = "Settings",
        icon = Icons.Default.Settings
    )
}