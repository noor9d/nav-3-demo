package com.imagination.nav3demo.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.imagination.nav3demo.components.AppTopBar
import com.imagination.nav3demo.main.navigation.BackStack
import com.imagination.nav3demo.main.navigation.Screen

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    backStack: BackStack
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            AppTopBar(
                title = "Home",
                showNavigationIcon = false
            )
        },
        content = { innerPadding ->
            var counter by remember { mutableIntStateOf(0) }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
                    .testTag("item_list"),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Button(onClick = { counter++ }) {
                        Text(text = "Add item")
                    }
                }
                items(counter) {
                    val text = "Element $it"
                    Text(
                        text = text,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable {
                                backStack.add(Screen.Details(id = text))
                            }
                            .background(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(24.dp)
                    )
                }
            }
        }
    )
}