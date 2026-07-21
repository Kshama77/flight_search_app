package com.example.flightsearchapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FlightDao {
    @Query("SELECT * FROM airports WHERE identifier LIKE :query || '%' OR name LIKE '%' || :query || '%'")
    fun searchAirports(query: String): Flow<List<Airport>>

    @Query("SELECT * FROM flights WHERE departureAirportId = :airportId")
    fun getFlightsFromAirport(airportId: Int): Flow<List<Flight>>

    @Query("SELECT * FROM airports WHERE id = :id")
    fun getAirportById(id: Int): Flow<Airport>

    @Query("SELECT * FROM favorites")
    fun getFavorites(): Flow<List<Favorite>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: Favorite)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(airport: Airport)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(flight: Flight)
}
