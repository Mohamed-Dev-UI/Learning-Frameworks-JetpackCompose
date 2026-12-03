package com.example.testprojects.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.testprojects.features.search.model.SearchViewModel
import com.example.testprojects.navigation.bottomNav.BottomBarScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(navController: NavHostController, currentRoute: String?, modifier: Modifier = Modifier) {

    val searchViewModel: SearchViewModel = viewModel<SearchViewModel>().updateSearchItems(listOf("TOC", "Text Formater"))
    val searchState = searchViewModel.searchState.value

    TopAppBar(
        title = { },
        actions = {
            when (currentRoute) {
                BottomBarScreen.Home.route -> { }
                else -> {
                    if(!searchState.searchButtonOpened){
                        Button(
                            onClick = { navController.popBackStack() }
                        ) {
                            Text("Go Back")
                        }
                    }
                    SearchButton(
                        opened = searchState.searchButtonOpened,
                        onOpened = { searchViewModel.switchSearchButtonState() },
                        value = searchState.text,
                        onValueChange = { searchViewModel.updateSearchText(it) },
                        onSearchButtonClicked = { searchViewModel.searchCurrentText() },
                        onCloseButtonClicked = {
                            searchViewModel.updateSearchText("")
                            searchViewModel.switchSearchButtonState()
                        }
                    )
                }
            }
        }
    )
}