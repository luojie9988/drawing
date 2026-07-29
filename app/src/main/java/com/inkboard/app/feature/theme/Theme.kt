package com.inkboard.app.feature.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
private val InkColorScheme = lightColorScheme(
    primary = InkGreen,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD9DE),
    onPrimaryContainer = InkGreenDark,
    secondary = InkAmber,
    onSecondary = InkText,
    secondaryContainer = Color(0xFFFFE7C2),
    tertiary = InkCoral,
    background = Paper,
    onBackground = InkText,
    surface = Paper,
    onSurface = InkText,
    surfaceVariant = PanelBg,
    onSurfaceVariant = InkMuted,
    error = Danger,
    outline = Color(0xFFE8C4B8)
)

private fun Typography.scaled(factor: Float): Typography {
    if (factor == 1f) return this
    return copy(
        displayLarge = displayLarge.copy(fontSize = displayLarge.fontSize * factor),
        headlineMedium = headlineMedium.copy(fontSize = headlineMedium.fontSize * factor),
        titleLarge = titleLarge.copy(fontSize = titleLarge.fontSize * factor),
        titleMedium = titleMedium.copy(fontSize = titleMedium.fontSize * factor),
        bodyLarge = bodyLarge.copy(fontSize = bodyLarge.fontSize * factor),
        bodyMedium = bodyMedium.copy(fontSize = bodyMedium.fontSize * factor),
        labelLarge = labelLarge.copy(fontSize = labelLarge.fontSize * factor)
    )
}

@Composable
fun InkBoardTheme(
    largeText: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = InkColorScheme,
        typography = InkTypography.scaled(if (largeText) 1.15f else 1f),
        content = content
    )
}
