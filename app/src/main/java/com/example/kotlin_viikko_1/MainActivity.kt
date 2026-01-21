package com.example.kotlin_viikko_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.kotlin_viikko_1.ui.home.HomeScreen
import com.example.kotlin_viikko_1.ui.theme.Kotlin_viikko_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kotlin_viikko_1Theme {
                HomeScreen()
            }
        }
    }
}


