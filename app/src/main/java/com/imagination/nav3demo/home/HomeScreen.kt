package com.imagination.nav3demo.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.imagination.nav3demo.main.navigation.Screen
import com.imagination.nav3demo.main.navigation.BackStack

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    backStack: BackStack
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = { backStack.add(Screen.Details(id = "123")) }) {
            Text("Go to details")
        }
    }
}