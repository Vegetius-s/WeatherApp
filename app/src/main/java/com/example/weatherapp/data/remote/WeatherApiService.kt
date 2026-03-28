package com.example.weatherapp.data.remote

import com.example.weatherapp.data.model.WeatherResponseDto
import retrofit2.http.Query
import retrofit2.http.GET

// Interface for fetching Open-Meteo data
interface WeatherApiService {
    @GET("v1/forecast")
    suspend fun getWeatherData(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "temperature_2m,relative_humidity_2m,wind_speed_10m",
        @Query("daily") daily: String = "sunrise,sunset,temperature_2m_max,temperature_2m_min,wind_speed_10m_max,relative_humidity_2m_max,relative_humidity_2m_min",
        @Query("timezone") timezone: String = "auto"
    ): WeatherResponseDto
}