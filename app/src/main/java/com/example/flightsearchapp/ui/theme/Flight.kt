package com.example.flightsearchapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "flights")
data class Flight(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val departureAirportId: Int,
    val arrivalAirportId: Int
)
