package com.example.testprojects.core.ui

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import com.example.testprojects.navigation.bottomNav.BottomBarScreen

@Composable
fun BottomBar(navController: NavHostController, currentDestination: NavDestination?, modifier: Modifier = Modifier) {
    val screens = listOf(
        BottomBarScreen.Home,
        BottomBarScreen.Profile,
        BottomBarScreen.Settings
    )

    NavigationBar {
        screens.forEach { screen ->
            AddItem(
                modifier = modifier,
                screen = screen,
                currentDestination = currentDestination,
                navController = navController
            )
        }
    }
}

@Composable
private fun RowScope.AddItem(
    screen: BottomBarScreen,
    currentDestination: NavDestination?,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavigationBarItem(
        modifier = modifier,
        label = {
            Text(screen.label)
        },
        icon = {
            Icon(imageVector = screen.icon, contentDescription = null)
        },
        onClick = {
            navController.navigate(screen.route) {
                popUpTo(navController.graph.findStartDestination().id)
                launchSingleTop = true
            }
        },
        selected = currentDestination?.hierarchy?.any {
            it.route == screen.route
        } == true
    )
}