package com.example.testprojects.features.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.testprojects.navigation.Screen
import com.example.testprojects.navigation.TableOfContents_Route

@Composable
fun LoginScreen(navController: NavHostController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {
                navController.navigate(TableOfContents_Route)
            }
        ) {
            Text(
                text = "Login",
                fontSize = 40.sp
            )
        }
        Spacer(
            modifier = Modifier.height(40.dp)
        )
        Button(
            onClick = {
                navController.navigate(Screen.SignUp.route)
            }
        ) {
            Text(
                text = "Sign Up",
            )
        }
    }
}