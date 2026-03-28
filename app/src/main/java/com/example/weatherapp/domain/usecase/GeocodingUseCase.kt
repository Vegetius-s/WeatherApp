package com.example.weatherapp.domain.usecase

import com.example.weatherapp.domain.model.GeocodingData
import com.example.weatherapp.domain.repository.GeocodingRepository

class GeocodingUseCase(private val geocodingRepository: GeocodingRepository) {
    suspend operator fun invoke(name: String): Result<GeocodingData> {
        return geocodingRepository.getGeocodingData(name)
    }
}