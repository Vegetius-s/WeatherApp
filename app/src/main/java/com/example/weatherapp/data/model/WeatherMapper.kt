package com.example.weatherapp.data.model

import com.example.weatherapp.domain.model.WeatherData

// Returns an easily usable WeatherData object
fun WeatherResponseDto.toDomain(): WeatherData {
    return WeatherData(
        currentTemp = this.current.temperature_2m,
        currentHumidity = this.current.relative_humidity_2m,
        currentWindSpeed = this.current.wind_speed_10m,
        dailyTime = this.daily.time,
        dailySunrise = this.daily.sunrise,
        dailySunset = this.daily.sunset,
        dailyMaxTemp = this.daily.temperature_2m_max,
        dailyMinTemp = this.daily.temperature_2m_min,
        dailyMaxHumidity = this.daily.relative_humidity_2m_max,
        dailyMinHumidity = this.daily.relative_humidity_2m_min,
        dailyMaxWindSpeed = this.daily.wind_speed_10m_max
    )
}