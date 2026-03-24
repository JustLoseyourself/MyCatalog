package com.justloseyourself.mycatalog.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = darkPrimaryColor,
    secondary = darkSecondaryColor,
    tertiary = darkTertiaryColor,
    error = darkErrorColor,
    primaryContainer = darkPrimaryContainerColor,
    secondaryContainer = darkSecondaryContainerColor,
    tertiaryContainer = darkTertiaryContainerColor,
    errorContainer = darkErrorContainerColor
)

private val LightColorScheme = lightColorScheme(
    primary = lightPrimaryColor,
    secondary = lightSecondaryColor,
    tertiary = lightTertiaryColor,
    error = lightErrorColor,
    primaryContainer = lightPrimaryContainerColor,
    secondaryContainer = lightSecondaryContainerColor,
    tertiaryContainer = lightTertiaryContainerColor,
    errorContainer = lightErrorContainerColor
)

@Composable
fun MyCatalogTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}