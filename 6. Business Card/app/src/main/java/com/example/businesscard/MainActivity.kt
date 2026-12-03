package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CardPreview()
        }
    }
}

@Composable
fun Details(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = null,
        )
        Spacer(
            Modifier.height(16.dp)
        )
        Text(
            text = stringResource(R.string.full_name),
            fontSize = MaterialTheme.typography.headlineMedium.fontSize,
            modifier = Modifier
                .padding(
                    bottom = 16.dp
                )
        )
        Text(
            text = stringResource(R.string.title),
            color = Color(0xff529973)
        )
    }
}

@Composable
fun ContactMethods(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row {
            Icon(
                painter = painterResource(R.drawable.mail),
                contentDescription = null,
                tint = Color(0xff529973)
            )
            Spacer(
                Modifier.width(8.dp)
            )
            Text(
                text = stringResource(R.string.email)
            )
        }
        Row {
            Icon(
                painter = painterResource(R.drawable.phone),
                contentDescription = null,
                tint = Color(0xff529973)
            )
            Spacer(
                Modifier.width(8.dp)
            )
            Text(
                text = stringResource(R.string.phone_number)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardPreview() {
    BusinessCardTheme {
        BusinessCardTheme {
            Surface(
                modifier = Modifier
                    .fillMaxSize(),
                color = Color(0xffd2e8d4)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Details()
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            bottom = 64.dp
                        ),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    ContactMethods()
                }
            }
        }
    }
}