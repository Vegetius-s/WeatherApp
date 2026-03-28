package com.example.weatherapp.data.repository

import android.util.Log
import com.example.weatherapp.data.model.toDomain
import com.example.weatherapp.data.remote.WeatherApiService
import com.example.weatherapp.domain.model.WeatherData
import com.example.weatherapp.domain.repository.WeatherRepository

class WeatherRepoImpl(
    private val api: WeatherApiService
) : WeatherRepository {
    override suspend fun fetchWeatherData(latitude: Double, longitude: Double): Result<WeatherData> {
        return try {
            val dto = api.getWeatherData(latitude, longitude)
            Log.d("WeatherRepoImpl", "fetchWeatherData: $dto")
            return Result.success(dto.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}