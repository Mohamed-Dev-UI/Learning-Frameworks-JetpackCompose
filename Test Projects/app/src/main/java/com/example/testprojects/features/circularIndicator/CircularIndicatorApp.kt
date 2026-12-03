package com.example.testprojects.features.circularIndicator

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.testprojects.ui.theme.TestProjectsTheme
import com.example.testprojects.core.round

private fun DrawScope.circularIndicator(
    canvasSize: Size,
    color: Color,
    startAngle: Float = 120f,
    sweepAngle: Float = 240f,
    strokeWidth: Float,
    cap: StrokeCap = StrokeCap.Round
) {
    drawArc(
        size = canvasSize,
        color = color,
        startAngle = startAngle,
        sweepAngle = sweepAngle,
        useCenter = false,
        style = Stroke(
            width = strokeWidth,
            cap = cap
        ),
        topLeft = Offset(
            x = (size.width - canvasSize.width) / 2f,
            y = (size.height - canvasSize.height) / 2f
        )
    )
}

@Composable
fun CircularIndicatorWithTextCentered(
    value: Float = 20f,
    maxValue: Float = 100f,
    strokeWidth: Float = 100f,
    backgroundIndicatorColor: Color = MaterialTheme.colorScheme.primaryContainer,
    foregroundIndicatorColor: Color = MaterialTheme.colorScheme.primary,
    cap: StrokeCap = StrokeCap.Round,
    title: String = "Title",
    titleStyle: TextStyle =  MaterialTheme.typography.headlineSmall,
    spacing: Dp = 16.dp,
    suffix: String = "$",
    valueStyle: TextStyle = MaterialTheme.typography.headlineLarge,
) {
    val allowedValue = if (value < maxValue) value else maxValue
    val maxSweepAngle = 240f
    val animationDuration = 2000
    val sweepAngle by animateFloatAsState(
        targetValue = (allowedValue / maxValue) * maxSweepAngle,
        label = "Animated Circular Indicator",
        animationSpec = tween(animationDuration)
    )
    val textValue by animateFloatAsState(
        targetValue = value,
        label = "Text Value",
        animationSpec = tween(animationDuration)
    )
    val textColor by animateColorAsState(
        targetValue = if (value == 0f) valueStyle.color.copy(alpha = 0.3f) else valueStyle.color,
        label = "Text Color",
        animationSpec = tween(animationDuration)
    )
    Column(
        modifier = Modifier
            .size(300.dp)
            .drawBehind {
                val componentSize = size / 1.25f
                circularIndicator(
                    canvasSize = componentSize,
                    color = backgroundIndicatorColor,
                    startAngle = 150f,
                    sweepAngle = maxSweepAngle,
                    strokeWidth = strokeWidth,
                    cap = cap
                )
                circularIndicator(
                    canvasSize = componentSize,
                    color = foregroundIndicatorColor,
                    startAngle = 150f,
                    sweepAngle = sweepAngle,
                    strokeWidth = strokeWidth,
                    cap = cap
                )
                circularIndicator(
                    canvasSize = componentSize,
                    color = foregroundIndicatorColor.copy(red = 0.5f),
                    startAngle = 150f,
                    sweepAngle = sweepAngle / 2,
                    strokeWidth = strokeWidth,
                    cap = cap
                )
            },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            fontStyle = titleStyle.fontStyle,
            fontSize = titleStyle.fontSize,
            fontWeight = titleStyle.fontWeight,
            color = titleStyle.color,
            textAlign = TextAlign.Center
        )
        Spacer(
            modifier = Modifier
                .height(spacing)
        )
        Text(
            text = "${textValue.round(1)} $suffix",
            fontStyle = valueStyle.fontStyle,
            fontSize = valueStyle.fontSize,
            fontWeight = valueStyle.fontWeight,
            color = textColor,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun MyCircularIndicator(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        var value by remember { mutableStateOf("") }
        var valueError by remember { mutableStateOf(false) }
        var maxValue by remember { mutableStateOf("") }
        var maxValueError by remember { mutableStateOf(false) }

        CircularIndicatorWithTextCentered(
            value = if (value == "") 0f else (value.toFloat()),
            maxValue = if (maxValue == "") 100f else maxValue.toFloat(),
            title = "Remaining",
            titleStyle = MaterialTheme.typography.headlineSmall.copy(color = MaterialTheme.colorScheme.primaryContainer),
            suffix = "GB",
            valueStyle = MaterialTheme.typography.headlineLarge.copy(color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold),
        )
        OutlinedTextField(
            value = value,
            onValueChange = {
                if(it.isEmpty() || it.last().isDigit() || it.last() == '.') {
                    value = it
                    valueError = false
                }
                else valueError = true
            },
            label = {
                Text(
                    text = "Value"
                )
            },
            placeholder = {
                Text(
                    text = "Enter the value..."
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            isError = valueError,
            supportingText = {
                if (valueError) {
                    Text(
                        text = "Only Numbers are allowed and value can't be bigger than max value!",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        )
        OutlinedTextField(
            value = maxValue,
            onValueChange = {
                if(it.isEmpty() || it.last().isDigit() || it.last() == '.') {
                    maxValue = it
                    maxValueError = false
                }
                else maxValueError = true
            },
            label = {
                Text(
                    text = "Max Value"
                )
            },
            placeholder = {
                Text(
                    text = "Enter the max value..."
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            isError = maxValueError,
            supportingText = {
                if (maxValueError) {
                    Text(
                        text = "Only Numbers are allowed!",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MyCircularIndicatorPreview() {
    TestProjectsTheme {
        MyCircularIndicator(rememberNavController())
    }
}