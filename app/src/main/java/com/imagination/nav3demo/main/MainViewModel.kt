package com.imagination.nav3demo.main

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.imagination.nav3demo.main.navigation.Screen

class MainViewModel: ViewModel() {
    val backStack = mutableStateListOf<Screen>(Screen.Home)
}