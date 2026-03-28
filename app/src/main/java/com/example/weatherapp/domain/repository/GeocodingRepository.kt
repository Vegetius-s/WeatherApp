package com.example.weatherapp.domain.repository

import com.example.weatherapp.domain.model.GeocodingData

interface GeocodingRepository {
    suspend fun getGeocodingData(
        name: String
    ): Result<GeocodingData>
}
