package com.example.flightsearchapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class FlightViewModelFactory(private val dao: FlightDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FlightViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FlightViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
