package com.example.boxlayout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.boxlayout.ui.theme.BoxLayoutTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BoxLayoutTheme {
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
    /*Column {
        Box(
            modifier.size(400.dp, 400.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            val height = 200.dp
            val width = 200.dp
            TextCell("1", Modifier.size(width = width, height = height))
            TextCell("2", Modifier.size(width = width, height = height))
            TextCell("3", Modifier.size(width = width, height = height))
        }
        Box(
            modifier
                .size(200.dp)
                .clip(CircleShape)
                .background(Color.Blue)
        )
        Box(
            modifier
                .size(200.dp)
                .clip(
                    RoundedCornerShape(30.dp)
                )
                .background(Color.Blue)
        )
        Box(
            modifier
                .size(200.dp)
                .clip(
                    CutCornerShape(30.dp)
                )
                .background(Color.Blue)
        )
    }*/
    var cornerSize by remember { mutableFloatStateOf(0f) }
    CornerChangeableShape(
        cornerSize,
        { size ->
            cornerSize = size
        },
        bgColor = Color.Black,
        size = 200.dp
    )
}

@Composable
fun CornerChangeableShape(
    cornerSize: Float,
    onCornerSizeChange: (Float) -> Unit,
    bgColor: Color,
    size: Dp,
    modifier: Modifier = Modifier
) {
    var shapeType by remember { mutableIntStateOf(0) }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically)
    ) {
        Surface(
            modifier = modifier
                .clip(
                    when (shapeType) {
                        0 -> RoundedCornerShape(cornerSize)
                        1 -> CutCornerShape(cornerSize)
                        else -> CircleShape
                    }
                )
                .size(size = size),
            color = bgColor
        ) { }
        if (shapeType != 2) {
            Slider(
                value = cornerSize,
                onValueChange = onCornerSizeChange,
                valueRange = 0f..size.value * 1.4f
            )
            Text("${cornerSize.toInt()} dp")
        }
        Text("Shapes:")
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = { shapeType = 0 }
            ) {
                Text("Rounded")
            }
            Button(
                onClick = { shapeType = 1 }
            ) {
                Text("Cut")
            }
            Button(
                onClick = { shapeType = 2 }
            ) {
                Text("Circular")
            }
        }
    }
}

@Composable
fun TextCell(
    text: String, modifier: Modifier = Modifier, fontSize:
    Int = 170
) {
    val cellModifier = Modifier
        .padding(4.dp)
        .border(width = 5.dp, color = Color.Black)
    Surface {
        Text(
            text = text, cellModifier.then(modifier),
            fontSize = fontSize.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BoxLayoutTheme {
        MainScreen()
    }
}