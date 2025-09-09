package com.example.aboutme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.aboutme.ui.theme.AboutMeTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AboutMeTheme {
                GreetingApp()
            }
        }
    }
}

@Composable
fun GreetingApp() {
    var message by remember { mutableStateOf("Hello! My name is Yuqian") }

    Column {
        // Display name and email
        Text(text = "$message\nEmail: yqcui@bu.edu")

        // Button to change the message
        Button(onClick = { message = "Yuqian Cui" }) {
            Text(text = "Click Me")
        }
    }
}
