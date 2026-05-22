package com.careerai.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Primary,
    onPrimary = TextMain,
    secondary = Secondary,
    onSecondary = TextMain,
    tertiary = Saffron,
    background = BgDark,
    onBackground = TextMain,
    surface = BgCard,
    onSurface = TextMain,
    surfaceVariant = BgInput,
    onSurfaceVariant = TextMuted,
    outline = BorderColor,
    error = Danger,
    onError = TextMain,
)

@Composable
fun CareerAITheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = CareerAITypography,
        content = content
    )
}
