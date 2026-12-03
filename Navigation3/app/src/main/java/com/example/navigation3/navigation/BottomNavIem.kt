package com.example.navigation3.navigation

import androidx.annotation.DrawableRes
import com.example.navigation3.R

data class BottomNavItem(
    @param:DrawableRes val icon: Int,
    val title: String,
)

val TOP_LEVEL_DESTINATIONS = mapOf(
    Route.Todo.TodoList to BottomNavItem(
        icon = R.drawable.checklist,
        title = "Todos"
    ),
    Route.Todo.TodoFavorites to BottomNavItem(
        icon = R.drawable.heart,
        title = "Favorites"
    ),
    Route.Todo.Settings to BottomNavItem(
        icon = R.drawable.settings,
        title = "Settings"
    )
)