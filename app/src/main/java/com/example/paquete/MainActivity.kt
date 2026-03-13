package com.example.paquete

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.paquete.ui.screens.FeedScreen
import com.example.paquete.ui.theme.PaqueteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PaqueteTheme {
                FeedScreen()
            }
        }
    }
}