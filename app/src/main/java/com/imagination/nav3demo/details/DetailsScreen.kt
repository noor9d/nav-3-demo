package com.imagination.nav3demo.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.imagination.nav3demo.main.navigation.BackStack

@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel,
    backStack: BackStack,
    id: String
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Details $id")
    }
}