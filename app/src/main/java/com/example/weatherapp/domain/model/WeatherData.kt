package com.example.weatherapp.domain.model

// The dto is transformed into this easily usable object
data class WeatherData(
    val currentTemp: Double,
    val currentHumidity: Int,
    val currentWindSpeed: Double,
    val dailyTime: List<String>,
    val dailySunrise: List<String>,
    val dailySunset: List<String>,
    val dailyMaxTemp: List<Double>,
    val dailyMinTemp: List<Double>,
    val dailyMaxWindSpeed: List<Double>,
    val dailyMaxHumidity: List<Int>,
    val dailyMinHumidity: List<Int>
)