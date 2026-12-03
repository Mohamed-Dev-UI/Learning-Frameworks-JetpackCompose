package com.example.complocaldemo

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.complocaldemo.ui.theme.CompLocalDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CompLocalDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Composable1(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

val LocalColor = staticCompositionLocalOf { Color(0xFFffdbcf) }
@Composable
fun Composable1(modifier: Modifier = Modifier) {
    val color = if (isSystemInDarkTheme()) Color(0xFFa08d87)
    else Color(0xFFffdbcf)
    Column {
        Composable2()
        CompositionLocalProvider(LocalColor provides color) {
            Composable3()
        }
    }
}

@Composable
fun Composable2(modifier: Modifier = Modifier) {
    Composable4()
}

@Composable
fun Composable3(modifier: Modifier = Modifier) {
    Text("Composable 3", modifier.background(LocalColor.current))
    CompositionLocalProvider(LocalColor provides Color.Red) {
        Composable5()
    }
}

@Composable
fun Composable4(modifier: Modifier = Modifier) {
    Composable6()
}

@Composable
fun Composable5(modifier: Modifier = Modifier) {
    Text("Composable 5", modifier.background(LocalColor.current))
    CompositionLocalProvider(LocalColor provides Color.Green) {
        Composable7()
    }
    CompositionLocalProvider(LocalColor provides Color.Yellow) {
        Composable8()
    }
}

@Composable
fun Composable6(modifier: Modifier = Modifier) {
    Text("Composable 6", modifier.background(LocalColor.current))
}

@Composable
fun Composable7(modifier: Modifier = Modifier) {
    Text("Composable 7", modifier.background(LocalColor.current))
}

@Composable
fun Composable8(modifier: Modifier = Modifier) {
    Text("Composable 8", modifier.background(LocalColor.current) )
}

@Preview
@Composable
private fun CompPreview() {
    CompLocalDemoTheme {
        Composable1()
    }
}

@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun DarkPreview() {
    CompLocalDemoTheme {
        Composable1()
    }
}