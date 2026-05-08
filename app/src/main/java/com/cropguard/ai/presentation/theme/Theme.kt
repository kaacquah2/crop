package com.cropguard.ai.presentation.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = CropGuardColors.Primary,
    secondary = CropGuardColors.PrimaryLight,
    tertiary = CropGuardColors.Healthy,
    background = CropGuardColors.Background,
    surface = CropGuardColors.Surface,
    onPrimary = CropGuardColors.OnPrimary,
    onBackground = CropGuardColors.OnBackground,
    onSurface = CropGuardColors.OnSurface,
    error = CropGuardColors.Error
)

private val LightColorScheme = lightColorScheme(
    primary = CropGuardColors.Primary,
    secondary = CropGuardColors.PrimaryLight,
    tertiary = CropGuardColors.Healthy,
    background = CropGuardColors.Background,
    surface = CropGuardColors.Surface,
    onPrimary = CropGuardColors.OnPrimary,
    onBackground = CropGuardColors.OnBackground,
    onSurface = CropGuardColors.OnSurface,
    error = CropGuardColors.Error
)

@Composable
fun CropGuardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = CropGuardColors.PrimaryDark.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CropGuardTypography,
        shapes = CropGuardShapes,
        content = content
    )
}
