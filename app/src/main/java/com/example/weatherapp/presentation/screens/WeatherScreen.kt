package com.example.weatherapp.presentation.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.weatherapp.presentation.components.InteractiveMap
import com.example.weatherapp.presentation.components.LocationSearchBar
import com.example.weatherapp.presentation.components.SevenDayForecast
import com.example.weatherapp.presentation.components.WeatherCard
import com.example.weatherapp.presentation.weather.WeatherViewModel

@Composable
fun WeatherScreen(weatherViewModel: WeatherViewModel) {
    val weatherUiState by weatherViewModel.uiState.collectAsStateWithLifecycle()
    val color1 = Color.hsl(356f, 0.76f, 0.63f)
    val color2 = Color.hsl(276f, 0.30f, 0.35f)
    val color3 = Color.hsl(224f, 0.82f, 0.28f)
    val backgroundColors = listOf(color1, color2, color3)

    if (weatherUiState.showMap) {
        InteractiveMap(
            weatherViewModel::hideMap,
            weatherViewModel::setCoordinates,
            weatherViewModel::fetchWeather
        )
    } else {
        Box(modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = backgroundColors
                )
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.statusBars)
            ) {
                Log.d("WeatherScreen", "Before LocationSearchBar : ${LocalContentColor.current}")
                LocationSearchBar(
                    value = weatherUiState.userQuery,
                    onChange = weatherViewModel::onQueryChange,
                    onClick = weatherViewModel::fetchGeocodingAndWeather,
                    showMap = weatherViewModel::showMap,
                )

                Log.d("WeatherScreen", "After LocationSearchBar : ${LocalContentColor.current}")
                WeatherCard(weatherUiState)
                SevenDayForecast(weatherUiState)
            }
        }
    }
}
