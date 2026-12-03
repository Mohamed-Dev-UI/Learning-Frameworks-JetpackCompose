package com.example.testprojects.core.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue

@Composable
fun SearchButton(
    opened: Boolean,
    onOpened: () -> Unit,
    value: String,
    onValueChange: (String) -> Unit,
    onSearchButtonClicked: () -> Unit,
    onCloseButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (!opened) {
        IconButton(
            onClick = onOpened
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search.",
            )
        }
    } else {
        TextField(
            value = value,
            onValueChange = { onValueChange(it) },
            modifier = modifier
                .fillMaxSize(),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    modifier = Modifier
                        .alpha(0.5f)
                )
            },
            trailingIcon = {
                IconButton(
                    onClick = onCloseButtonClicked
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close search button."
                    )
                }
            },
            placeholder = {
                Text("Search...")
            },
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Search
            ),
            keyboardActions = KeyboardActions(
                onSearch = { onSearchButtonClicked() }
            ),
            singleLine = true
        )
    }
}