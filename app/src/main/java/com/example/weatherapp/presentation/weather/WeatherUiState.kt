package com.example.weatherapp.presentation.weather

import com.example.weatherapp.domain.model.WeatherData

data class WeatherUiState(
    val isLoading: Boolean = false,
    val weatherData: WeatherData? = null,
    val userQuery: String = "",
    val locationName: String? = null,
    val weatherError: String? = null,
    val geocodingError: String? = null,
    val showMap: Boolean = false,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)