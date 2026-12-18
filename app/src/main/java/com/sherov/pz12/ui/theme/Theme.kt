package com.sherov.pz12.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = WineLight,
    primaryContainer = WineContainerLight,
    secondary = GoldLight,
    tertiary = RedLight,
    background = BackgroundLight,
    surface = BackgroundLight,
    surfaceContainerHighest = CardLight
)

private val DarkColors = darkColorScheme(
    primary = WineDark,
    primaryContainer = WineContainerDark,
    secondary = GoldDark,
    tertiary = RedDark,
    background = BackgroundDark,
    surface = BackgroundDark,
    surfaceContainerHighest = CardDark
)

@Composable
fun Pz12Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
