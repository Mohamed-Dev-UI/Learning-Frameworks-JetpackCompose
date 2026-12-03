package com.example.stateexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.stateexample.ui.theme.StateExampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StateExampleTheme {

            }
        }
    }
}

@Composable
fun DemoScreen(modifier: Modifier = Modifier) {
    var textState by remember { mutableStateOf("") }
    // Another way using a value and a setter:
    // var (textValue, setText) = remember { mutableStateOf("") }

    val onTextChange = { text: String ->
        textState = text
    }
    Column(modifier = modifier) {
        MyTextField(text = textState, onTextChange = onTextChange)
        FunctionA()
    }
}

@Composable
fun MyTextField(text: String, onTextChange: (String) -> Unit, modifier: Modifier = Modifier) {
    TextField(
        value = text,
        onValueChange = onTextChange
    )
}

@Composable
fun FunctionA(modifier: Modifier = Modifier) {
    var switchState by remember { mutableStateOf(true) }
    val onSwitchChange = { value: Boolean ->
        switchState = value
    }
    FunctionB(
        switchState = switchState,
        onSwitchChange = onSwitchChange
    )
}

@Composable
fun FunctionB(
    switchState: Boolean,
    onSwitchChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Switch(
        checked = switchState,
        onCheckedChange = onSwitchChange
    )
}

@Preview
@Composable
fun DemoPreview() {
    StateExampleTheme {
        DemoScreen()
    }
}