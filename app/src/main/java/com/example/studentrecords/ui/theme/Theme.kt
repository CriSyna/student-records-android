package com.example.studentrecords.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// ui/theme/Theme.kt (Member 5)
private val LightColors = lightColorScheme(
    primary = TeamPrimaryLight,
    onPrimary = TeamOnPrimaryLight,
    secondary = TeamSecondaryLight,
    background = TeamBackgroundLight,
    surface = TeamSurfaceLight
)

private val DarkColors = darkColorScheme(
    primary = TeamPrimaryDark,
    onPrimary = TeamOnPrimaryDark,
    secondary = TeamSecondaryDark,
    background = TeamBackgroundDark,
    surface = TeamSurfaceDark
)

@Composable
fun StudentRecordsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
