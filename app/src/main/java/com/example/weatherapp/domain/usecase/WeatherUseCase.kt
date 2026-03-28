package com.example.weatherapp.domain.usecase

import com.example.weatherapp.domain.model.WeatherData
import com.example.weatherapp.domain.repository.WeatherRepository

class WeatherUseCase(private val weatherRepository: WeatherRepository) {
    suspend operator fun invoke(latitude: Double, longitude: Double): Result<WeatherData> {
        return weatherRepository.fetchWeatherData(latitude, longitude)
    }
}
