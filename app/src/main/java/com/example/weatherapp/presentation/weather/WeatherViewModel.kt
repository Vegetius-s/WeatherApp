package com.example.weatherapp.presentation.weather

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.usecase.GeocodingUseCase
import com.example.weatherapp.domain.usecase.WeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.pow
import kotlin.math.round

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val getWeatherUseCase: WeatherUseCase,
    private val geocodingUseCase: GeocodingUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()
    private val geocodingErrorMessage = "Something went wrong while trying to get location information. Please check for spelling mistakes and try again."
    private val weatherErrorMessage = "Something went wrong while trying to get weather information. Please try again later."

    fun setCoordinates(latitude: Double, longitude: Double) {
        _uiState.update { currentState ->
            currentState.copy(latitude = latitude, longitude = longitude)
        }
    }

    fun showMap() {
        _uiState.update { currentState ->
            currentState.copy(showMap = true)
        }
    }

    fun hideMap() {
        _uiState.update { currentState ->
            currentState.copy(showMap = false)
        }
    }

    fun onQueryChange(query: String) {
        _uiState.update { currentState ->
            currentState.copy(userQuery = query)
        }
    }

    fun fetchWeather() {
        if (_uiState.value.isLoading) return

        _uiState.update { currentState ->
            currentState.copy(
                isLoading = true,
                weatherError = null,
                geocodingError = null,
                locationName = null,
                weatherData = null,
                showMap = false
            )
        }

        viewModelScope.launch {
            try {
                val weatherResult = getWeatherUseCase(_uiState.value.latitude, _uiState.value.longitude)
                if (weatherResult.isFailure) {
                    Log.e("WeatherViewModel", "Error fetching weather", weatherResult.exceptionOrNull())
                    _uiState.update { currentState ->
                        currentState.copy(
                            weatherError = weatherErrorMessage,
                            isLoading = false
                        )
                    }
                    return@launch
                }
                val weatherData = weatherResult.getOrNull()
                if (weatherData == null) {
                    Log.e("WeatherViewModel", "No weather data found")
                    _uiState.update { currentState ->
                        currentState.copy(
                            weatherError = weatherErrorMessage,
                            isLoading = false
                        )
                    }
                    return@launch
                }
                _uiState.update { currentState ->
                    currentState.copy(
                        weatherData = weatherData,
                        isLoading = false,
                        locationName = "Lat: ${currentState.latitude.roundTo(5)}, Lon: ${currentState.longitude.roundTo(5)}"
                    )
                }
            } catch (e: Exception) {
                Log.e("WeatherViewModel", "Error fetching data", e)
                _uiState.update { currentState ->
                    currentState.copy(
                        weatherError = weatherErrorMessage,
                        isLoading = false
                    )
                }
                return@launch
            }
        }
    }

    private fun Double.roundTo(decimals: Int): Double {
        val factor = 10.0.pow(decimals)
        return round(this * factor) / factor
    }

    fun fetchGeocodingAndWeather() {
        if (_uiState.value.isLoading) return
        if (_uiState.value.userQuery.isBlank()) return
        Log.d("WeatherViewModel", "fetchGeocodingAndWeather called")
        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = true,
                    weatherError = null,
                    geocodingError = null,
                    locationName = null,
                    weatherData = null
                )
            }
            try {
                Log.d("WeatherViewModel", "Fetching geocoding: ${_uiState.value.userQuery}")
                val geocodingResult = geocodingUseCase(_uiState.value.userQuery)
                Log.d("WeatherViewModel", "Geocoding result: $geocodingResult")
                if (geocodingResult.isFailure) {
                    Log.e("WeatherViewModel", "Error fetching geocoding", geocodingResult.exceptionOrNull())
                    _uiState.update { currentState ->
                        currentState.copy(
                            geocodingError = geocodingErrorMessage,
                            isLoading = false
                        )
                    }
                    return@launch
                }
                val geocodingData = geocodingResult.getOrNull()
                if (geocodingData == null || geocodingData.results.isEmpty()) {
                    Log.e("WeatherViewModel", "No results found in geocoding")
                    _uiState.update { currentState ->
                        currentState.copy(
                            geocodingError = geocodingErrorMessage,
                            isLoading = false
                        )
                    }
                    return@launch
                }
                val weatherResult = getWeatherUseCase(
                    geocodingData.results[0].latitude,
                    geocodingData.results[0].longitude
                )
                if (weatherResult.isFailure) {
                    Log.e("WeatherViewModel", "Error fetching weather", weatherResult.exceptionOrNull())
                    _uiState.update { currentState ->
                        currentState.copy(
                            weatherError = weatherErrorMessage,
                            isLoading = false
                        )
                    }
                    return@launch
                }
                val weatherData = weatherResult.getOrNull()

                if (weatherData == null) {
                    Log.e("WeatherViewModel", "No weather data found")
                    _uiState.update { currentState ->
                        currentState.copy(
                            weatherError = weatherErrorMessage,
                            isLoading = false
                        )
                    }
                    return@launch
                }
                _uiState.update { currentState ->
                    currentState.copy(
                        weatherData = weatherData,
                        locationName = geocodingData.results[0].name,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                Log.e("WeatherViewModel", "Error fetching data", e)
                _uiState.update { currentState ->
                    currentState.copy(
                        weatherError = weatherErrorMessage,
                        isLoading = false
                    )
                }
            }
        }
    }
}