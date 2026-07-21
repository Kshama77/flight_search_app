package com.example.flightsearchapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FlightViewModel(private val dao: FlightDao) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _autocompleteSuggestions = MutableStateFlow<List<Airport>>(emptyList())
    val autocompleteSuggestions: StateFlow<List<Airport>> = _autocompleteSuggestions

    private val _flights = MutableStateFlow<List<Flight>>(emptyList())
    val flights: StateFlow<List<Flight>> = _flights

    private val _favorites = MutableStateFlow<List<Favorite>>(emptyList())
    val favorites: StateFlow<List<Favorite>> = _favorites

    private var selectedAirportId: Int? = null

    init {
        viewModelScope.launch {
            dao.getFavorites().collect { _favorites.value = it }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            if (query.isEmpty()) {
                _autocompleteSuggestions.value = emptyList()
                _flights.value = emptyList()
                selectedAirportId = null
            } else {
                dao.searchAirports(query).collect { airports ->
                    _autocompleteSuggestions.value = airports
                }
            }
        }
    }

    fun onAirportSelected(airport: Airport) {
        selectedAirportId = airport.id
        _searchQuery.value = airport.identifier
        _autocompleteSuggestions.value = emptyList()
        viewModelScope.launch {
            dao.getFlightsFromAirport(airport.id).collect { flights ->
                _flights.value = flights
            }
        }
    }

    fun addToFavorites(departureAirportId: Int, arrivalAirportId: Int) {
        viewModelScope.launch {
            dao.insertFavorite(Favorite(departureAirportId = departureAirportId, arrivalAirportId = arrivalAirportId))
        }
    }

    fun getAirportById(id: Int) = dao.getAirportById(id)
}
