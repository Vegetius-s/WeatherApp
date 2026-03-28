package com.example.weatherapp.domain.model

data class GeocodingResult(
    val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val elevation: Int,
)