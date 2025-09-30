package com.imagination.nav3demo.details

import androidx.lifecycle.ViewModel

class DetailsViewModel: ViewModel() {
    init {
        println("Initializing details view model...")
    }

    override fun onCleared() {
        super.onCleared()
        println("Clearing details view model...")
    }
}