package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val KinoraLightColorScheme = lightColorScheme(
    primary = MeadowGreen,
    onPrimary = PureWhite,
    primaryContainer = BotanicalGreenSoft,
    onPrimaryContainer = ForestInk,
    secondary = BotanicalGreen,
    onSecondary = ForestInk,
    secondaryContainer = MarigoldSoft,
    onSecondaryContainer = ForestInk,
    tertiary = Coral,
    onTertiary = ForestInk,
    tertiaryContainer = CoralSoft,
    onTertiaryContainer = ForestInk,
    background = Ivory,
    onBackground = ForestInk,
    surface = SunlitWhite,
    onSurface = ForestInk,
    surfaceVariant = IvoryWarm,
    onSurfaceVariant = MutedText,
    outline = BorderStone,
    outlineVariant = BorderStone.copy(alpha = 0.65f),
    error = ErrorClay,
    onError = PureWhite,
    errorContainer = ErrorClaySoft,
    onErrorContainer = ErrorClay,
)

private val KinoraDarkColorScheme = darkColorScheme(
    primary = BotanicalGreen,
    onPrimary = ForestInk,
    primaryContainer = ForestNightSurfaceHigh,
    onPrimaryContainer = IvoryText,
    secondary = Marigold,
    onSecondary = ForestInk,
    secondaryContainer = ForestNightSurfaceHigh,
    onSecondaryContainer = Marigold,
    tertiary = Coral,
    onTertiary = ForestInk,
    tertiaryContainer = ForestNightSurfaceHigh,
    onTertiaryContainer = Coral,
    background = ForestNight,
    onBackground = IvoryText,
    surface = ForestNightSurface,
    onSurface = IvoryText,
    surfaceVariant = ForestNightSurfaceHigh,
    onSurfaceVariant = MutedSageText,
    outline = ForestNightBorder,
    outlineVariant = ForestNightBorder.copy(alpha = 0.65f),
    error = Coral,
    onError = ForestInk,
    errorContainer = ColorErrorDark,
    onErrorContainer = IvoryText,
)

@Composable
fun KinoraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) KinoraDarkColorScheme else KinoraLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KinoraTypography,
        shapes = KinoraShapes,
        content = content,
    )
}
