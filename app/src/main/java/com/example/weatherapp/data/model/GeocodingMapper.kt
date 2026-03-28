package com.example.weatherapp.data.model

import com.example.weatherapp.domain.model.GeocodingData
import com.example.weatherapp.domain.model.GeocodingResult

fun ResultDto.toDomain(): GeocodingResult {
    return GeocodingResult(
        id = this.id,
        name = this.name,
        latitude = this.latitude,
        longitude = this.longitude,
        elevation = this.elevation
    )
}

fun GeocodingResponseDto.toDomain(): GeocodingData {
    return GeocodingData(
        results = this.results.map { it.toDomain() },
        generationtime_ms = this.generationtime_ms
    )
}