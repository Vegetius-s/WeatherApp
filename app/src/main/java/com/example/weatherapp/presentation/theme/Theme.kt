package com.example.weatherapp.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColorScheme = lightColorScheme(
    primary = Color(0xFFFFA07A),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFA68D),
    onPrimaryContainer = Color(0xFF40281A),
    secondary = Color(0xFF87CEEB),
    onSecondary = Color(0xFF000000),
    secondaryContainer = Color(0xFFCFA0FF),
    onSecondaryContainer = Color(0xFF002A3A),
    tertiary = Color(0xFFF0E68C),
    onTertiary = Color(0xFF000000),
    tertiaryContainer = Color(0xFFFFFACD),
    onTertiaryContainer = Color(0xFF4A4400),
    background = Color(0xFFF8F8FF),
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFF8F8FF),
    onSurface = Color(0xFF000000),
    error = Color(0xFFFF0000),
    errorContainer = Color(0xFFFFDAD6),
)

@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ColorScheme,
        content = content
    )
}