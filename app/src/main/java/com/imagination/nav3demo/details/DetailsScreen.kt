package com.imagination.nav3demo.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.imagination.nav3demo.components.AppTopBar
import com.imagination.nav3demo.main.navigation.BackStack

@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel,
    backStack: BackStack,
    id: String
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            AppTopBar(
                title = "Details",
                showNavigationIcon = true,
                onNavigationClick = {
                    backStack.removeLastOrNull()
                }
            )
        },
        content = { innerPadding ->
            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Details: $id")
            }
        }
    )
}