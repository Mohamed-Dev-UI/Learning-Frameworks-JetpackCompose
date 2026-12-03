package com.example.animatestate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColor
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.animatestate.ui.theme.AnimateStateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnimateStateTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MotionDemo(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun RotationDemo(modifier: Modifier = Modifier) {
    var rotated by remember { mutableStateOf(false) }
    val angle by animateFloatAsState(
        targetValue = if (rotated) 360f else 0f,
        animationSpec = tween(2500, easing = LinearEasing),
        label = "Rotate"
    )
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    ) {
        Image(
            painter = painterResource(R.drawable.propeller),
            contentDescription = "fan",
            modifier = Modifier
                .rotate(angle)
                .padding(10.dp)
                .size(300.dp)
        )
        Row(horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(
                onClick = {
                    rotated = !rotated
                },
                modifier = Modifier.padding(10.dp)
            ) {
                Text("Rotate Propeller")
            }
        }
    }
}

@Composable
fun ColorChangeDemo(modifier: Modifier = Modifier) {
    var colorState by remember { mutableStateOf(BoxColor.RED) }
    val animatedColor by animateColorAsState(
        targetValue = when (colorState) {
            BoxColor.RED -> Color.Red
            BoxColor.MAGENTA -> Color.Magenta
        },
        animationSpec = tween(4500),
        label = "ColorChange"
    )
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .padding(20.dp)
                .size(200.dp)
                .background(animatedColor)
        )
        Button(
            onClick = {
                colorState = when (colorState) {
                    BoxColor.RED -> BoxColor.MAGENTA
                    BoxColor.MAGENTA -> BoxColor.RED
                }
            },
            modifier = Modifier.padding(10.dp)
        ) {
            Text("Change Color")
        }
    }
}

enum class BoxColor {
    RED,
    MAGENTA
}

enum class BoxPosition {
    START,
    END
}

@Composable
fun MotionDemo(modifier: Modifier = Modifier) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    var boxState by remember { mutableStateOf(BoxPosition.START) }
    val boxSideLength = 70.dp
    val animatedOffset by animateDpAsState(
        targetValue = when (boxState) {
            BoxPosition.START -> 0.dp
            BoxPosition.END -> screenWidth - boxSideLength
        },
        animationSpec = keyframes {
            durationMillis = 1000
            100.dp at 10 using LinearEasing
            110.dp at 500 using FastOutSlowInEasing
            200.dp at 700 using LinearOutSlowInEasing
        },
        label = "Motion"
    )
    Column(modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .offset(animatedOffset, 20.dp)
                .size(boxSideLength)
                .background(Color.Red)
        )
        Spacer(Modifier.height(50.dp))
        Button(
            onClick = {
                boxState = when (boxState) {
                    BoxPosition.START -> BoxPosition.END
                    BoxPosition.END -> BoxPosition.START
                }
            },
            modifier = Modifier
                .padding(20.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Text("Move Box")
        }
    }
}

@Composable
fun TransitionDemo(modifier: Modifier = Modifier) {
    var boxState by remember { mutableStateOf(BoxPosition.START) }
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val transition = updateTransition(
        targetState = boxState,
        label = "Color and Motion"
    )
    val animatedColor by transition.animateColor(
        transitionSpec = {
            tween(4000)
        },
        label = "colorAnimation"
    ) { state ->
        when (state) {
            BoxPosition.START -> Color.Red
            BoxPosition.END -> Color.Magenta
        }
    }
    val animatedOffset by transition.animateDp(
        transitionSpec = {
            tween(4000)
        },
        label = "offsetAnimation"
    ) { state ->
        when (state) {
            BoxPosition.START -> 0.dp
            BoxPosition.END -> screenWidth - 70.dp
        }
    }
    Column(
        modifier.fillMaxWidth()
    ) {
        Box(
            Modifier
                .offset(animatedOffset, 20.dp)
                .size(70.dp)
                .background(animatedColor)
        )
        Spacer(Modifier.height(50.dp))
        Button(
            onClick = {
                boxState = when (boxState) {
                    BoxPosition.START -> BoxPosition.END
                    BoxPosition.END -> BoxPosition.START
                }
            },
            modifier = Modifier
                .padding(20.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Text("Start Animation")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AnimateStateTheme {
        TransitionDemo()
    }
}