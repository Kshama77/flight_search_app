package com.example.flightsearchapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class Favorite(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val departureAirportId: Int,
    val arrivalAirportId: Int
)
