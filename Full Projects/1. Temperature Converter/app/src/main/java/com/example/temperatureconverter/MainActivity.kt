package com.example.temperatureconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.temperatureconverter.ui.theme.TemperatureConverterTheme
import java.time.Clock
import java.time.Instant
import java.time.ZoneId

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TemperatureConverterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    var input by remember { mutableStateOf("") }
    val history = remember { mutableStateListOf<InputHistory>() }
    var fromMenuExpanded by remember { mutableStateOf(false) }
    var toMenuExpanded by remember { mutableStateOf(false) }
    var from by remember { mutableIntStateOf(0) }
    var to by remember { mutableIntStateOf(1) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = when {
                    input == "" -> ""
                    from == 0 && to == 1 -> input.toFloat().celsiusToFahrenheit().toString()
                    from == 0 && to == 2 -> input.toFloat().celsiusToKelvin().toString()
                    from == 1 && to == 0 -> input.toFloat().fahrenheitToCelsius().toString()
                    from == 1 && to == 2 -> input.toFloat().fahrenheitToCelsius().celsiusToKelvin()
                        .toString()

                    from == 2 && to == 0 -> input.toFloat().kelvinToCelsius().toString()
                    from == 2 && to == 1 -> input.toFloat().kelvinToCelsius().celsiusToFahrenheit()
                        .toString()

                    else -> input
                },
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge
            )
            Box() {
                Button(
                    onClick = {
                        toMenuExpanded = true
                    }
                ) {
                    Text(
                        when (to) {
                            0 -> "Celsius"
                            1 -> "Fahrenheit"
                            2 -> "Kelvin"
                            else -> "Invalid"
                        }
                    )
                }
                DropdownMenu(
                    expanded = toMenuExpanded,
                    onDismissRequest = { toMenuExpanded = false }
                ) {
                    if (to != 0 && from != 0) {
                        DropdownMenuItem(
                            text = {
                                Text("Celsius")
                            },
                            onClick = {
                                to = 0
                            }
                        )
                    }
                    if (to != 1 && from != 1) {
                        DropdownMenuItem(
                            text = {
                                Text("Fahrenheit")
                            },
                            onClick = {
                                to = 1
                            }
                        )
                    }
                    if (to != 2 && from != 2) {
                        DropdownMenuItem(
                            text = {
                                Text("Kelvin")
                            },
                            onClick = {
                                to = 2
                            }
                        )
                    }
                }
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.weight(1f)
            )
            Box() {
                Button(
                    onClick = {
                        fromMenuExpanded = true
                    }
                ) {
                    Text(
                        when (from) {
                            0 -> "Celsius"
                            1 -> "Fahrenheit"
                            2 -> "Kelvin"
                            else -> "Invalid"
                        }
                    )
                }
                DropdownMenu(
                    expanded = fromMenuExpanded,
                    onDismissRequest = { fromMenuExpanded = false }
                ) {
                    if (from != 0 ) {
                        DropdownMenuItem(
                            text = {
                                Text("Celsius")
                            },
                            onClick = {
                                from = 0
                            }
                        )
                    }
                    if (from != 1) {
                        DropdownMenuItem(
                            text = {
                                Text("Fahrenheit")
                            },
                            onClick = {
                                from = 1
                            }
                        )
                    }
                    if (from != 2) {
                        DropdownMenuItem(
                            text = {
                                Text("Kelvin")
                            },
                            onClick = {
                                from = 2
                            }
                        )
                    }
                }
            }
            IconButton(
                onClick = { history.add(InputHistory(input, from, to)) }
            ) {
                Icon(
                    imageVector = Icons.Outlined.FavoriteBorder,
                    contentDescription = "Save"
                )
            }
        }
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
        ) {
            stickyHeader {
                Text(
                    "Saved Inputs",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = MaterialTheme.colorScheme.onPrimary,
                        lineHeight = 40.sp
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(
                            Shapes().small
                        )
                        .background(MaterialTheme.colorScheme.primary)
                )
            }
            items(history) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Card(
                        onClick = {
                            input = it.input
                            from = it.from
                            to = it.to
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(Modifier.padding(8.dp)) {
                            Text(
                                it.input + when (it.from) {
                                    0 -> " Celsius"
                                    1 -> " Fahrenheit"
                                    2 -> " Kelvin"
                                    else -> " Invalid"
                                }
                            )
                            Text(
                                it.timestamp.toString(),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                    IconButton(
                        onClick = { history.remove(it) }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Delete,
                            contentDescription = "Delete"
                        )
                    }
                }
            }
        }
    }
}

data class InputHistory(
    val input: String = "",
    val from: Int,
    val to: Int,
    val timestamp: Instant = Clock.system(ZoneId.systemDefault()).instant()
)

fun Float.celsiusToFahrenheit() = (this * 9 / 5) + 32
fun Float.fahrenheitToCelsius() = (this - 32) * 5 / 9
fun Float.celsiusToKelvin() = this + 273.15f
fun Float.kelvinToCelsius() = this - 273.15f

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TemperatureConverterTheme {
        MainScreen()
    }
}