package com.example.flightsearchapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "airports")
data class Airport(
    @PrimaryKey val id: Int,
    val identifier: String,
    val name: String
)
