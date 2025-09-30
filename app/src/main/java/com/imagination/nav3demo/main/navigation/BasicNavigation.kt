package com.imagination.nav3demo.main.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.scene.rememberSceneSetupNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.imagination.nav3demo.details.DetailsScreen
import com.imagination.nav3demo.details.DetailsViewModel
import com.imagination.nav3demo.home.HomeScreen
import com.imagination.nav3demo.home.HomeViewModel
import com.imagination.nav3demo.main.MainViewModel

@Composable
fun BasicNavigation(
    modifier: Modifier = Modifier
) {
    // start destination as default value
//    val backStack = remember { mutableStateListOf<Screen>(Screen.Home) }
//    val backStack = rememberNavBackStack<Screen>(Screen.Home)

    val mainViewModel = viewModel<MainViewModel>()
    val backStack = mainViewModel.backStack

    NavDisplay(
        modifier = modifier.semantics{
            testTagsAsResourceId = true
        },
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            // Add the default decorators for managing scenes and saving state
            rememberSceneSetupNavEntryDecorator(),
            rememberSavedStateNavEntryDecorator(),
            // Then add the view model store decorator
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Screen.Home> {
//                val homeViewModel = hiltViewModel<HomeViewModel>()
                val homeViewModel = viewModel<HomeViewModel>()
                HomeScreen(
                    viewModel = homeViewModel,
                    backStack = backStack
                )
            }
            entry<Screen.Details> { key ->
                val detailsViewModel = viewModel<DetailsViewModel>()
                DetailsScreen(
                    viewModel = detailsViewModel,
                    backStack = backStack,
                    id = key.id
                )
            }
        }
    )
}