package com.example.canvasdemo

import android.os.Bundle
import android.service.quicksettings.Tile
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.draw
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import com.example.canvasdemo.ui.theme.CanvasDemoTheme
import kotlin.math.PI
import kotlin.math.sin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CanvasDemoTheme {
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
    DrawText()
}

@Composable
fun DrawLine(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        val height = size.height
        val width = size.width
        drawLine(
            start = Offset(0f, 0f),
            end = Offset(width, height),
            color = Color.Blue,
            strokeWidth = 16.0f,
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(30f, 10f, 10f, 10f),
                phase = 0f
            )
        )
    }
}

@Composable
fun DrawRect(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        inset(100f, 200f) {
            drawRect(
                color = Color.Blue,
                size = this.size / 2f,
                topLeft = Offset(350f, 300f)
            )
        }
    }
}

@Composable
fun DrawPolygon(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        rotate(45f) {
            drawRect(
                color = Color.Blue,
                topLeft = Offset(200f, 200f),
                size = size / 2f
            )
        }
    }
}

@Composable
fun DrawRoundRect(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        val size = Size(280.dp.toPx(), 200.dp.toPx())
        drawRoundRect(
            color = Color.Blue,
            size = size,
            topLeft = Offset(20f, 20f),
            style = Stroke(width = 8.dp.toPx()),
            cornerRadius = CornerRadius(
                30.dp.toPx(),
                30.dp.toPx()
            )
        )
    }
}

@Composable
fun DrawCircle(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        drawCircle(
            color = Color.Blue,
            center = center,
            radius = 120.dp.toPx()
        )
    }
}

@Composable
fun DrawOval(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        val canvasWidth = size.width
        val canvasHeight = size.height
        drawOval(
            color = Color.Blue,
            topLeft = Offset(25.dp.toPx(), 90.dp.toPx()),
            size = Size(
                canvasWidth - 50.dp.toPx(),
                canvasHeight / 2 - 50.dp.toPx()
            ),
            style = Stroke(width = 12.dp.toPx())
        )
    }
}

@Composable
fun GradiantFill(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        val canvasSize = size
        val colorList =
            listOf(Color.Red, Color.Blue, Color.Magenta, Color.Yellow, Color.Green, Color.Cyan)
        val brush = Brush.horizontalGradient(
            colors = colorList,
            startX = 0f,
            endX = 300.dp.toPx(),
            tileMode = TileMode.Repeated
        )
        drawRect(
            brush = brush,
            size = canvasSize
        )
    }
}

@Composable
fun RadialFill(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        val radius = 150.dp.toPx()
        val colorList =
            listOf(Color.Red, Color.Blue, Color.Magenta, Color.Yellow, Color.Green, Color.Cyan)
        val brush = Brush.radialGradient(
            colors = colorList,
            center = center,
            radius = radius,
            tileMode = TileMode.Repeated
        )
        drawCircle(
            brush = brush,
            center = center,
            radius = radius
        )
    }
}

@Composable
fun ShadowCircle(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        val radius = 150.dp.toPx()
        val colorsList = listOf(Color.Blue, Color.Black)
        val brush = Brush.horizontalGradient(
            colors = colorsList,
            startX = 0f,
            endX = 300.dp.toPx(),
            tileMode = TileMode.Repeated
        )
        drawCircle(
            brush = brush,
            radius = radius
        )
    }
}

@Composable
fun DrawArc(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        drawArc(
            Color.Blue,
            startAngle = 20f,
            sweepAngle = 90f,
            useCenter = true,
            size = Size(250.dp.toPx(), 250.dp.toPx())
        )
    }
}

@Composable
fun DrawPath(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        val path = Path().apply {
            moveTo(0f, 0f)
            quadraticTo(50.dp.toPx(), 200.dp.toPx(), 300.dp.toPx(), 300.dp.toPx())
            lineTo(270.dp.toPx(), 100.dp.toPx())
            quadraticTo(60.dp.toPx(), 80.dp.toPx(), 0f, 0f)
            close()
        }
        drawPath(
            path = path,
            Color.Blue
        )
    }
}

@Composable
fun DrawPoints(modifier: Modifier = Modifier) {
    Canvas(modifier.size(300.dp)) {
        val height = size.height
        val width = size.width

        // Center y-coordinate and amplitude (wave height)
        val centerY = height / 2
        val amplitude = height / 2

        // Number of complete sine cycles across the canvas width
        val cycles = 1

        val points = mutableListOf<Offset>()

        for (x in 0..width.toInt()) {
            // Map x to radians: from 0 to cycles * 2 * PI
            val rad = (x / width) * (2 * PI * cycles)

            // Calculate y: subtract because canvas y increases downwards
            val y = centerY - amplitude * sin(rad).toFloat()
            points.add(Offset(x.toFloat(), y))
        }
        drawPoints(
            points = points,
            strokeWidth = 3f,
            pointMode = PointMode.Points,
            color = Color.Blue
        )
    }
}

@Composable
fun DrawImage(modifier: Modifier = Modifier) {
    val image = ImageBitmap.imageResource(R.drawable.vacation)
    Canvas(modifier.size(360.dp, 270.dp)) {
        drawImage(
            image = image,
            topLeft = Offset(0f, 0f),
            colorFilter = ColorFilter.tint(
                color = Color(0xADFFAA2E),
                blendMode = BlendMode.ColorBurn
            )
        )
    }
}

@Composable
fun DrawText(modifier: Modifier = Modifier) {
    val colorList = listOf(Color.Black,
        Color.Blue, Color.Yellow, Color.Red, Color.Green, Color.Magenta)
    val textMeasurer = rememberTextMeasurer()
    val annotatedText = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                fontSize = 60.sp,
                fontWeight = FontWeight.ExtraBold,
                brush = Brush.verticalGradient(colorList)
            )
        ) {
            append("Text Drawing")
        }
    }
    Canvas(modifier.fillMaxSize()) {
        val dimensions = textMeasurer.measure(annotatedText)
        drawRect(
            brush = Brush.horizontalGradient(colorList),
            size = dimensions.size.toSize()
        )
        drawText(textMeasurer, annotatedText)
    }
}

@Preview(showBackground = true)
@Composable
fun DemoPreview() {
    CanvasDemoTheme {
        MainScreen()
    }
}