package com.imagination.nav3demo.main.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen: NavKey {
    @Serializable
    data object Home: Screen

    @Serializable
    data class Details(val id: String): Screen
}