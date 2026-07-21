package com.example.flightsearchapp

import android.content.Context
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File

fun prepopulateDatabase(context: Context, scope: CoroutineScope) {
    val dbPath = context.getDatabasePath("flight_database").absolutePath
    val dbExists = File(dbPath).exists()

    val db = AppDatabase.getDatabase(context)
    val dao = db.flightDao()

    scope.launch(Dispatchers.IO) {
        try {
            if (dbExists) {
                Log.d("DatabasePrepopulation", "Database exists, clearing...")
                db.clearAllTables()
            } else {
                Log.d("DatabasePrepopulation", "Database not found, creating and prepopulating...")
            }

            val airports = listOf(
                Airport(1, "CDG", "Charles de Gaulle Airport"),
                Airport(2, "LHR", "London Heathrow Airport"),
                Airport(3, "JFK", "John F. Kennedy International Airport"),
                Airport(4, "DXB", "Dubai International Airport"),
                Airport(5, "SIN", "Changi International Airport")
            )

            val flights = listOf(
                Flight(departureAirportId = 1, arrivalAirportId = 2),
                Flight(departureAirportId = 1, arrivalAirportId = 3),
                Flight(departureAirportId = 2, arrivalAirportId = 4),
                Flight(departureAirportId = 3, arrivalAirportId = 5)
            )

            airports.forEach { dao.insert(it) }
            flights.forEach { dao.insert(it) }

            Log.d("DatabasePrepopulation", "Database prepopulated successfully.")
        } catch (e: Exception) {
            Log.e("DatabasePrepopulation", "Error: ${e.message}", e)
        }
    }
}
