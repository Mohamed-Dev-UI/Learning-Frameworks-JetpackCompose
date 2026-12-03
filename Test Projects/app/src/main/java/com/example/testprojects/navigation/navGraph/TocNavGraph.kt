package com.example.testprojects.navigation.navGraph

import android.util.Log
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navArgument
import com.example.testprojects.core.capitalizeEachWordAfter
import com.example.testprojects.core.ui.TableOfContents
import com.example.testprojects.features.circularIndicator.MyCircularIndicator
import com.example.testprojects.navigation.ArgumentKey1
import com.example.testprojects.navigation.ArgumentKey2
import com.example.testprojects.navigation.Screen
import com.example.testprojects.navigation.TableOfContents_Route
import com.example.testprojects.features.textFormater.TextFormaterApp
import com.example.testprojects.features.textFormater.model.TextFormaterViewModel
import com.example.testprojects.navigation.ProjectsRoutes
import com.example.testprojects.navigation.Root_Route

fun NavGraphBuilder.tocNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    navigation(
        startDestination = Screen.TableOfContents.route,
        route = TableOfContents_Route
    ) {
        composable(
            route = Screen.TableOfContents.route
        ) {
            TableOfContents(
                items = ProjectsRoutes.entries,
                text = ProjectsRoutes.entries.map { capitalizeEachWordAfter(it.name
                    .lowercase()
                    .replace("_screen", ""),
                    mutableListOf("_")
                ).replace('_', ' ') },
                onClick = {
                    if (it != ProjectsRoutes.CIRCULAR_INDICATOR_SCREEN) navController.navigate(it.passNameAndId(it.ordinal, it.name))
                    else navController.navigate(it.name)
                },
                modifier = modifier
            )
        }

        composable(
            route = Screen.TextFormater.route,
            arguments = listOf(
                navArgument(
                    name = ArgumentKey1
                ) {
                    type = NavType.IntType
                },
                navArgument(
                    name = ArgumentKey2
                ) {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Root_Route)
            }

            val viewModel: TextFormaterViewModel = viewModel(parentEntry)

            Log.d("Args", backStackEntry.arguments?.getInt(ArgumentKey1).toString())
            Log.d("Args", backStackEntry.arguments?.getString(ArgumentKey2).toString())

            TextFormaterApp(viewModel)
        }

        composable(
            route = Screen.CircularIndicator.route,
            arguments = listOf(
                navArgument(
                    name = ArgumentKey1
                ) {
                    type = NavType.IntType
                    defaultValue = 1
                },
                navArgument(
                    name = ArgumentKey2
                ) {
                    type = NavType.StringType
                    defaultValue = "Circular Indicator"
                }
            )
        ) {
            Log.d("Args", it.arguments?.getInt(ArgumentKey1).toString())
            Log.d("Args", it.arguments?.getString(ArgumentKey2).toString())
            MyCircularIndicator(navController)
        }
    }
}