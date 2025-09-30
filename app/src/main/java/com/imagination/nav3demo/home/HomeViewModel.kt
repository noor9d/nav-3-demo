package com.imagination.nav3demo.home

import androidx.lifecycle.ViewModel

class HomeViewModel: ViewModel() {
    init {
        println("Initializing home view model...")
    }

    override fun onCleared() {
        super.onCleared()
        println("Clearing home view model...")
    }
}