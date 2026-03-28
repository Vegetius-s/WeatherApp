package com.example.weatherapp.data.model

// The object that the Open-Meteo API responds with.
data class WeatherResponseDto(
    val latitude: Double,
    val longitude: Double,
    val generationtime_ms: Double,
    val utc_offset_seconds: Int,
    val timezone: String,
    val timezone_abbreviation: String,
    val elevation: Int,
    val current_units: CurrentUnitsDto,
    val current: CurrentWeatherDto,
    val daily_units: DailyUnitsDto,
    val daily: DailyWeatherDto,
)

// Contains information about which units Open-Meteo responded with.
data class CurrentUnitsDto(
    val time: String,
    val sunrise: String,
    val sunset: String
)

// Contains current weather data.
data class CurrentWeatherDto(
    val time: String,
    val interval: Int,
    val temperature_2m: Double,
    val relative_humidity_2m: Int,
    val wind_speed_10m: Double
)

// Contains information about which units Open-Meteo responded with.
data class DailyUnitsDto(
    val time: String,
    val sunrise: String,
    val sunset: String
)

// Contains daily weather data.
data class DailyWeatherDto(
    val time: List<String>,
    val sunrise: List<String>,
    val sunset: List<String>,
    val temperature_2m_max: List<Double>,
    val temperature_2m_min: List<Double>,
    val wind_speed_10m_max: List<Double>,
    val relative_humidity_2m_max: List<Int>,
    val relative_humidity_2m_min: List<Int>
)
