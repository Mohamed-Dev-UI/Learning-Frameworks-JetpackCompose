package com.example.testprojects.features.search

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.testprojects.core.ui.SearchButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchTopBar(
    opened: Boolean,
    onOpened: () -> Unit,
    value: String,
    onValueChange: (String) -> Unit,
    onSearchButtonClicked: () -> Unit,
    onCloseButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            SearchButton(
                opened = opened,
                onOpened = {
                    onOpened()
                },
                value = value,
                onValueChange = {
                    onValueChange(it)
                },
                onSearchButtonClicked = {
                    onSearchButtonClicked()
                },
                onCloseButtonClicked = {
                    onCloseButtonClicked()
                }
            )
        },
        modifier = modifier
    )
}