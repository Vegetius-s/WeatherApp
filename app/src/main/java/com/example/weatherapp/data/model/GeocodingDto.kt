package com.example.weatherapp.data.model

data class GeocodingResponseDto(
    val results: List<ResultDto>,
    val generationtime_ms: Double,
)

data class ResultDto(
    val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val elevation: Int,
    val country: String,
)