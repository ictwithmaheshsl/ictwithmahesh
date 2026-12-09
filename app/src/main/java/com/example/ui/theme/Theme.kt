package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = BrandIndigoDark,
    onPrimary = BrandOnIndigoDark,
    primaryContainer = BrandIndigoContainerDark,
    onPrimaryContainer = BrandOnIndigoContainerDark,
    secondary = BrandCyanDark,
    onSecondary = BrandOnCyanDark,
    secondaryContainer = BrandCyanContainerDark,
    onSecondaryContainer = BrandOnCyanContainerDark,
    tertiary = BrandAmberDark,
    onTertiary = BrandOnAmberDark,
    tertiaryContainer = BrandAmberContainerDark,
    onTertiaryContainer = BrandOnAmberContainerDark,
    background = SurfaceBackgroundDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceCardDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
)

private val LightColorScheme = lightColorScheme(
    primary = BrandIndigoLight,
    onPrimary = BrandOnIndigoLight,
    primaryContainer = BrandIndigoContainerLight,
    onPrimaryContainer = BrandOnIndigoContainerLight,
    secondary = BrandCyanLight,
    onSecondary = BrandOnCyanLight,
    secondaryContainer = BrandCyanContainerLight,
    onSecondaryContainer = BrandOnCyanContainerLight,
    tertiary = BrandAmberLight,
    onTertiary = BrandOnAmberLight,
    tertiaryContainer = BrandAmberContainerLight,
    onTertiaryContainer = BrandOnAmberContainerLight,
    background = SurfaceBackgroundLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceCardLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun IctWithMaheshTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}
