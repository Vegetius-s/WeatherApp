package com.example.weatherapp.domain.model

data class GeocodingData(
    val results: List<GeocodingResult>,
    val generationtime_ms: Double
)
