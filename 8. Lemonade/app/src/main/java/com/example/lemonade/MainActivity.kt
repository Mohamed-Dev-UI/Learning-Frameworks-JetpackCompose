package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        Surface(
                            modifier = Modifier
                                .background(Color(0xfff9e44c))
                                .padding(
                                    top = 60.dp,
                                    bottom = 20.dp
                                )
                                .fillMaxWidth()
                                .wrapContentSize(Alignment.Center),
                            color = Color(0xfff9e44c)
                        ) {
                            Text(
                                text = "Lemonade",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF998A22)
                            )
                        }
                    }
                ) { innerPadding ->
                    Lemonade(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Lemonade(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var imageId by remember { mutableIntStateOf(R.drawable.lemon_tree) }
        var descriptionId by remember { mutableIntStateOf(R.string.lemon_tree) }
        var textId by remember { mutableIntStateOf(R.string.select_lemon) }
        var clicks by remember { mutableIntStateOf(2) }

        Image(
            painter = painterResource(imageId),
            contentDescription = stringResource(descriptionId),
            modifier = Modifier
                .drawBehind {
                    drawRoundRect(
                        color = Color(0xffc3ecd2),
                        cornerRadius = CornerRadius(104f, 104f)
                    )
                }
                .clickable {
                    when (imageId) {
                        R.drawable.lemon_tree -> {
                            imageId = R.drawable.lemon_squeeze
                            descriptionId = R.string.lemon
                            textId = R.string.squeeze_lemon
                        }
                        R.drawable.lemon_squeeze -> {
                            if (clicks-- == 0) {
                                imageId = R.drawable.lemon_drink
                                descriptionId = R.string.glass_of_lemonade
                                textId = R.string.drink_lemonade
                            }
                        }
                        R.drawable.lemon_drink -> {
                            imageId = R.drawable.lemon_restart
                            descriptionId = R.string.empty_glass
                            textId = R.string.start_again
                        }
                        R.drawable.lemon_restart -> {
                            imageId = R.drawable.lemon_tree
                            descriptionId = R.string.lemon_tree
                            textId = R.string.select_lemon
                            clicks = (2..4).random()
                        }
                    }
                }
        )
        Spacer(
            modifier = Modifier
                .height(16.dp)
        )
        Text(
            text = stringResource(textId),
            fontSize = 16.sp
        )
    }
}


@Preview(showBackground = true)
@Composable
fun LemonadePreview() {
    LemonadeTheme {
        Lemonade()
    }
}