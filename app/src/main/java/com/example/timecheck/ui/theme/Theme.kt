package com.example.timecheck.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = AppTheme.purplePrimary,
    secondary = AppTheme.purpleLight,
    tertiary = AppTheme.orangePrimary,
    background = AppTheme.background,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = AppTheme.textPrimary,
    onSurface = AppTheme.textPrimary,
)

private val DarkColorScheme = darkColorScheme(
    primary = AppTheme.purpleLight,
    secondary = AppTheme.purplePrimary,
    tertiary = AppTheme.orangePrimary,
)

@Composable
fun TimeCheckTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
