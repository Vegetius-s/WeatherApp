package com.example.weatherapp.presentation.components

import androidx.compose.runtime.Composable
import dev.sargunv.maplibrecompose.compose.ClickResult
import dev.sargunv.maplibrecompose.compose.MaplibreMap
import dev.sargunv.maplibrecompose.core.GestureSettings

@Composable
fun InteractiveMap(
    hideMap: () -> Unit,
    setCoordinates: (Double, Double) -> Unit,
    fetchWeather: () -> Unit
) {
    MaplibreMap(
        gestureSettings =
            GestureSettings(
                isTiltGesturesEnabled = true,
                isZoomGesturesEnabled = true,
                isRotateGesturesEnabled = true,
                isScrollGesturesEnabled = true,
            ),
        onMapClick = { pos, _ ->
            setCoordinates(pos.latitude, pos.longitude)
            fetchWeather()
            hideMap()
            ClickResult.Consume
        },
    )
}