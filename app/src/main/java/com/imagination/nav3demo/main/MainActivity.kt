package com.imagination.nav3demo.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.imagination.nav3demo.main.navigation.BasicNavigation
import com.imagination.nav3demo.ui.theme.Nav3DemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nav3DemoTheme {
                BasicNavigation()
            }
        }
    }
}