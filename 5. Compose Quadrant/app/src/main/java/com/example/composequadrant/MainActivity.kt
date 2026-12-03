package com.example.composequadrant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composequadrant.ui.theme.ComposeQuadrantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            ComposeQuadrantTheme {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                    ) {
                        ComposeCard(
                            header = stringResource(R.string.compose1_header),
                            body = stringResource(R.string.compose1_body),
                            background = Color(0xFFEADDFF),
                            modifier = Modifier
                                .weight(1f)
                        )
                        ComposeCard(
                            header = stringResource(R.string.compose2_header),
                            body = stringResource(R.string.compose2_body),
                            background = Color(0xFFD0BCFF),
                            modifier = Modifier
                                .weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier
                            .weight(1f)
                    ) {
                        ComposeCard(
                            header = stringResource(R.string.compose3_header),
                            body = stringResource(R.string.compose3_body),
                            background = Color(0xFFB69DF8),
                            modifier = Modifier
                                .weight(1f)
                        )
                        ComposeCard(
                            header = stringResource(R.string.compose4_header),
                            body = stringResource(R.string.compose4_body),
                            background = Color(0xFFF6EDFF),
                            modifier = Modifier
                                .weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ComposeCard(header: String, body: String, background: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(background)
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = header,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(
                    bottom = 16.dp
                )
        )
        Text(
            text = body,
            textAlign = TextAlign.Justify
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeQuadrantTheme {

    }
}