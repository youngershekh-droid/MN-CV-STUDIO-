package com.mncvstudio.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val MNCVLightColorScheme = lightColorScheme(
    primary = NavyPrimary,
    onPrimary = PureWhite,
    primaryContainer = SoftBlueTint,
    onPrimaryContainer = NavyPrimary,
    secondary = ProfessionalBlue,
    onSecondary = PureWhite,
    secondaryContainer = SoftBlueTint,
    onSecondaryContainer = NavySecondary,
    tertiary = SkyAccent,
    onTertiary = PureWhite,
    background = OffWhiteBackground,
    onBackground = TextPrimary,
    surface = CardSurface,
    onSurface = TextPrimary,
    surfaceVariant = SoftBlueTint,
    onSurfaceVariant = TextSecondary,
    outline = SubtleBorder,
    error = ErrorRed,
    onError = PureWhite
)

@Composable
fun MNCVStudioTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MNCVLightColorScheme,
        typography = MNCVTypography,
        content = content
    )
}
