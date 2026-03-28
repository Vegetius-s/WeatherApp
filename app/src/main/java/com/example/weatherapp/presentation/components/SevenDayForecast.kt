package com.example.weatherapp.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.weather.WeatherUiState
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun SevenDayForecast(weatherUiState: WeatherUiState) {
    CompositionLocalProvider(LocalContentColor provides Color.White) {
        LazyColumn(modifier = Modifier.padding(16.dp).fillMaxHeight()) {
            if (weatherUiState.weatherData != null) {
                itemsIndexed(
                    items = weatherUiState.weatherData.dailyTime,
                    key = { _, time -> time }
                ) { i, time ->
                    Forecast(
                        date = time,
                        sunrise = weatherUiState.weatherData.dailySunrise[i],
                        sunset = weatherUiState.weatherData.dailySunset[i],
                        maxTemp = weatherUiState.weatherData.dailyMaxTemp[i],
                        minTemp = weatherUiState.weatherData.dailyMinTemp[i],
                        maxWindSpeed = weatherUiState.weatherData.dailyMaxWindSpeed[i],
                        maxHumidity = weatherUiState.weatherData.dailyMaxHumidity[i],
                        minHumidity = weatherUiState.weatherData.dailyMinHumidity[i]
                    )
                }
            }
        }
    }
}

@Composable
fun Forecast(
    date: String,
    sunrise: String,
    sunset: String,
    maxTemp: Double,
    minTemp: Double,
    maxWindSpeed: Double,
    maxHumidity: Int,
    minHumidity: Int
) {
    var expanded by remember { mutableStateOf(false) }
    val dateTime = LocalDate.parse(date)
    val dayName = dateTime.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault())
    val monthName = dateTime.month.getDisplayName(TextStyle.FULL, Locale.getDefault())
    val dayOfMonth = dateTime.dayOfMonth
    val formatter = DateTimeFormatter.ofPattern("HH:mm")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { expanded = !expanded }
    ) {
        Row {
            Text("$dayName, $dayOfMonth $monthName ")
            Text("$maxTemp°C/$minTemp°C")
            Icon(
                imageVector = if (expanded) Icons.Filled.KeyboardArrowDown else Icons.Filled.KeyboardArrowUp,
                tint = MaterialTheme.colorScheme.primary,
                contentDescription = null
            )
        }

        AnimatedVisibility(
            modifier = Modifier.fillMaxWidth(),
            visible = expanded
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row {
                        Box(
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.sunrise_icon),
                                    contentDescription = "Sunrise icon"
                                )
                                Text("Sunrise: ${LocalDateTime.parse(sunrise).format(formatter)}")
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Box(
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.sunset_icon),
                                    contentDescription = "Sunset icon"
                                )
                                Text("Sunset: ${LocalDateTime.parse(sunset).format(formatter)}")
                            }
                        }
                    }
                    Icon(
                        painter = painterResource(id = R.drawable.windspeed_icon),
                        contentDescription = "Temperature icon"
                    )
                    Text("Max wind speed: $maxWindSpeed m/s")
                    Icon(
                        painter = painterResource(id = R.drawable.humidity_icon),
                        contentDescription = "Temperature icon"
                    )
                    Text("Max humidity: $maxHumidity%")
                    Text("Min humidity: $minHumidity%")
                }
            }
        }
    }
}
