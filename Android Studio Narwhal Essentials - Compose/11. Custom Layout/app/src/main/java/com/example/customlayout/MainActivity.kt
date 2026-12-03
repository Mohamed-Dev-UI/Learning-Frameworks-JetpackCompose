package com.example.customlayout

import android.os.Bundle
import android.widget.GridLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.customlayout.ui.theme.CustomLayoutTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CustomLayoutTheme {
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
    Box(modifier) {
        GridLayout(cols = 2, spacing = 20 to 20) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.Blue)
            )
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.Red)
            )
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.Blue)
            )
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.Red)
            )
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.Blue)
            )
            Box(
                modifier = Modifier
                    .size(80.dp, 40.dp)
                    .background(Color.Red)
            )
            Box(
                modifier = Modifier
                    .size(90.dp, 100.dp)
                    .background(Color.Cyan)
            )
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.Magenta)
            )
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .background(Color.Green)
            )
        }
    }
}

@Composable
fun CascadeLayout(
    modifier: Modifier = Modifier,
    spacing: Int = 0,
    content: @Composable () -> Unit
) {
    Layout(
        modifier = modifier,
        content = content
    ) { measurables, constraints ->
        var indent = 0
        var yCoord = 0
        layout(constraints.maxWidth, constraints.maxHeight) {
            val placeables = measurables.map { measurable ->
                measurable.measure(constraints)
            }
            placeables.forEach { placeable ->
                placeable.placeRelative(indent, yCoord)
                indent += placeable.width + spacing
                yCoord += placeable.height + spacing
            }
        }
    }
}

/**
 * @param spacing defines the horizontal and vertical spacing respectively.
 * */
@Composable
fun GridLayout(
    modifier: Modifier = Modifier,
    cols: Int,
    spacing: Pair<Int, Int>,
    content: @Composable () -> Unit
) {
    Layout(
        modifier = modifier,
        content = content
    ) { measurables, constraints ->
        var currentVerticalSpacing = 0
        var currentHorizontalSpacing = 0
        var currentCols = 0
        var highestWidth = 0
        layout(constraints.maxWidth, constraints.maxHeight) {
            val placeables = measurables.map { measurable ->
                measurable.measure(constraints)
            }
            highestWidth = placeables.maxByOrNull { placeable ->
                placeable.width
            }?.width ?: 0

            placeables.forEach { placeable ->
                if (currentCols == cols || placeable.width / cols + spacing.first * cols > constraints.maxWidth / cols - spacing.first * cols) {
                    currentVerticalSpacing += spacing.second + placeable.height
                    currentCols = 0
                    currentHorizontalSpacing = 0
                }
                currentHorizontalSpacing += spacing.first + placeable.width
                placeable.placeRelative(currentHorizontalSpacing, currentVerticalSpacing)
                currentCols++
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CustomLayoutTheme {
        MainScreen()
    }
}